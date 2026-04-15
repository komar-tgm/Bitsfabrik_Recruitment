package com.example.recruitmenttest.ui.home.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.recruitmenttest.R
import com.example.recruitmenttest.data.model.Tour

@Composable
fun HomeContent(
    modifier: Modifier,
    tours: List<Tour>,
    onAllClicked: () -> Unit,
    onTop5Clicked: () -> Unit,
    onTourClicked: (Long) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp, horizontal = 4.dp)
    ) {
        stickyHeader {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background       )
            ) {
                TextButton(
                    onClick = {
                        onAllClicked()
                    }
                ) {
                    Text(stringResource(R.string.btn_all))
                }

                TextButton(
                    onClick = {
                        onTop5Clicked()
                    }
                ) {
                    Text(stringResource(R.string.btn_top5))
                }
            }
        }
        items(tours) { tour ->
            TourListItem(tour) { tourID ->
                onTourClicked(tourID)
            }
        }
    }
}