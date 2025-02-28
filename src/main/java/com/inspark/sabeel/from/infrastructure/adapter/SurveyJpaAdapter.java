package com.inspark.sabeel.from.infrastructure.adapter;


import com.inspark.sabeel.from.domain.model.Survey;
import com.inspark.sabeel.from.domain.port.output.SurveyRepositoryPort;
import com.inspark.sabeel.from.infrastructure.entities.AnswerOptionsEntity;
import com.inspark.sabeel.from.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.from.infrastructure.entities.SurveyEntity;
import com.inspark.sabeel.from.infrastructure.mapper.SurveyMapper;
import com.inspark.sabeel.from.infrastructure.repository.QuestionRepository;
import com.inspark.sabeel.from.infrastructure.repository.SurveyRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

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
            surveyEntity.setQuestions(survey.getQuestions().stream()
                    .map(question -> {
                        QuestionEntity questionEntity = surveyMapper.toQuestionEntity(question);
                        questionEntity.setSurvey(surveyEntity);
                        if (question.getAnswerOptions() != null) {
                            questionEntity.setAnswerOptions(question.getAnswerOptions().stream()
                                    .map(answerOption -> {
                                        AnswerOptionsEntity answerOptionsEntity = surveyMapper.toAnswerOptionEntity(answerOption);
                                        answerOptionsEntity.setQuestion(questionEntity);
                                        return answerOptionsEntity;
                                    })
                                    .collect(Collectors.toList()));
                        }
                        return questionEntity;
                    })
                    .collect(Collectors.toList()));
        }

        SurveyEntity savedSurveyEntity = surveyRepository.save(surveyEntity);
        return surveyMapper.toSurvey(savedSurveyEntity);
    }

    @Override
    public Survey findSurveyById(UUID id) {
        SurveyEntity surveyEntity = surveyRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Survey not found"));
        return surveyMapper.toSurvey(surveyEntity);
    }

    @Override
    public void deleteSurveyById(UUID id) {
        surveyRepository.deleteById(id);
    }
}