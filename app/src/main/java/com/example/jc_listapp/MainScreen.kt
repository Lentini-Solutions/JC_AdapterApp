package com.example.jc_listapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowCircleRight
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.jc_listapp.data.Food
import com.example.jc_listapp.data.getAllFoods
import com.example.jc_listapp.data.getCountries
import com.example.jc_listapp.data.getFriends
import com.example.jc_listapp.ui.components.ItemListAdvance
import com.example.jc_listapp.ui.components.ItemListBasic
import com.example.jc_listapp.ui.components.MySpinner

@Composable
fun MainView(modifier: Modifier, onSelectItem: (food: Food) -> Unit){

    val countries = getCountries()
    val friends = getFriends()
    val foods = getAllFoods()

    val buttons = listOf(
        stringResource(R.string.text_foods),
        stringResource(R.string.text_friends)
    )

    var selectedIndex by remember { mutableIntStateOf(0) }

    Column(modifier
        .padding(dimensionResource(R.dimen.common_padding_default))
    ) {

        MySpinner(
            Modifier.fillMaxWidth(),
            label = stringResource(R.string.hint_country),
            items = countries
        )

        //Selector Options
        Box(
            Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            SingleChoiceSegmentedButtonRow(
                modifier.padding(vertical = dimensionResource(R.dimen.common_padding_min))
            ) {
                buttons.forEachIndexed { index, label ->
                    SegmentedButton(shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count =  buttons.size
                    ),
                        onClick = { selectedIndex = index },
                        selected = index == selectedIndex,
                        label = {
                            Text(text = label)
                        }
                    )
                }
            }
        }

        if(selectedIndex == 0){
            //Iteration foods
            Text(text = "Comidas",
                Modifier.padding(top = dimensionResource(R.dimen.common_padding_extra_default))
            )
            LazyColumn {
                items(foods.size){ index ->
                    val food = foods[index]
                    ItemListAdvance(
                        mainText = food.name,
                        secondaryText = food.description,
                        by = food.createdBy,
                        imgUrl = food.imgUrl,
                        modifier = Modifier.clickable{
                            onSelectItem(food)
                        },
                        icon = Icons.Default.ArrowCircleRight
                    )
                }
            }
        }

        if(selectedIndex == 1){
            Text(text = "Amigos",
                Modifier.padding(top = dimensionResource(R.dimen.common_padding_extra_default)))
            Column(Modifier
                .verticalScroll(rememberScrollState())
            ) {
                friends.forEach { friend ->
                    ItemListBasic(text = friend)
                }
            }
        }
    }
}