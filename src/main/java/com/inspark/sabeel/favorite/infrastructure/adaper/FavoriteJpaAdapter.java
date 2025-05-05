package com.inspark.sabeel.favorite.infrastructure.adaper;

import com.inspark.sabeel.favorite.domain.model.Favorite;
import com.inspark.sabeel.favorite.domain.port.output.FavoriteRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteJpaAdapter implements FavoriteRepositoryPort {

	@Override
	public Favorite saveFavorite() {
		return null;
	}

	@Override
	public void deleteFavorite() {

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
