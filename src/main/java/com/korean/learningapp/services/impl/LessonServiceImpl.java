package com.korean.learningapp.services.impl;

import com.github.slugify.Slugify;
import com.korean.learningapp.entities.*;
import com.korean.learningapp.enums.ProgressStatus;
import com.korean.learningapp.enums.TrackType;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.ContentDto;
import com.korean.learningapp.payload.LessonDto;
import com.korean.learningapp.payload.ProgressDto;
import com.korean.learningapp.repositories.*;
import com.korean.learningapp.services.ContentService;
import com.korean.learningapp.services.FileService;
import com.korean.learningapp.services.LessonService;
import com.korean.learningapp.utils.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class LessonServiceImpl implements LessonService {

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private ModelMapper mapper;

    @Autowired
    private FileService fileService;

    @Autowired
    private LevelRepository levelRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ContentRepository contentRepository;

    @Autowired
    private ProgressRepository progressRepository;

    @Autowired
    private ContentService contentService;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private Slugify slugify;

    @Autowired
    private AuthUtil authUtil;

    @Value("${upload.base.url}")
    private String uploadBaseUrl;
    private final String uploadLessonImgDir = "lesson/";

    @Override
    public List<LessonDto> getAllLessonsByCourseSlug(String courseSlug) {

        User loggedInUser = authUtil.getLoggedInUser();

        //Get all lesson
        List<LessonDto> lessonResponse = lessonRepository.findAllByCourseSlug(courseSlug)
                .stream()
                .map(leson -> {
                    LessonDto lessonTemp = mapper.map(leson, LessonDto.class);
                    lessonTemp.setLessonThumbnail(conductLessonImgUrl(lessonTemp.getLessonThumbnail()));
                    return lessonTemp;
                })
                .toList();

        //Set lesson progress
        lessonResponse.forEach(lesson -> {

            List<ContentDto> contentDtos = contentService.getAllContentsByLesson(lesson.getLessonSlug());

            ProgressDto progressDto = lessonProgressBuilder(contentDtos, lesson);

            lesson.setMyProgress(progressDto);
            lesson.setContents(contentDtos);

        });

        return lessonResponse;
    }

    @Override
    public LessonDto getLessonBySlug(String lessonSlug) {

        User loggedInUser = authUtil.getLoggedInUser();

        Lesson lesson = lessonRepository.findLessonByLessonSlug(lessonSlug)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy bài học"));

        LessonDto lessonDto = mapper.map(lesson, LessonDto.class);

        List<ContentDto> contentDtos = contentService.getAllContentsByLesson(lessonDto.getLessonSlug());

        ProgressDto progressDto = lessonProgressBuilder(contentDtos, lessonDto);

        lessonDto.setMyProgress(progressDto);
        lessonDto.setContents(contentDtos);

        return lessonDto;
    }


    @Override
    public LessonDto saveLesson(LessonDto lessonDto, MultipartFile file) throws IOException {

        //Conduct lesson slug
        String baseSlug = slugify.slugify(lessonDto.getLessonTitle());
        Integer slugIdx = 1;
        String lessonSlug = baseSlug;
        if(lessonRepository.existsByLessonSlug(baseSlug)) {
            while(true) {
                if (lessonRepository.existsByLessonSlug(baseSlug + "-" + slugIdx.toString())) {
                    slugIdx++;
                } else {
                    break;
                }
            }
            lessonSlug = baseSlug + "-" + slugIdx;
        }

        //Save lesson thumbnail
        String lessonThumbnail = fileService.uploadFile(uploadLessonImgDir, file);

        //Check level
        Level level = levelRepository.findById(lessonDto.getLevel().getLevelId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy cấp độ"));

        //Check course
        Course course = courseRepository.findById(lessonDto.getCourse().getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khóa học"));

        //Check tags
        List<Long> ids = lessonDto.getTags()
                .stream()
                .map(tag -> tag.getTagId())
                .toList();
        List<Tag> tags = tagRepository.findAllById(ids);

        Lesson savedLesson = Lesson.builder()
                .lessonTitle(lessonDto.getLessonTitle())
                .lessonDesc(lessonDto.getLessonDesc())
                .lessonSlug(lessonSlug)
                .requiredMinute(lessonDto.getRequiredMinute())
                .lessonThumbnail(lessonThumbnail)
                .level(level)
                .course(course)
                .tags(tags)
                .build();

        savedLesson = lessonRepository.save(savedLesson);

        return mapper.map(savedLesson, LessonDto.class);
    }

    private String conductLessonImgUrl(String imageName) {
        return uploadBaseUrl.endsWith("/") ? uploadBaseUrl + uploadLessonImgDir + imageName : uploadBaseUrl + "/" + uploadLessonImgDir + imageName;
    }

    private ProgressDto lessonProgressBuilder(List<ContentDto> contentDtos, LessonDto lesson) {
        Integer contentCompleted = contentDtos.stream()
                .filter(contentDto -> contentDto.getMyProgress().getStatus().equals(ProgressStatus.COMPLETED))
                .toList()
                .size();
        ProgressDto progressDto = new ProgressDto(TrackType.LESSON, lesson.getLessonId());
        int percentage = (contentDtos.size() != 0) ? (contentCompleted * 100 / contentDtos.size()) : 0;

        ProgressStatus status = ProgressStatus.NOT_STARTED;
        if(percentage == 100) {
            status = ProgressStatus.COMPLETED;
        } else if (percentage > 0 && percentage <100) {
            status = ProgressStatus.IN_PROGRESS;
        }
        progressDto.setPercentage((double) percentage);
        progressDto.setStatus(status);

        return progressDto;
    }
}
