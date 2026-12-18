package ui.screens.tv_series.detail

import data.model.tv_detail.TvSeriesDetail
import data.repository.Repository
import ui.screens.base.DetailViewModel

class TvSeriesDetailViewModel(
    repo: Repository,
) : DetailViewModel<Int, TvSeriesDetail, TvSeriesDetailUiState>(
    initialState = TvSeriesDetailUiState(),
    fetch = repo::tvSeriesDetail,
    isLoaded = { it.tvSeriesDetail != null },
    loadingState = { it.copy(isLoading = true) },
    errorState = { state, message ->
        state.copy(isLoading = false, errorMessage = message)
    },
    successState = { state, detail ->
        state.copy(
            tvSeriesDetail = detail,
            recommendedTvSeries = detail.recommendations?.results.orEmpty(),
            creditTvSeries = detail.credits,
            isLoading = false,
        )
    },
) {
    fun fetchTvSeriesDetails(seriesId: Int) = load(seriesId)
}
