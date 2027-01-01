/*
 * Arabic Dub V1.3.0 - live AI dubbing for Android
 */
package com.qwaicode.dobleparsi.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qwaicode.dobleparsi.R
import com.qwaicode.dobleparsi.core.LiveModels
import com.qwaicode.dobleparsi.core.ModelCatalog
import com.qwaicode.dobleparsi.core.Settings

/**
 * Locked single-model display: always uses `gemini-3.5-live-translate-preview`.
 */
@Composable
fun ModelPicker(
    settings: Settings,
    running: Boolean,
    catalog: ModelCatalog,
    onSettingsChange: ((Settings) -> Settings) -> Unit,
    onRefresh: () -> Unit,
    onSeen: () -> Unit
) {
    OutlinedTextField(
        value = LiveModels.TRANSLATE_DEFAULT,
        onValueChange = {},
        readOnly = true,
        enabled = !running,
        singleLine = true,
        label = { Text(str(R.string.model)) },
        supportingText = { Text(str(R.string.model_kind_translate)) },
        shape = RoundedCornerShape(14.dp),
        colors = fieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
}
