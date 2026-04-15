package com.example.recruitmenttest.ui.home.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.recruitmenttest.R
import com.example.recruitmenttest.data.model.Tour
import com.example.recruitmenttest.utils.DateUtils
import com.example.recruitmenttest.utils.PriceUtils

@Composable
fun TourListItem(
    tour: Tour,
    onTourClick: (Long) -> Unit
) {
    Card(
        onClick = { onTourClick(tour.id) }
    ) {
        /**
         * A tiny different approach to the design, to conform Material3 specs
         * -> until-date is not below description but above title as overline content
         */
        ListItem(
            headlineContent = {
                Text(tour.title)
            },
            supportingContent = {
                Text(tour.shortDescription)
            },
            overlineContent = {
                Text(DateUtils.formatDate(tour.endDate))
            },
            leadingContent = {
                AsyncImage(
                    model = tour.thumb,
                    contentDescription = tour.title,
                    modifier = Modifier.size(48.dp)
                )
            },
            trailingContent = {
                val formattedPrice = PriceUtils.formatPrice(tour.price)
                Column{
                    Text(stringResource(R.string.list_item_price, formattedPrice))
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        )
    }

}