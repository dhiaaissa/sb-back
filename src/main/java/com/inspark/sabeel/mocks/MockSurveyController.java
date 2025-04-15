package com.inspark.sabeel.mocks;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.QuestionMapper;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyMapper;
import com.inspark.sabeel.survey.infrastructure.repository.SurveyRepository;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mocks/surveys")
@RequiredArgsConstructor
public class MockSurveyController {

  private static final String SURVEYS_FOLDER = "data/surveys";
  private final ObjectMapper objectMapper = new ObjectMapper();
  private final SurveyRepository surveyRepository;
  private final SurveyMapper surveyMapper;
  private final QuestionMapper questionMapper;

  @PostMapping
  public ResponseEntity<List<Survey>> createSurveys() throws IOException {
    List<Survey> surveys = new ArrayList<>();
    ClassPathResource resource = new ClassPathResource(SURVEYS_FOLDER);
    Files.walk(resource.getFile().toPath())
        .filter(Files::isRegularFile)
        .forEach(
            path -> {
              try {
                Survey survey =
                    objectMapper.readValue(path.toFile(), new TypeReference<Survey>() {});
                surveys.add(survey);
                SurveyEntity surveyEntity = surveyMapper.toSurveyEntity(survey);
                surveyEntity.setQuestions(new ArrayList<>());
                survey
                    .getQuestions()
                    .forEach(
                        question -> {
                          QuestionEntity questionEntity =
                              questionMapper.toQuestionEntity(
                                  question, new CycleAvoidingMappingContext());
                          questionEntity.setSurvey(surveyEntity);
                          questionEntity
                              .getOptions()
                              .forEach(option -> option.setQuestion(questionEntity));
                          surveyEntity.getQuestions().add(questionEntity);
                        });
                surveyRepository.save(surveyEntity);
              } catch (IOException e) {
                e.printStackTrace();
              }
            });
    return ResponseEntity.ok().build();
  }
}
