package com.example.recruitmenttest.ui.detail.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.recruitmenttest.R
import com.example.recruitmenttest.presentation.detail.TourDetailContract
import com.example.recruitmenttest.utils.DateUtils

@Composable
fun TourDetailContent(
    state: TourDetailContract.State,
    onBookClicked: () -> Unit
) {

    val scrollState = rememberScrollState()
    val tour = state.tour
    if (!state.isLoading) {
        Column(
            modifier = Modifier.fillMaxSize().padding(10.dp).verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            AsyncImage(
                tour.thumb,
                contentDescription = tour.title,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                tour.title,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                tour.description,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                stringResource(R.string.detail_bookable),
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                stringResource(R.string.detail_date_range, DateUtils.formatDate(tour.startDate), DateUtils.formatDate(tour.endDate))
            )

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onBookClicked() }
            ) {
                Row {
                    Image(
                        painterResource(R.drawable.imaginary_logo),
                        modifier = Modifier.size(24.dp),
                        contentDescription = "Default img"
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(stringResource(R.string.detail_book))
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}