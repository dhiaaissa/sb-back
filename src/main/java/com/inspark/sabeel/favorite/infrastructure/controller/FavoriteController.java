package com.inspark.sabeel.favorite.infrastructure.controller;


import com.inspark.sabeel.favorite.domain.port.input.FavoriteUseCases;
import com.inspark.sabeel.favorite.infrastructure.dto.response.FavoriteJobOfferDto;
import com.inspark.sabeel.favorite.infrastructure.mapper.FavoriteJobOfferMapper;
import com.inspark.sabeel.utils.AuthUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/favorite")
@Tag(name = "FavoriteJobOffer", description = "API for managing favorite job offers")
@RequiredArgsConstructor
public class FavoriteController {


}
