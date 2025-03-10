package com.inspark.sabeel.survey.infrastructure.adapter;

import com.inspark.sabeel.survey.domain.model.PsychologicalState;
import com.inspark.sabeel.survey.domain.port.output.PsychologicalStateRepositoryPort;
import com.inspark.sabeel.survey.infrastructure.entities.PsychologicalStateEntity;
import com.inspark.sabeel.survey.infrastructure.mapper.PsychologicalStateMapper;
import com.inspark.sabeel.survey.infrastructure.repository.PsychologicalStateJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Transactional
public class PsychologicalStateJpaAdapter implements PsychologicalStateRepositoryPort {

    private final PsychologicalStateJpaRepository psychologicalStateJpaRepository;
    private final PsychologicalStateMapper psychologicalStateMapper;

    @Override
    public PsychologicalState saveState(PsychologicalState state) {
        PsychologicalStateEntity entity = psychologicalStateMapper.toEntity(state);
        psychologicalStateJpaRepository.save(entity);
        return state;
    }
}
