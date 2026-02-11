package com.example.moviescout.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviescout.model.Movie
import com.example.moviescout.viewModel.MovieViewModel


@Composable
fun Titre(name: String) {
    Text(text = "Top 100 des films IMDB",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold

        )
}

@Composable
fun MovieListScreen(viewModel: MovieViewModel = MovieViewModel()) {
    val context = LocalContext.current

    // On charge la liste une seule fois au démarrage de l'écran
    val movies = remember { viewModel.getMovies(context) }

    if (movies.isEmpty()) {
        Text("Aucun film trouvé.")
    } else {
        // Le composant pour les listes
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(movies) { movie ->
                MovieRow(movie)
            }
        }
    }
}

@Composable
fun MovieRow(movie: Movie) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Image du film (avec Coil)
            AsyncImage(
                model = movie.image,
                contentDescription = "Affiche de ${movie.title}",
                modifier = Modifier
                    .size(100.dp, 150.dp) //taille fixe
                    .clip(RoundedCornerShape(8.dp)), // Arrondit les coins
                contentScale = ContentScale.Crop // Remplit le cadre sans déformer l'image
            )

            Spacer(modifier = Modifier.width(16.dp))

            // titre, description, etc ...
            Column {
                Text(
                    text ="${movie.rank} - ${movie.title}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${movie.year} - ${movie.genre.joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Text(
                    text = movie.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Text(
                    text = "⭐ ${movie.rating}/10",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFFFC107) // Couleur dorée
                )
                Text(
                    buildAnnotatedString {
                        append("Lien vers la page Imdb ")
                        withLink(
                            LinkAnnotation.Url(
                                movie.imdbLink,
                                TextLinkStyles(style = SpanStyle(color = Color.Blue))
                            ) )
                        {
                                append(" cliquez ici")
                            }
                    })
            }
        }
    }
}
