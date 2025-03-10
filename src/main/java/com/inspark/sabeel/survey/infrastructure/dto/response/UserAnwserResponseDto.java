package com.inspark.sabeel.survey.infrastructure.dto.response;

import java.util.List;

public record UserAnwserResponseDto(UserResponseDto user, List<AnswerResponseDto> answers) {}
