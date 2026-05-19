package com.mhous33.retrorazr.app.util

import android.content.Context
import android.media.MediaPlayer

object MediaPlayerUtil {
    private var mediaPlayer: MediaPlayer? = null

    fun playMedia(context: Context?, resource: Int) {
        releaseMediaPlayer()
        mediaPlayer =
            MediaPlayer.create(context, resource)?.apply {
                setOnCompletionListener { releaseMediaPlayer() }
                start()
            }
    }

    fun releaseMediaPlayer() {
        mediaPlayer?.apply {
            setOnCompletionListener(null)
            reset()
            release()
        }
        mediaPlayer = null
    }

    fun getMediaDuration(context: Context?, resource: Int): Long {
        val player = MediaPlayer.create(context, resource)
        val duration = player?.duration?.toLong() ?: 0L
        player?.apply {
            reset()
            release()
        }
        return duration
    }
}
