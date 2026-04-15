package com.example.recruitmenttest.ui.home.composables

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.recruitmenttest.data.model.Tour

@Composable
fun TourListItem(
    tour: Tour,
    onTourClick: (Long) -> Unit
) {
    Card(
        onClick = { onTourClick(tour.id) }
    ) {
        ListItem(
            headlineContent = {
                Text(tour.title)
            },
            supportingContent = {
                Text(tour.shortDescription)
            },
            overlineContent = {
                Text(tour.endDate)
            },
            leadingContent = {
                // Image
            },
            trailingContent = {
                Column{
                    Text("Price: ${tour.price}€")
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        )
    }

}