package com.inspark.sabeel.survey.infrastructure.adapter;

import com.inspark.sabeel.survey.domain.model.Survey;
import com.inspark.sabeel.survey.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.entities.OptionsEntity;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.SurveyMapper;
import com.inspark.sabeel.survey.infrastructure.repository.QuestionRepository;
import com.inspark.sabeel.survey.infrastructure.repository.SurveyRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@Transactional
public class SurveyJpaAdapter implements SurveyRepositoryPort {
    private final SurveyRepository surveyRepository;
    private final QuestionRepository questionRepository;
    private final SurveyMapper surveyMapper;

    @Override
    public Survey saveSurvey(Survey survey) {
        SurveyEntity surveyEntity = surveyMapper.toSurveyEntity(survey);

        if (survey.getQuestions() != null) {
            surveyEntity.setQuestions(
                    survey.getQuestions().stream()
                            .map(
                                    question -> {
                                        QuestionEntity questionEntity = surveyMapper.toQuestionEntity(question);
                                        questionEntity.setSurvey(surveyEntity);
                                        if (question.getOptions() != null) {
                                            questionEntity.setOptions(
                                                    question.getOptions().stream()
                                                            .map(
                                                                    answerOption -> {
                                                                        OptionsEntity optionsEntity =
                                                                                surveyMapper.toAnswerOptionEntity(answerOption);
                                                                        optionsEntity.setQuestion(questionEntity);
                                                                        return optionsEntity;
                                                                    })
                                                            .collect(Collectors.toList()));
                                        }
                                        return questionEntity;
                                    })
                            .collect(Collectors.toList()));
        }

        SurveyEntity savedSurveyEntity = surveyRepository.save(surveyEntity);
        Survey mappedSurvey = surveyMapper.toSurvey(savedSurveyEntity);
        return mappedSurvey;
    }

    @Override
    public Survey findSurveyById(UUID id) {
        SurveyEntity surveyEntity =
                surveyRepository
                        .findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Survey not found"));
        return surveyMapper.toSurvey(surveyEntity);
    }

    @Override
    public void deleteSurveyById(UUID id) {
        surveyRepository.deleteById(id);
    }

    @Override
    public List<Survey> findSurveysByCategory(String category) {
        List<SurveyEntity> surveyEntities = surveyRepository.findByCategory(category);
        return surveyEntities.stream()
                .map(surveyMapper::toSurvey)
                .collect(Collectors.toList());
    }

    @Override
    public List<Survey> findAllSurveys() {
        List<SurveyEntity> surveyEntities = surveyRepository.findAll();
        return surveyEntities.stream()
                .map(surveyMapper::toSurvey)
                .collect(Collectors.toList());
    }
}
