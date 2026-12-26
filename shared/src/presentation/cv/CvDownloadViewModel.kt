package dev.tomaswild.portfolio.presentation.cv

import androidx.compose.runtime.Immutable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.tomaswild.portfolio.data.content.PortfolioContent
import dev.tomaswild.portfolio.data.cv.CvDownloader
import dev.tomaswild.portfolio.model.AppLanguage
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@Immutable
data class CvDownloadUiState(
    val isDownloading: Boolean = false,
)

sealed interface CvDownloadEvent {
    data object DownloadFailed : CvDownloadEvent
}

class CvDownloadViewModel(
    private val cvDownloader: CvDownloader,
) : ViewModel() {
    private val _uiState = MutableStateFlow(value = CvDownloadUiState())
    val uiState: StateFlow<CvDownloadUiState> = _uiState.asStateFlow()

    private val _events = Channel<CvDownloadEvent>(capacity = Channel.BUFFERED)
    val events: Flow<CvDownloadEvent> = _events.receiveAsFlow()

    fun downloadCv(language: AppLanguage) {
        val fileName = PortfolioContent.cvFileName(language = language) ?: return

        if (_uiState.value.isDownloading) {
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isDownloading = true) }

            try {
                cvDownloader.download(fileName = fileName)
            } catch (e: CancellationException) {
                throw e
            } catch (_: Throwable) {
                _events.send(element = CvDownloadEvent.DownloadFailed)
            } finally {
                _uiState.update { it.copy(isDownloading = false) }
            }
        }
    }
}
