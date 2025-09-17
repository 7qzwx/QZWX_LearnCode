/**
 * 2025年9月17日16:10:37   主要是两种写法，都是一样的国旗Card。
 * 重点在第二个约束布局中，使用  modifier = Modifier
 *                                      .fillMaxWidth(0.7f)
 *      保证了能正常放置。*/

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import qzwx.app.qlearn.R

@Composable
fun CountryCard() {
    Surface(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
            .padding(3.dp)
            .wrapContentHeight()
            .border(
                1.dp,
                color = Color.Black
            )
            .shadow(5.dp, RoundedCornerShape(3.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.3f)
                    .weight(0.3f)

            ) {
                Image(
                    painterResource(R.drawable.china),
                    contentDescription = "China Flag"
                )
                Text(
                    "China",
                    fontSize = 16.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    "山西",
                    fontSize = 12.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .weight(0.7f),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    "中华人民共和国",
                    fontSize = 20.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Text(
                    "Asia",
                    fontSize = 14.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    "34个省 663个市",
                    fontSize = 10.sp,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "¥",
                        fontSize = 10.sp,
                        modifier = Modifier
                            .border(
                                shape = CircleShape,
                                width = 1.dp,
                                color = Color.Black
                            )
                            .padding(4.dp)
                    )
                    Text(
                        "人民币",
                        fontSize = 16.sp
                    )
                    Column {
                        Text(
                            "+86",
                            fontSize = 12.sp
                        )
                        Text(
                            ".CN",
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 360)
@Composable
private fun CardPre() {
    ConstrainCard()
}

@Composable
fun ConstrainCard() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .padding(3.dp)

            .wrapContentHeight()
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, Color.Black)
            .shadow(1.dp, RoundedCornerShape(3.dp))

    ) {

        val (guoqi, China, 山西, 中国人民共和国, Asia, 省和市, rmb) = createRefs()

        val guideline = createGuidelineFromStart(0.3f)

        Image(
            painter = painterResource(R.drawable.china),
            contentDescription = "China Flag",
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .constrainAs(guoqi) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    end.linkTo(guideline)
                }
        )
        Text(
            "China",
            fontSize = 16.sp,
            modifier = Modifier.constrainAs(China) {
                start.linkTo(parent.start)
                end.linkTo(guideline)
                top.linkTo(guoqi.bottom)
            }
        )
        Text(
            "山西",
            fontSize = 12.sp,
            modifier = Modifier.constrainAs(山西) {
                start.linkTo(parent.start)
                end.linkTo(guideline)
                top.linkTo(China.bottom)
                bottom.linkTo(parent.bottom)
            }
        )
        Text(
            "中华人民共和国",
            fontSize = 20.sp,
            modifier = Modifier.constrainAs(中国人民共和国) {
                start.linkTo(guideline)
                end.linkTo(parent.end)
                top.linkTo(parent.top)
            }
        )
        Text(
            "Asia",
            fontSize = 14.sp,
            modifier = Modifier.constrainAs(Asia) {
                start.linkTo(guideline)
                end.linkTo(parent.end)
                top.linkTo(中国人民共和国.bottom)
            }
        )
        Text(
            "34个省 663个市",
            fontSize = 10.sp,
            modifier = Modifier.constrainAs(省和市) {
                start.linkTo(guideline)
                end.linkTo(parent.end)
                top.linkTo(Asia.bottom, margin = 5.dp)
            })
        Row(
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(5.dp)
                .constrainAs(rmb) {
                    start.linkTo(guideline)
                    end.linkTo(parent.end)
                    top.linkTo(省和市.bottom, margin = 5.dp)
                    bottom.linkTo(parent.bottom)
                },
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "¥", fontSize = 10.sp,
                modifier = Modifier
                    .border(
                        shape = CircleShape,
                        width = 1.dp,
                        color = Color.Black
                    )
                    .padding(4.dp)

            )
            Text(
                "人民币",
                fontSize = 16.sp,

                )
            Text(
                "+86\n.CN",
                fontSize = 12.sp,
            )
        }
    }
}
