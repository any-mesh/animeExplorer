import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.animeexplorer.GetAnimeListQuery

@Composable
fun AnimeScreen(navController: NavController, viewModel: AnimeViewModel = viewModel()) {

    val animeList by viewModel.animeList.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    when {
        isLoading -> {
            Text("Loading...")
        }

        error != null -> {
            Text("Error: $error")
        }

        animeList.isEmpty() -> {
            Text("No Data Found")
        }

        else -> {
            LazyColumn {
                items(animeList) { anime ->
                    AnimeItem(anime) {
                        val title = anime.title?.romaji ?: ""
                        val score = anime.averageScore?.toString() ?: "0"
                        val image = anime.coverImage?.large ?: ""

                        navController.navigate("detail/$title/$score/$image")
                    }
                }
            }
        }
    }
}

@Composable
fun AnimeItem(
    anime: GetAnimeListQuery.Medium,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = onClick
    ) {
        Row(modifier = Modifier.padding(8.dp)) {

            AsyncImage(
                model = anime.coverImage?.large,
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(text = anime.title?.romaji ?: "No Title")
                Text(text = "Score: ${anime.averageScore ?: 0}")
            }
        }
    }
}