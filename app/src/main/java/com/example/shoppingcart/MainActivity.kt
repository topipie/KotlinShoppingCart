package com.example.shoppingcart

import android.R.attr.contentDescription
import android.R.attr.onClick
import android.R.attr.text
import android.R.attr.title
import android.graphics.drawable.Icon
import android.os.Bundle
import android.os.Debug
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppingcart.ui.ShoppingCartApp
import com.example.shoppingcart.ui.components.CoffeeItem
import com.example.shoppingcart.ui.screens.InfoScreen
import com.example.shoppingcart.ui.theme.ShoppingCartTheme
import com.example.shoppingcart.ui.viewmodel.ShoppingCartViewModel
import kotlinx.coroutines.selects.select
import kotlin.experimental.ExperimentalObjCRefinement
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import com.example.shoppingcart.model.Product
import android.widget.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.ui.semantics.Role.Companion.Button

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShoppingCartTheme {
          //      Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingCartApp(
                        modifier = Modifier.fillMaxSize()
                    )

                }
            }
        }
    }
//}

@Composable
fun ProductCard(
    product: Product,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier.fillMaxWidth()
    ){
        Column(
            modifier = Modifier.fillMaxWidth()

        ){
            Text(product.title)
            Text("Price: ${product.price}")
        }
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    modifier: Modifier,
    cartViewModel: ShoppingCartViewModel
   // coffeeCount: Int,
   // milkCount: Int,
   // totalPrice: Float
) {

    //val totalItems: Int = coffeeCount + milkCount
    //val coffeePrice: Double = coffeeCount * 5.0
    //val milkPrice: Double = milkCount * 1.5

    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount
    val totalPrice = cartViewModel.totalPrice

    Scaffold(
        modifier = modifier,

        topBar = {
            TopAppBar(
                navigationIcon = { IconButton(onClick = {navController.navigateUp()}){
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                } },
                title = {
                    Text(text="Shopping Cart")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "Shopping cart details")
            Button(onClick = {
                navController.navigate("home")
            })
            {
                Text(text = "Return to home")
            }
            Button(onClick = {
                navController.popBackStack()
            })
            {
                Text(text = "Pop back stack")
            }
            //Text(text = "Coffee: $coffeeCount kpl")
            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = {newCount -> cartViewModel.changeCoffeeCount(newCount)}
            )
            //Text(text = "Milk: $milkCount kpl")
            MilkItem(
                price = cartViewModel.milkPrice,
                milkCount = milkCount,
                onMilkCountChange = {newCount -> cartViewModel.changeMilkCount(newCount)}
            )
            Text(text = "Total price: $totalPrice €")
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    cartViewModel: ShoppingCartViewModel
) {

    //var deliveryPrice by remember { mutableDoubleStateOf(0.0) }

    var deliveryPrice = cartViewModel.deliveryPrice

    //var coffeeCount by rememberSaveable { mutableIntStateOf(0) }
    val coffeeCount = cartViewModel.coffeeCount

    // var milkCount by rememberSaveable { mutableIntStateOf(0) }

    var milkCount = cartViewModel.milkCount

    //val subtotal = coffeeCount * 5.0 + milkCount * 1 * 1.50

    val subtotal = cartViewModel.subtotal

   // var totalPrice by remember {
     //   mutableDoubleStateOf(0.0)

   // }

    var totalPrice = cartViewModel.totalPrice

    var expanded by remember {
        mutableStateOf(false)
    }
    Scaffold(
        modifier = modifier,

        topBar = {
            TopAppBar(

                navigationIcon = {
                    IconButton(
                        onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open Menu"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                        expanded = !expanded
                    }
                    ){
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Open submenu"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {
                            expanded = false
                        }
                    ){
                        DropdownMenuItem(
                            text = {
                                Text(text = "Shopping cart")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate(
                               //     "cart/$coffeeCount/$milkCount/$totalPrice"
                                    "cart"
                                )
                            }
                        )
                        DropdownMenuItem(
                        text = {Text(text = "Info")
                        },
                            onClick = {
                                expanded = false
                                navController.navigate("Info")
                            }
                        )
                    }
                },
                title = {
                    Text(text="Shopping")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->


        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ostoskori",
                style = MaterialTheme.typography.headlineMedium
            )
            CoffeeItem(
                price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount -> cartViewModel.changeCoffeeCount(newCount) }
            )
            MilkItem(
                price = cartViewModel.milkPrice,
                milkCount = milkCount,
                onMilkCountChange = { newCount -> cartViewModel.changeMilkCount(newCount) }
            )
            Text(text = "Ostokorin välisumma: %.2f €".format(subtotal))

            DeliverySelector(
                selectedText = cartViewModel.selectedDelivery,
                onDeliveryChange = { option -> cartViewModel.changeDelivery(option) }
            )
            Text(text = "Hinta valitulle toimitustavalle %.2f €".format((deliveryPrice)))

            Button(onClick = {
                // coffeeCount = 0
                //cartViewModel.changeCoffeeCount(0)
                cartViewModel.clearCart()
                //milkCount = 0
            }) {
                Text(text = "Tyhjennä ostoskori")
            }
            CalculateTotal(
                //subtotal = subtotal,
                //deliveryPrice = deliveryPrice,
                //onResultChange = { newResult -> totalPrice = newResult }
                onCalculate = {
                    cartViewModel.calculateTotal()
                }
            )
            Text(
                text = "Loppusumma: %.2f €".format(totalPrice),
                style = MaterialTheme.typography.titleLarge

            )
            Button(
                onClick = {
                    navController.navigate(
                        //"cart/$coffeeCount/$milkCount/$totalPrice"
                        "cart"
                    )
                }
            ) {
                Text(text = "View Shopping cart")
            }
            Button(
                onClick = {
                    cartViewModel.loadProducts()

                },
                enabled = !cartViewModel.isLoading
            ) {
                Text("Load products")
            }
            Text("Products: ${cartViewModel.products.size}")

            if (cartViewModel.errorMessage != null) {
                Text(
                    text = cartViewModel.errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (
                cartViewModel.isLoading && cartViewModel.products.isEmpty()
            ) {
                CircularProgressIndicator()
            } else {
                PullToRefreshBox(
                    isRefreshing = cartViewModel.isLoading,
                    onRefresh = {
                        cartViewModel.loadProducts()
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(cartViewModel.products) { product ->
                            ProductCard(product = product)
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun CalculateTotal(
    onCalculate: () -> Unit

    //subtotal: Double,
    //deliveryPrice: Double,
    //onResultChange: (Double) -> Unit
){
    Button(
        onClick = {
            //val result = subtotal + deliveryPrice
            //onResultChange(result)
            onCalculate()
        }
    ) {
        Text(text = "Laske Loppusumma")
    }
}


@Composable
fun DeliverySelector(
    selectedText: String,
    onDeliveryChange: (String) -> Unit
){
    var expanded by remember {
        mutableStateOf(false)
    }
//    var selectedText by remember { mutableStateOf("Nouto") }

    val deliveryOptions = listOf(
        "Nouto",
        "Normaali toimitus",
        "Pikatoimitus"
    )

    Column {
        Button(
            onClick = {expanded = true}
        ) {
            Text(selectedText)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {expanded = false}
        ) {deliveryOptions.forEach { option -> DropdownMenuItem(
            text = {Text(option)
            },
            onClick = {
                // val price = when (option) {
                //    "Nouto" -> 0.0
                //    "Normaali toimitus" -> 4.9
                //    "Pikatoimitus" -> 9.9
                //    else -> 0.0
                 //       }

                onDeliveryChange(option)
                expanded = false
            }
        ) }
        }
    }
}






@Composable
fun MilkItem(
    price: Double,
    milkCount: Int,onMilkCountChange: (Int) -> Unit
){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Maito %.2f €".format(price))
        Text(text = "Määrä: $milkCount")
        Button(onClick = {
            onMilkCountChange(milkCount+1)
        }) {
            Text (text = "+")
        }
        Button(onClick = {
            onMilkCountChange(milkCount-1)
        },enabled = milkCount > 0
        ) {
            Text (text = "-")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    val navController = rememberNavController()

    //ShoppingCartScreen(
    //    navController = navController
    //)
}