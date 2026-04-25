package com.example.myfinanceapp.core.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.myfinanceapp.R
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun CenterStatsCard(
    modifier: Modifier = Modifier
) {
    ConstraintLayout(
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(24.dp)
            )
            .padding(12.dp)
    ) {
        val (progressBar, totalTxt, totalLabel,
            incomeIcon, incomeLabel, incomeValue,
            expenseIcon, expenseLabel, expenseValue
        ) = createRefs()

        CircularProgressBar(
            progress = 60f,
            max = 100f,
            color = colorResource(R.color.blue),
            backgroundColor = colorResource(R.color.lightGrey),
            stroke = 15.dp,
            modifier = Modifier
                .size(175.dp)
                .constrainAs(progressBar) {
                    top.linkTo(parent.top, margin = 16.dp)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
        )
        Text(
            text = "$" + stringResource(R.string.income_bal),
            color = colorResource(R.color.darkBlue),
            fontWeight = FontWeight.Bold,
            fontSize = 21.sp,
            modifier = Modifier
                .constrainAs(totalTxt) {
                    centerTo(progressBar)
                }
        )
        Text(
            text = stringResource(R.string.total),
            color = colorResource(R.color.darkBlue),
            modifier = Modifier
                .constrainAs(totalLabel) {
                    start.linkTo(totalTxt.start)
                    top.linkTo(totalTxt.bottom)
                    end.linkTo(totalTxt.end)
                }
        )

        // Income section
        Image(
            painter = painterResource(R.drawable.income),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(incomeIcon) {
                    top.linkTo(progressBar.bottom, margin = 16.dp)
                    start.linkTo(parent.start, margin = 32.dp)
                }
        )

        Text(
            text = stringResource(R.string.income_label),
            color = colorResource(R.color.darkBlue),
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            modifier = Modifier
                .constrainAs(incomeLabel) {
                    start.linkTo(incomeIcon.end, margin = 16.dp)
                    top.linkTo(incomeIcon.top)
                    bottom.linkTo(incomeIcon.bottom)
                }
        )

        Text(
            text = "$" + stringResource(R.string.income_bal),
            color = Color(0xFF2D9738),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier
                .padding(top = 4.dp)
                .constrainAs(incomeValue) {
                    start.linkTo(incomeLabel.start)
                    top.linkTo(incomeLabel.bottom)
                    end.linkTo(incomeLabel.end)
                }
        )

        // Expense Section
        Image(
            painter = painterResource(R.drawable.expense),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(expenseIcon) {
                    top.linkTo(expenseLabel.top)
                    end.linkTo(expenseLabel.start, margin = 8.dp)
                    bottom.linkTo(expenseLabel.bottom)
                }
        )

        Text(
            text = stringResource(R.string.expense_label),
            color = colorResource(R.color.darkBlue),
            fontWeight = FontWeight.Bold,
            fontSize = 19.sp,
            modifier = Modifier
                .constrainAs(expenseLabel) {
                    end.linkTo(parent.end, margin = 32.dp)
                    top.linkTo(incomeLabel.top)
                    bottom.linkTo(incomeLabel.bottom)
                }
        )

        Text(
            text = "$" + stringResource(R.string.expense_bal),
            color = Color(0xFFeF2642),
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            modifier = Modifier
                .padding(top = 4.dp)
                .constrainAs(expenseValue) {
                    start.linkTo(expenseLabel.start)
                    top.linkTo(expenseLabel.bottom)
                    end.linkTo(expenseLabel.end)
                }
        )

    }


}


@Preview(showBackground = true)
@Composable
fun CenterStatsCardPreview() {
    MyFinanceAppTheme {
        CenterStatsCard()
    }
}