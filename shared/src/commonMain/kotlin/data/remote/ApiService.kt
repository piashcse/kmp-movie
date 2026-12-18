package data.remote

import data.model.BaseModel
import data.model.Genre
import data.model.MovieItem
import data.model.TvSeriesItem
import data.model.artist.ArtistDetail
import data.model.celebrities.Celebrity
import data.model.genre.GenreResponse
import data.model.movie_detail.MovieDetail
import data.model.tv_detail.TvSeriesDetail
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.http.URLBuilder
import io.ktor.http.encodedPath

class ApiService {

    private companion object {
        const val DETAIL_APPEND_TO_RESPONSE =
            "credits,recommendations,videos,watch/providers"
    }

    private suspend inline fun <reified T> request(
        path: String,
        noinline configure: URLBuilder.() -> Unit = {},
    ): T = apiClient.get {
        url {
            encodedPath = path
            configure()
        }
    }.body()

    private suspend inline fun <reified T> getPaginated(
        path: String,
        page: Int,
        noinline configure: URLBuilder.() -> Unit = {},
    ): BaseModel<T> = request(path) {
        parameters.append("page", page.toString())
        configure()
    }

    private suspend inline fun <reified T> search(
        path: String,
        query: String,
    ): BaseModel<T> = request(path) {
        parameters.append("query", query)
    }

    // Movie endpoints
    suspend fun nowPlayingMovies(page: Int) = getPaginated<MovieItem>("movie/now_playing", page)
    suspend fun popularMovies(page: Int) = getPaginated<MovieItem>("movie/popular", page)
    suspend fun topRatedMovies(page: Int) = getPaginated<MovieItem>("movie/top_rated", page)
    suspend fun upcomingMovies(page: Int) = getPaginated<MovieItem>("movie/upcoming", page)
    suspend fun movieDetail(movieId: Int) = request<MovieDetail>("movie/$movieId") {
        parameters.append("append_to_response", DETAIL_APPEND_TO_RESPONSE)
    }

    suspend fun movieSearch(searchKey: String) = search<MovieItem>("search/movie", searchKey)

    // TV Series endpoints
    suspend fun airingTodayTvSeries(page: Int) = getPaginated<TvSeriesItem>("tv/airing_today", page)
    suspend fun onTheAirTvSeries(page: Int) = getPaginated<TvSeriesItem>("tv/on_the_air", page)
    suspend fun popularTvSeries(page: Int) = getPaginated<TvSeriesItem>("tv/popular", page)
    suspend fun topRatedTvSeries(page: Int) = getPaginated<TvSeriesItem>("tv/top_rated", page)
    suspend fun tvSeriesDetail(seriesId: Int) = request<TvSeriesDetail>("tv/$seriesId") {
        parameters.append("append_to_response", DETAIL_APPEND_TO_RESPONSE)
    }

    suspend fun tvSeriesSearch(searchKey: String) = search<TvSeriesItem>("search/tv", searchKey)

    // Celebrity endpoints
    suspend fun popularCelebrity(page: Int) = getPaginated<Celebrity>("person/popular", page)
    suspend fun trendingCelebrity(page: Int) = getPaginated<Celebrity>("trending/person/week", page)
    suspend fun celebritySearch(searchKey: String) = search<Celebrity>("search/person", searchKey)
    suspend fun artistDetail(personId: Int) = request<ArtistDetail>("person/$personId") {
        parameters.append("append_to_response", "combined_credits")
    }

    // Genre endpoints
    suspend fun movieGenres(): List<Genre> =
        request<GenreResponse>("genre/movie/list").genres

    suspend fun tvGenres(): List<Genre> =
        request<GenreResponse>("genre/tv/list").genres

    suspend fun moviesByGenre(genreId: Int, page: Int) =
        getPaginated<MovieItem>("discover/movie", page) {
            parameters.append("with_genres", genreId.toString())
        }

    suspend fun tvSeriesByGenre(genreId: Int, page: Int) =
        getPaginated<TvSeriesItem>("discover/tv", page) {
            parameters.append("with_genres", genreId.toString())
        }
}
