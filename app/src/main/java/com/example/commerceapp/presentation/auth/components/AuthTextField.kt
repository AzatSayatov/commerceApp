package com.example.commerceapp.presentation.auth.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.commerceapp.ui.theme.PrimaryGray

@Composable
fun AuthTextField(
    painter: Painter,
    color: Color,
    value: String,
    onValueChange:(String) -> Unit,
    hint: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
    visualTransformation: VisualTransformation = VisualTransformation.None,
    visibleIcon: Boolean = true
){
    Box(modifier = Modifier
        .fillMaxWidth()
        .border(width = 1.dp, color = color, shape = RoundedCornerShape(5.dp))){
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (visibleIcon){
                Icon(
                    modifier = Modifier.size(24.dp),
                    painter = painter,
                    contentDescription = "icon",
                    tint = color)
            }
            BasicTextField(
                modifier = Modifier.padding(start = 10.dp)
                    .fillMaxWidth(),
                value = value,
                onValueChange = {
                    onValueChange(it)
                },
                keyboardOptions = keyboardOptions,
                singleLine = true,
                visualTransformation = visualTransformation,
                decorationBox = { innerTextField ->
                    Box {
                        if (value.isEmpty()) {
                            Text(
                                text = hint,
                                color = PrimaryGray.copy(alpha = 0.6f),
                                fontSize = 14.sp
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }
    }
}