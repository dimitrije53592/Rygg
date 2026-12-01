package com.beyondperception.rygg.feature.record.service

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import androidx.core.app.NotificationCompat
import com.beyondperception.rygg.R
import com.beyondperception.rygg.core.notification.NotificationBuilder
import com.beyondperception.rygg.core.ui.utils.formatStopwatch
import com.beyondperception.rygg.core.units.MeasurementSystem
import com.beyondperception.rygg.core.units.UnitFormatter
import com.beyondperception.rygg.feature.record.domain.RecordingSnapshot
import com.beyondperception.rygg.feature.record.domain.RecordingState

// Rich foreground notification for an in-progress recording. A per-call strategy: content only —
// channel + small icon come from NotificationHelper's seeded base.
class RecordingNotificationBuilder(
    private val snapshot: RecordingSnapshot,
    private val measurementSystem: MeasurementSystem,
    private val contentPendingIntent: PendingIntent?,
    private val pausePendingIntent: PendingIntent?,
    private val stopPendingIntent: PendingIntent?
) : NotificationBuilder {
    override fun build(context: Context, base: NotificationCompat.Builder): Notification {
        base.setContentTitle(context.getString(R.string.record_notification_title))
            .setContentText(
                context.getString(
                    R.string.record_notification_text,
                    UnitFormatter(context.resources, measurementSystem).distance(snapshot.distanceMeters),
                    formatStopwatch(snapshot.elapsedMillis)
                )
            )
            .setSubText(
                context.getString(
                    if (snapshot.locationOff) R.string.record_notification_location_paused else statusLabelRes(snapshot.state)
                )
            )
            .setContentIntent(contentPendingIntent)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)

        pausePendingIntent?.let {
            val isPaused = snapshot.state == RecordingState.PAUSED || snapshot.state == RecordingState.AUTO_PAUSED
            val title = context.getString(if (isPaused) R.string.record_resume else R.string.record_pause)
            base.addAction(0, title, it)
        }

        stopPendingIntent?.let {
            base.addAction(0, context.getString(R.string.record_stop), it)
        }

        return base.build()
    }

    private fun statusLabelRes(state: RecordingState): Int = when (state) {
        RecordingState.AUTO_PAUSED -> R.string.record_auto_paused
        RecordingState.PAUSED -> R.string.record_paused
        else -> R.string.record_recording
    }
}
