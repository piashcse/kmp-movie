package ui.screens.movie.detail

import data.model.movie_detail.MovieDetail
import data.repository.Repository
import ui.screens.base.DetailViewModel

class MovieDetailViewModel(repo: Repository) : DetailViewModel<Int, MovieDetail, MovieDetailUiState>(
    initialState = MovieDetailUiState(),
    fetch = repo::movieDetail,
    isLoaded = { it.movieDetail != null },
    loadingState = { it.copy(isLoading = true) },
    errorState = { state, message ->
        state.copy(isLoading = false, errorMessage = message)
    },
    successState = { state, detail ->
        state.copy(
            movieDetail = detail,
            recommendedMovies = detail.recommendations?.results.orEmpty(),
            movieCredit = detail.credits,
            isLoading = false,
        )
    },
) {
    fun fetchMovieDetails(movieId: Int) = load(movieId)
}
