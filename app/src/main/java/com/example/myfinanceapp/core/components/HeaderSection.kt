package com.example.myfinanceapp.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfinanceapp.R
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme


@Composable
fun HeaderSection(
    name: String,
    email: String,
    profileImgPainter: Painter,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Hello $name",
                color = colorResource(R.color.darkBlue),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = email,
                color = colorResource(R.color.darkBlue),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
        Image(
            painter = profileImgPainter,
            contentDescription = stringResource(R.string.profile_image),
            modifier = Modifier
                .size(50.dp)
                .clip(shape = CircleShape)
        )
    }
}

@Preview
@Composable
fun HeaderSectionPreview() {
    MyFinanceAppTheme {
        HeaderSection(
            name = "DevDroid",
            email = "mmaduabuchionu@yahoo.com",
            profileImgPainter = painterResource(R.drawable.men)
        )
    }
}