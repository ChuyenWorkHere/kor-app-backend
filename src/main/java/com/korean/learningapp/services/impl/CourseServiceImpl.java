package com.korean.learningapp.services.impl;

import com.github.slugify.Slugify;
import com.korean.learningapp.entities.Course;
import com.korean.learningapp.payload.CourseDto;
import com.korean.learningapp.repositories.CourseRepository;
import com.korean.learningapp.services.CourseService;
import com.korean.learningapp.services.FileService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private Slugify slugify;

    @Autowired
    private FileService fileService;

    private final String uploadDir = "course/";

    @Value("${upload.base.url}")
    private String uploadBaseUrl;

    @Override
    public List<CourseDto> getAllCourses() {
        List<Course> courses = courseRepository.findAll();

        return courses.stream()
                .map(course -> {
                    CourseDto tempDto = modelMapper.map(course, CourseDto.class);
                    tempDto.setImageUrl(conductCourseImgUrl(tempDto.getImageUrl()));
                    return tempDto;
                })
                .toList();
    }

    @Override
    public CourseDto saveCourse(CourseDto courseDto, MultipartFile file) throws IOException {

        String baseSlug = slugify.slugify(courseDto.getCourseName());
        Integer slugIdx = 1;
        String courseSlug = baseSlug;
        if(courseRepository.existsByCourseSlug(baseSlug)) {
            while(true) {
                if (courseRepository.existsByCourseSlug(baseSlug + "-" + slugIdx.toString())) {
                    slugIdx++;
                } else {
                    break;
                }
            }
            courseSlug = baseSlug + "-" + slugIdx;
        }

        String imageUrl = fileService.uploadFile(uploadDir, file);

        Course course = Course.builder()
                .courseName(courseDto.getCourseName())
                .courseSlug(courseSlug)
                .imageUrl(imageUrl)
                .build();

        course = courseRepository.save(course);

        return modelMapper.map(course, CourseDto.class);
    }

    private String conductCourseImgUrl(String imageName) {
        return uploadBaseUrl.endsWith("/") ? uploadBaseUrl + uploadDir + imageName : uploadBaseUrl + "/" + uploadDir + imageName;
    }
}
