package com.example.jc_listapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.jc_listapp.R
import com.example.jc_listapp.ui.theme.Typography

@Preview(showBackground = true)
@Composable
fun Preview(){
    ItemListBasic(text = "Some text ....")
}

@Preview(showBackground = true)
@Composable
fun PreviewAdvanced(){
    ItemListAdvance(mainText = "Some text ....", secondaryText = "", by = "",modifier = Modifier)
}

@Composable
fun ItemListBasic(text: String, modifier: Modifier = Modifier){
    Column(
        modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.common_padding_default)),
    ) {
        Text(text=text,
            modifier,
            style = Typography.headlineSmall
        )
        HorizontalDivider()
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ItemListAdvance(modifier: Modifier,
                    mainText: String,
                    secondaryText: String,
                    by: String = "",
                    imgUrl: String = "",
                    icon: ImageVector? = null
){
    ListItem(
        modifier = modifier,
        headlineContent = {
            Text(text = mainText, style = Typography.headlineMedium)
        },
        supportingContent = {
            Text(text = secondaryText,
                style = Typography.bodyLarge,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingContent = {
            GlideImage(
                model = imgUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(
                        dimensionResource(R.dimen.common_padding_default)))
                    .border(BorderStroke(width = 2.dp, color = Color.Cyan),
                        RoundedCornerShape(
                            dimensionResource(R.dimen.common_padding_default)
                        )
                    )
            )
        },
        trailingContent = {
            if(icon !== null){
                Icon(icon, contentDescription = null)
            }
        },
        overlineContent = {
            if(by.isNotBlank()){
                Text(text = by)
            }
        }
    )
    HorizontalDivider()
}