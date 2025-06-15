package com.inspark.sabeel.favorite.infrastructure.adapter;

import com.inspark.sabeel.exception.NotFoundException;
import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.domain.port.output.FavoriteRepositoryPort;
import com.inspark.sabeel.favorite.infrastructure.entity.FavoriteEntity;
import com.inspark.sabeel.favorite.infrastructure.mapper.FavoriteMapper;
import com.inspark.sabeel.favorite.infrastructure.repository.FavoriteRepository;
import com.inspark.sabeel.partners.infrastructure.mapper.JobOfferMapper;
import com.inspark.sabeel.partners.infrastructure.mapper.ResourceMapper;
import com.inspark.sabeel.partners.infrastructure.mapper.TrainingMapper;
import com.inspark.sabeel.partners.infrastructure.repository.JobOfferRepository;
import com.inspark.sabeel.partners.infrastructure.repository.TrainingRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.FinancialSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.PsychologicalSupportRepository;
import com.inspark.sabeel.partners.infrastructure.repository.resources.SocialSupportRepository;
import com.inspark.sabeel.users.domain.model.User;
import com.inspark.sabeel.users.infrastructure.mapper.UserMapper;
import com.inspark.sabeel.users.infrastructure.repository.UserRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteJpaAdapter implements FavoriteRepositoryPort {
  private final FavoriteRepository favoriteRepository;
  private final UserRepository userRepository;
  private final TrainingRepository trainingRepository;
  private final JobOfferRepository jobOfferRepository;
  private final SocialSupportRepository socialSupportRepository;
  private final FinancialSupportRepository financialSupportRepository;
  private final PsychologicalSupportRepository psychologicalSupportRepository;
  private final FavoriteMapper favoriteMapper;
  private final UserMapper userMapper;
  private final TrainingMapper trainingMapper;
  private final JobOfferMapper jobOfferMapper;
  private final ResourceMapper resourceMapper;

  @Override
  public Favorite saveFavorite(Favorite favorite, User user) {

    if (!verifyIsPresent(favorite.getItemId(), favorite.getFavoriteType())) {
      throw new NotFoundException(NotFoundException.NotFoundExceptionType.INVALID_ITEM_ID);
    }

    boolean alreadyExists =
        favoriteRepository
            .findFirstByItemIdAndUsers_Id(favorite.getItemId(), user.getId())
            .isPresent();

    if (alreadyExists) {
      throw new NotFoundException(
          NotFoundException.NotFoundExceptionType.FAVORITE_ITEM_ALREADY_EXISTS);
    }
    var userEntity =
        userRepository
            .findById(user.getId())
            .orElseThrow(
                () ->
                    new NotFoundException(NotFoundException.NotFoundExceptionType.USER_NOT_FOUND));

    FavoriteEntity favoriteEntity = favoriteMapper.toEntity(favorite);
    favoriteEntity.setUsers(userEntity);
    FavoriteEntity savedFavoriteEntity = favoriteRepository.save(favoriteEntity);
    return favoriteMapper.toModel(savedFavoriteEntity);
  }

  @Override
  public List<?> getAllFavoritesByType(FavoriteType favoriteType, UUID userId) {
    // First, get all favorites of specified type for this user
    List<FavoriteEntity> favoriteEntities =
        favoriteRepository.findAllByUsers_IdAndFavoriteType(userId, favoriteType);

    // If no favorites found, return empty list
    if (favoriteEntities.isEmpty()) {
      return List.of();
    }

    // Extract all item IDs from the favorite entities
    List<UUID> itemIds =
        favoriteEntities.stream().map(FavoriteEntity::getItemId).collect(Collectors.toList());

    // Return different types of DTOs based on the favorite type
    return switch (favoriteType) {
      case TRAINING ->
          trainingRepository.findAllByIdIn(itemIds).stream()
              .map(trainingMapper::toModel)
              .map(trainingMapper::toDto)
              .collect(Collectors.toList());

      case JOB_OFFER ->
          jobOfferRepository.findAllByIdIn(itemIds).stream()
              .map(jobOfferMapper::toModel)
              .map(jobOfferMapper::toDto)
              .collect(Collectors.toList());

      case SOCIAL_SUPPORT ->
          socialSupportRepository.findAllByIdIn(itemIds).stream()
              .map(resourceMapper::toSocialSupport)
              .map(resourceMapper::toSocialSupportDto)
              .collect(Collectors.toList());

      case FINANCIAL_SUPPORT ->
          financialSupportRepository.findAllByIdIn(itemIds).stream()
              .map(resourceMapper::toFinancialSupport)
              .map(resourceMapper::toFinancialSupportResponseDto)
              .collect(Collectors.toList());

      case PSYCHOLOGICAL_SUPPORT ->
          psychologicalSupportRepository.findAllByIdIn(itemIds).stream()
              .map(resourceMapper::toPsychologicalSupport)
              .map(resourceMapper::toPsychologicalSupportResponseDto)
              .collect(Collectors.toList());

      default -> List.of();
    };
  }

  @Override
  public void deleteFavorite(UUID itemId) {
    FavoriteEntity favoriteEntity =
        favoriteRepository
            .findByItemId(itemId)
            .orElseThrow(
                () ->
                    new NotFoundException(
                        NotFoundException.NotFoundExceptionType.FAVORITE_ITEM_NOT_FOUND));

    favoriteRepository.delete(favoriteEntity);
  }

  @Override
  public Boolean isExsisted(UUID itemId, UUID userId) {
    return favoriteRepository.existsByItemIdAndUsers_Id(itemId, userId);
  }

  @Override
  public Boolean verifyIsPresent(UUID itemId, FavoriteType favoriteType) {
    return switch (favoriteType) {
      case TRAINING -> trainingRepository.existsById(itemId);
      case JOB_OFFER -> jobOfferRepository.existsById(itemId);
      case SOCIAL_SUPPORT -> socialSupportRepository.existsById(itemId);
      case FINANCIAL_SUPPORT -> financialSupportRepository.existsById(itemId);
      case PSYCHOLOGICAL_SUPPORT -> psychologicalSupportRepository.existsById(itemId);
    };
  }
}
