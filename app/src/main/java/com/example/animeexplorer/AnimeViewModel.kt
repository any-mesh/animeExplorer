import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeexplorer.GetAnimeListQuery
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AnimeViewModel : ViewModel() {

    private val _animeList = MutableStateFlow<List<GetAnimeListQuery.Medium>>(emptyList())
    val animeList: StateFlow<List<GetAnimeListQuery.Medium>> = _animeList

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    init {
        fetchAnime()
    }

    private fun fetchAnime() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val response = ApolloClientProvider.client
                    .query(GetAnimeListQuery())
                    .execute()

                val list = response.data?.Page?.media?.filterNotNull() ?: emptyList()
                _animeList.value = list

            } catch (e: Exception) {
                _error.value = e.message
            }

            _isLoading.value = false
        }
    }
}