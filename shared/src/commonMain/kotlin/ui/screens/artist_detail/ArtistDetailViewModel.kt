package ui.screens.artist_detail

import data.model.artist.ArtistDetail
import data.repository.Repository
import ui.screens.base.DetailViewModel

class ArtistDetailViewModel(
    repo: Repository,
) : DetailViewModel<Int, ArtistDetail, ArtistDetailUiState>(
    initialState = ArtistDetailUiState(),
    fetch = repo::artistDetail,
    isLoaded = { it.artistDetail != null },
    loadingState = { it.copy(isLoading = true) },
    errorState = { state, message ->
        state.copy(isLoading = false, errorMessage = message)
    },
    successState = { state, detail ->
        state.copy(
            artistDetail = detail,
            artistMovies = detail.combinedCredits?.cast.orEmpty(),
            isLoading = false,
        )
    },
) {
    fun fetchArtistDetail(personId: Int) = load(personId)
}
