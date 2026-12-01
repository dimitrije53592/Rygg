package com.beyondperception.rygg.feature.library.ui.paramproviders

import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import com.beyondperception.rygg.feature.auth.domain.Discipline
import com.beyondperception.rygg.feature.library.domain.EntrySource
import com.beyondperception.rygg.feature.library.domain.GpxFileEntry

// Favorite/recorded vs plain/imported — exercises the star, badge and date-vs-imported subtitle.
class GpxFileEntryProvider : PreviewParameterProvider<GpxFileEntry> {
    override val values = sequenceOf(
        previewGpxFileEntry(id = 1L, name = "Mali i Veliki Vukan"),
        previewGpxFileEntry(
            id = 2L,
            name = "Seven Lakes valley",
            discipline = Discipline.RIDE,
            source = EntrySource.IMPORTED,
            isFavorite = false,
            hasTime = false
        )
    )
}
