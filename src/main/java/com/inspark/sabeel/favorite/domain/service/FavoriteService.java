package com.inspark.sabeel.favorite.domain.service;

import com.inspark.sabeel.favorite.domain.enums.FavoriteType;
import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.domain.port.input.FavoriteUseCases;
import com.inspark.sabeel.favorite.domain.port.output.FavoriteRepositoryPort;
import com.inspark.sabeel.shared.annotation.DomainService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@DomainService
@RequiredArgsConstructor
public class FavoriteService implements FavoriteUseCases {


	@Override
	public Favorite addFavorite() {


	}

	@Override
	public void removeFavorite() {

	}

	@Override
	public boolean isFavorited() {
		return false;
	}

	@Override
	public List<Favorite> getFavorite() {
		return List.of();
	}
}
