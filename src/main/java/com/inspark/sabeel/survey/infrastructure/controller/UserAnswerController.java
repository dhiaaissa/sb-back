package com.inspark.sabeel.survey.infrastructure.controller;

import com.inspark.sabeel.survey.domain.model.UserAnswer;
import com.inspark.sabeel.survey.domain.port.input.UserAnswerUseCases;
import com.inspark.sabeel.survey.infrastructure.dto.request.UserAnswerRequestDto;
import com.inspark.sabeel.survey.infrastructure.dto.response.UserAnswerResponseDto;
import com.inspark.sabeel.survey.infrastructure.mapper.UserAnswerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/survey/user-answers")
@RequiredArgsConstructor
public class UserAnswerController {

    private final UserAnswerUseCases userAnswerUseCase;
    private final UserAnswerMapper userAnswerMapper;

    @PostMapping("/save")
    public ResponseEntity<List<UserAnswerResponseDto>> saveUserAnswers(@RequestBody List<UserAnswerRequestDto> userAnswerRequestDTOs) {
        List<UserAnswer> userAnswers = userAnswerRequestDTOs.stream()
                .map(userAnswerMapper::toUserAnswer)
                .collect(Collectors.toList());
        userAnswerUseCase.saveUserAnswers(userAnswers);
        List<UserAnswerResponseDto> responseDtos = userAnswers.stream()
                .map(userAnswerMapper::toUserAnswerResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAnswerResponseDto> getUserAnswer(@PathVariable UUID id) {
        UserAnswer userAnswer = userAnswerUseCase.getUserAnswerById(id);
        UserAnswerResponseDto responseDto = userAnswerMapper.toUserAnswerResponseDto(userAnswer);
        return ResponseEntity.ok(responseDto);
    }
}