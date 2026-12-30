package org.project.quitsmoking.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import org.jetbrains.compose.resources.stringResource
import org.project.quitsmoking.ui.theme.padding_8
import quitsmoking.composeapp.generated.resources.Res
import quitsmoking.composeapp.generated.resources.common_cancel
import quitsmoking.composeapp.generated.resources.common_save
import quitsmoking.composeapp.generated.resources.costs_dialog_error_text
import quitsmoking.composeapp.generated.resources.costs_dialog_label_text
import quitsmoking.composeapp.generated.resources.costs_dialog_title_text

// Comma too: it is the decimal separator in Spanish and Catalan.
internal fun parseCost(text: String): Double? =
    text.replace(',', '.').toDoubleOrNull()?.takeIf { it > 0 }

@Composable
fun CostsInputDialog(
    onDismissRequest: () -> Unit,
    onSave: (cost: Double) -> Unit,
    initialCost: String = ""
) {
    var cigarettesPerDay by rememberSaveable { mutableStateOf(initialCost) }
    var isError by rememberSaveable { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(onClick = {
                val cigs = parseCost(cigarettesPerDay)

                if (cigs != null) {
                    onSave(cigs)
                } else {
                    isError = true
                }
            }) {
                Text(stringResource(Res.string.common_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismissRequest) {
                Text(stringResource(Res.string.common_cancel))
            }
        },
        title = {
            Text(stringResource(Res.string.costs_dialog_title_text))
        },
        text = {
            Column {
                OutlinedTextField(
                    value = cigarettesPerDay,
                    onValueChange = {
                        cigarettesPerDay = it
                        isError = false
                    },
                    label = { Text(stringResource(Res.string.costs_dialog_label_text)) },
                    keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Decimal),
                    isError = isError,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                if (isError) {
                    Text(
                        text = stringResource(Res.string.costs_dialog_error_text),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = padding_8)
                    )
                }
            }
        },
    )
}
