package com.example.myfinanceapp.ui.report

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import com.example.myfinanceapp.core.components.BudgetItem
import com.example.myfinanceapp.core.components.CenterStatsCard
import com.example.myfinanceapp.core.components.GradientHeader
import com.example.myfinanceapp.core.components.SummaryColumns
import com.example.myfinanceapp.domain.BudgetDomain
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun ReportScreen(
    budgets: List<BudgetDomain>,
    onBackClick: () -> Unit,
    modifier: Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        item {
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(420.dp)
            ) {
                val (headerRef, cardRef) = createRefs()
                GradientHeader(
                    onBack = onBackClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .constrainAs(headerRef) {
                            top.linkTo(parent.top)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                )

                CenterStatsCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(horizontal = 24.dp)
                        .constrainAs(cardRef) {
                            top.linkTo(headerRef.bottom)
                            bottom.linkTo(headerRef.bottom)
                            start.linkTo(parent.start)
                            end.linkTo(parent.end)
                        }
                )
            }
        }
        item {
            SummaryColumns(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
                    .background(
                        color = colorResource(R.color.lightBlue),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(4.dp)

            )
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "My budget",
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp,
                    color = colorResource(R.color.darkBlue)
                )

                Text(
                    text = "Edit",
                    color = colorResource(R.color.darkBlue)
                )
            }
        }

        itemsIndexed(items = budgets) { index, item ->
            BudgetItem(
                budget = item,
                index = index,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReportScreenPreview() {
    MyFinanceAppTheme {
        ReportScreen(
            budgets = listOf(
                BudgetDomain("Dodge Challenger SRT Hellcat\uD83D\uDD25", 1200.0, 99.9),
                BudgetDomain("Home Load", 1200.0, 80.8),
                BudgetDomain("Subscription", 1200.0, 10.0),
                BudgetDomain("Car Loan", 1200.0, 30.0)
            ),
            onBackClick = {},
            modifier = Modifier
        )
    }
}