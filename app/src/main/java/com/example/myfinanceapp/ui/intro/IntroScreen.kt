package com.example.myfinanceapp.ui.intro

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.myfinanceapp.R
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun IntroScreen(
    onClick: () -> Unit,
    modifier: Modifier
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxSize()
    ) {
        val (img, text, btn) = createRefs()
        Image(
            painter = painterResource(R.drawable.intro_pic),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .constrainAs(img) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                }
                .fillMaxSize()
        )

        Text(
            text = "The Best App to \nmanage your \nmoney",
            fontSize = 35.sp,
            lineHeight = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .padding(start = 16.dp, bottom = 24.dp)
                .constrainAs(text) {
                    start.linkTo(parent.start)
                    bottom.linkTo(btn.top)
                }
        )

        Box(
            modifier = Modifier
                .padding(start = 16.dp, bottom = 24.dp)
                .height(50.dp)
                .width(135.dp)
                .border(
                    width = 2.dp,
                    color = colorResource(R.color.lightGrey),
                    shape = RoundedCornerShape(12.dp)
                )
                .background(
                    color = Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                )
                .constrainAs(btn) {
                    start.linkTo(parent.start)
                    bottom.linkTo(parent.bottom)
                }
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Get Started",
                color = Color.White,
                fontWeight = FontWeight.Normal,
                fontSize = 20.sp,
                lineHeight = 22.sp
            )
        }
    }
}

@Preview
@Composable
fun IntroScreenPreview() {
    MyFinanceAppTheme {
        IntroScreen(
            onClick = {},
            modifier = Modifier
        )
    }
}