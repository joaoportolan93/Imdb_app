package com.jao.myapplication.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.jao.myapplication.data.Movie
import com.jao.myapplication.viewmodel.MovieViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieApp(viewModel: MovieViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🎬 Movie App", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Barra de busca
            SearchBar(
                query = viewModel.query,
                onQueryChange = { viewModel.query = it },
                onSearch = { viewModel.searchMovies(viewModel.query) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Estados de carregamento e erro
            when {
                viewModel.isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                viewModel.errorMessage != null -> {
                    Text(
                        text = viewModel.errorMessage ?: "",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                viewModel.movies.isEmpty() -> {
                    Text(
                        text = "🔍 Busque por um filme acima!",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                else -> {
                    MovieList(
                        movies = viewModel.movies,
                        onMovieClick = { movie ->
                            viewModel.getMovieDetails(movie.imdbID)
                        }
                    )
                }
            }
        }
        
        // Modal de detalhes (opcional)
        viewModel.selectedMovie?.let { details ->
            MovieDetailsDialog(
                movie = details,
                onDismiss = { viewModel.clearSelectedMovie() }
            )
        }
    }
}

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            label = { Text("Buscar filmes...") },
            modifier = Modifier.weight(1f),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.width(8.dp))
        
        Button(
            onClick = onSearch,
            modifier = Modifier.height(56.dp)
        ) {
            Icon(Icons.Default.Search, contentDescription = "Buscar")
        }
    }
}

@Composable
fun MovieList(
    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(movies) { movie ->
            MovieCard(movie = movie, onClick = { onMovieClick(movie) })
        }
    }
}

@Composable
fun MovieCard(
    movie: Movie,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Pôster
            AsyncImage(
                model = movie.Poster,
                contentDescription = movie.Title,
                modifier = Modifier
                    .width(80.dp)
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )
            
            // Informações
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = movie.Title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Ano: ${movie.Year}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                movie.Type?.let {
                    Text(
                        text = "Tipo: $it",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun MovieDetailsDialog(
    movie: com.jao.myapplication.data.MovieDetail,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(movie.Title, fontWeight = FontWeight.Bold) },
        text = {
            Column {
                AsyncImage(
                    model = movie.Poster,
                    contentDescription = movie.Title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text("⭐ Avaliação: ${movie.imdbRating}/10")
                Text("📅 Ano: ${movie.Year}")
                Text("⏱️ Duração: ${movie.Runtime}")
                Text("🎭 Gênero: ${movie.Genre}")
                Text("🎬 Diretor: ${movie.Director}")
                Spacer(modifier = Modifier.height(8.dp))
                Text("📖 Sinopse:", fontWeight = FontWeight.Bold)
                Text(movie.Plot, style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Fechar")
            }
        }
    )
}
