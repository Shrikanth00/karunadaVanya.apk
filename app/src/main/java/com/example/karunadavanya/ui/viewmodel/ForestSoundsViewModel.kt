package com.example.karunadavanya.ui.viewmodel

import android.app.Application
import android.media.MediaPlayer
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.karunadavanya.ForestSound
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ForestSoundsViewModel(application: Application) : AndroidViewModel(application) {

    private var mediaPlayer: MediaPlayer? = null
    private var progressJob: Job? = null

    private val _currentSound = MutableStateFlow<ForestSound?>(null)
    val currentSound: StateFlow<ForestSound?> = _currentSound.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _playbackProgress = MutableStateFlow(0f)
    val playbackProgress: StateFlow<Float> = _playbackProgress.asStateFlow()

    fun togglePlayPause(sound: ForestSound) {
        if (_currentSound.value?.id == sound.id) {
            if (mediaPlayer?.isPlaying == true) {
                pauseSound()
            } else {
                resumeSound()
            }
        } else {
            playNewSound(sound)
        }
    }

    private fun playNewSound(sound: ForestSound) {
        stopAndRelease()
        _currentSound.value = sound
        
        try {
            mediaPlayer = MediaPlayer.create(getApplication(), sound.audioResId).apply {
                setOnCompletionListener {
                    _isPlaying.value = false
                    _playbackProgress.value = 0f
                    stopProgressUpdate()
                }
                start()
            }
            _isPlaying.value = true
            startProgressUpdate()
        } catch (e: Exception) {
            e.printStackTrace()
            _isPlaying.value = false
        }
    }

    private fun pauseSound() {
        mediaPlayer?.pause()
        _isPlaying.value = false
        stopProgressUpdate()
    }

    private fun resumeSound() {
        mediaPlayer?.start()
        _isPlaying.value = true
        startProgressUpdate()
    }

    private fun stopAndRelease() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
        _isPlaying.value = false
        _playbackProgress.value = 0f
        stopProgressUpdate()
    }

    private fun startProgressUpdate() {
        progressJob?.cancel()
        progressJob = viewModelScope.launch {
            while (true) {
                mediaPlayer?.let {
                    if (it.isPlaying && it.duration > 0) {
                        _playbackProgress.value = it.currentPosition.toFloat() / it.duration
                    }
                }
                delay(500)
            }
        }
    }

    private fun stopProgressUpdate() {
        progressJob?.cancel()
        progressJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopAndRelease()
    }
}
