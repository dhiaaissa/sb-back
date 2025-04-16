package com.inspark.sabeel.survey.infrastructure.adapter;

import com.inspark.sabeel.shared.CycleAvoidingMappingContext;
import com.inspark.sabeel.survey.domain.model.Question;
import com.inspark.sabeel.survey.domain.port.output.QuestionRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.entities.QuestionEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.QuestionMapper;
import com.inspark.sabeel.survey.infrastructure.repository.QuestionRepository;
import com.inspark.sabeel.survey.infrastructure.repository.SurveyRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class QuestionJpaAdapter implements QuestionRepositoryPort {

    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;
    private final SurveyRepository surveyRepository;

    @Override
    public Question findQuestionBySurveyIdAndOrder(UUID surveyId, Integer order) {
        QuestionEntity questionEntity = questionRepository
                .findBySurveyIdAndOrder(surveyId, order)
                .orElseThrow(() -> new EntityNotFoundException("Question not found"));
        return questionMapper.toQuestion(questionEntity, new CycleAvoidingMappingContext());
    }

    @Override
    public List<Question> findQuestionsBySurveyId(UUID surveyId) {
        List<QuestionEntity> entities = questionRepository.findBySurveyId(surveyId);
        return entities.stream()
                .map(entity -> questionMapper.toQuestion(entity, new CycleAvoidingMappingContext()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Question> findQuestionById(UUID questionId) {
        return questionRepository
                .findById(questionId)
                .map(entity -> questionMapper.toQuestion(entity, new CycleAvoidingMappingContext()));
    }

    @Override
    public Question saveQuestion(Question question) {
        QuestionEntity questionEntity = questionMapper.toQuestionEntity(question, new CycleAvoidingMappingContext());
        return questionMapper.toQuestion(questionRepository.save(questionEntity), new CycleAvoidingMappingContext());
    }
}
