package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Role;
import com.korean.learningapp.entities.Subscription;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.exceptions.BadRequestException;
import com.korean.learningapp.exceptions.InternalServerException;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.UserDto;
import com.korean.learningapp.payload.requests.LoginRequest;
import com.korean.learningapp.payload.requests.SignUpRequest;
import com.korean.learningapp.payload.responses.LoginResponse;
import com.korean.learningapp.repositories.RoleRepository;
import com.korean.learningapp.repositories.SubscriptionRepository;
import com.korean.learningapp.repositories.UserRepository;
import com.korean.learningapp.security.JwtTokenUtil;
import com.korean.learningapp.services.AuthService;
import com.korean.learningapp.enums.RoleName;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ModelMapper mapper;

    public static Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);

    @Override
    public LoginResponse login(LoginRequest request) {

        Authentication authentication;

        try {
            authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        } catch (AuthenticationException ex) {
            logger.error("Username: " + request.getUsername() + ", password " + request.getPassword());
            throw new BadRequestException("Tài khoản hoặc mật khẩu không chính xác");
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String token = this.jwtTokenUtil.generateToken(userDetails);
        List<String> roles = userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return LoginResponse.builder()
                .username(userDetails.getUsername())
                .token(token)
                .roles(roles)
                .build();
    }

    @Override
    public String signup(SignUpRequest signUpRequest) {
        if(userRepository.existsByEmail(signUpRequest.getEmail())){
            throw new BadRequestException("Email đã tồn tại");
        }
        if(userRepository.existsByUsername(signUpRequest.getUsername())){
            throw new BadRequestException("Username đã tồn tại");
        }

        User user = User.builder()
                .username(signUpRequest.getUsername())
                .email(signUpRequest.getEmail())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .build();

        Role role = roleRepository.findByRoleName(RoleName.USER)
                .orElseThrow(() -> new InternalServerException("Lỗi khi tạo mới người dùng, vui lòng thử lại sau!"));

        user.getRoles().add(role);
        userRepository.save(user);
        return "success";
    }

    @Override
    public UserDto getLoggedInUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String username = userDetails.getUsername();

        User loggedInUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Người dùng không tồn tại"));

        UserDto userDto = mapper.map(loggedInUser, UserDto.class);

        Optional<Subscription> subscriptionOptional = subscriptionRepository.findByUser(userDto.getUserId());
        if(subscriptionOptional.isEmpty()){
            userDto.setPremium(false);
        } else {
            Subscription subscription = subscriptionOptional.get();
            if(subscription.getEndDate() == null || subscription.getEndDate().isAfter(LocalDate.now())){
                userDto.setPremium(true);
            } else {
                userDto.setPremium(false);
            }
        }

        return userDto;
    }
}
