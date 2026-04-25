package com.example.myfinanceapp.core.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.myfinanceapp.R
import com.example.myfinanceapp.domain.BudgetDomain
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme
import java.text.DecimalFormat

@Composable
fun BudgetItem(
    budget: BudgetDomain,
    index: Int,
) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 8.dp, vertical = 2.dp)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(12.dp)
            )
    ) {
        val (progress, title, price, percent) = createRefs()

        CircularProgressBar(
            progress = budget.percentage.toFloat(),
            max = 100f,
            color = if (index % 2 == 1) colorResource(R.color.blue) else colorResource(R.color.pink),
            backgroundColor = colorResource(R.color.lightGrey),
            stroke = 7.dp,
            modifier = Modifier
                .size(70.dp)
                .constrainAs(progress) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start, margin = 16.dp)
                    bottom.linkTo(parent.bottom)
                }
        )

        Text(
            text = budget.title,
            color = Color.Black,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier
                .constrainAs(title) {
                    top.linkTo(progress.top, margin = 8.dp)
                    start.linkTo(progress.end, margin = 8.dp)
                }
        )

        Text(
            text = "$${priceFormat(budget.price)} /Month",
            color = colorResource(R.color.grey),
            modifier = Modifier
                .constrainAs(price) {
                    top.linkTo(title.bottom)
                    start.linkTo(title.start)
                    bottom.linkTo(progress.bottom)
                }
        )

        Text(
            text = "%${budget.percentage}",
            color = if ((index % 2) == 1) colorResource(R.color.blue) else colorResource(R.color.pink),
            modifier = Modifier
                .constrainAs(percent) {
                    centerTo(progress)
                }
        )
    }
}

fun priceFormat(price: Double): String {
    return DecimalFormat("###,###,###,###").format(price)
}

@Preview(showBackground = true)
@Composable
fun BudgetItemPreview() {
    MyFinanceAppTheme {
        BudgetItem(
            budget = BudgetDomain(
                title = "Dodge Challenger Hellcat\uD83D\uDD25",
                price = 60000.0,
                percentage = 59.9
            ),
            index = 1,
        )
    }
}
