package com.example.jet.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jet.ui.theme.JETTheme

@Composable
fun MyButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    text: String = "Mon Bouton",
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MyButtonPreview() {
    JETTheme {
        MyButton(
            text = "Mon Bouton",
            onClick = {},
        )
    }
}
