package com.inspark.sabeel.favorite.domain.port.input;

import com.inspark.sabeel.favorite.domain.model.Favorite;

import java.util.List;
import java.util.UUID;

public interface FavoriteUseCases {

	Favorite addFavorite();
	void removeFavorite();
	boolean isFavorited();
	List<Favorite> getFavorite();

}
