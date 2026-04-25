package com.example.myfinanceapp.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfinanceapp.R
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun CircularProgressBar(
    progress: Float,
    max: Float,
    color: Color,
    backgroundColor: Color,
    stroke: Dp,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        drawArc(
            color = backgroundColor,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = stroke.toPx(), cap = StrokeCap.Round)
        )

        drawArc(
            color = color,
            startAngle = -90f,
            sweepAngle = (progress / max) * 360f,
            useCenter = false,
            style = Stroke(width = stroke.toPx(), cap = StrokeCap.Round)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CircularProgressBarPreview() {
    MyFinanceAppTheme {
        CircularProgressBar(
            progress = 60f,
            max = 100f,
            color = colorResource(R.color.blue),
            backgroundColor = colorResource(R.color.lightGrey),
            stroke = 15.dp,
            modifier = Modifier
                .padding(16.dp)
                .size(175.dp)
        )
    }
}