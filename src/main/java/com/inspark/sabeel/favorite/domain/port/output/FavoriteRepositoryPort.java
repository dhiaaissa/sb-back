package com.inspark.sabeel.favorite.domain.port.output;

import com.inspark.sabeel.favorite.domain.model.Favorite;


import java.util.List;
import java.util.UUID;

public interface FavoriteRepositoryPort {

	Favorite saveFavorite();

	void deleteFavorite();

	boolean isFavorited();

	List<Favorite> getFavorite();

}
