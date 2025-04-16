package com.inspark.sabeel.survey.domain.port.output;

import com.inspark.sabeel.survey.domain.model.PsychologicalState;

public interface PsychologicalStateRepositoryPort {
    PsychologicalState saveState(PsychologicalState state);
}
