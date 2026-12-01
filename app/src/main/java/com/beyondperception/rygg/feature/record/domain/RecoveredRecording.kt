package com.beyondperception.rygg.feature.record.domain

import com.beyondperception.rygg.core.gpx.model.GpxPoint
import com.beyondperception.rygg.feature.auth.domain.Discipline
import java.time.Instant

data class RecoveredRecording(
    val discipline: Discipline,
    val startInstant: Instant,
    val state: RecordingState,
    val elapsedMillis: Long,
    val segments: List<List<GpxPoint>>,
    val waypoints: List<GpxPoint>
)
