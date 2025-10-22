package com.jao.myapplication.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jao.myapplication.data.Movie
import com.jao.myapplication.data.MovieDetail
import com.jao.myapplication.network.MovieApi
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    // IMPORTANTE: Substitua pela sua API Key!
    private val apiKey = "dab6f11c"
    private val api = MovieApi.create()
    
    // Estados do app
    var movies by mutableStateOf<List<Movie>>(emptyList())
        private set
    
    var query by mutableStateOf("")
    
    var isLoading by mutableStateOf(false)
        private set
    
    var errorMessage by mutableStateOf<String?>(null)
        private set
    
    var selectedMovie by mutableStateOf<MovieDetail?>(null)
        private set
    
    // Função para buscar filmes
    fun searchMovies(searchQuery: String) {
        if (searchQuery.isBlank()) {
            errorMessage = "Digite algo para buscar!"
            return
        }
        
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            
            try {
                val response = api.searchMovies(apiKey, searchQuery)
                
                if (response.Response == "True") {
                    movies = response.Search ?: emptyList()
                    errorMessage = null
                } else {
                    movies = emptyList()
                    errorMessage = response.Error ?: "Nenhum filme encontrado"
                }
            } catch (e: Exception) {
                movies = emptyList()
                errorMessage = "Erro na conexão: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
    
    // Função para buscar detalhes de um filme
    fun getMovieDetails(imdbId: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                selectedMovie = api.getMovieDetails(apiKey, imdbId)
            } catch (e: Exception) {
                errorMessage = "Erro ao carregar detalhes: ${e.message}"
            } finally {
                isLoading = false
            }
        }
    }
    
    // Limpar filme selecionado
    fun clearSelectedMovie() {
        selectedMovie = null
    }
}
