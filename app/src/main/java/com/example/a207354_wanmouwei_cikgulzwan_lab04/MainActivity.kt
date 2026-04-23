package com.example.a207354_wanmouwei_cikgulzwan_lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a207354_wanmouwei_cikgulzwan_lab04.ui.theme.A207354_WANMOUWEI_Cikgulzwan_Lab04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            A207354_WANMOUWEI_Cikgulzwan_Lab04Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MusicApp()
                }
            }
        }
    }
}

// =============================
// Data Class
// =============================
data class Artist(                                                        //修改data
    val name: String,
    val type: String,
    val imageRes: Int

)

// =============================
// ViewModel
// =============================
class MusicViewModel : ViewModel() {
    var searchText by mutableStateOf("")                            //修改搜索栏默认值
    var searchResult by mutableStateOf("")
    var selectedCategory by mutableStateOf("All")                   //修改按钮默认选项

    //新增data class实例
    var currentArtist by mutableStateOf(
        Artist("Joker Xue", "Artist", R.drawable.picture3)
    )

    fun searchSong() {
        searchResult = if (searchText.isNotBlank()) {
            "You searched: $searchText"
        } else {
            "Please enter a song name"                                       //修改搜索结果
        }
    }

    //新增更新artist数据（跨页面共享）
    fun updateArtist(artist: Artist) {
        currentArtist = artist
    }
}

// =============================
// App with Navigation
// =============================
@Composable
fun MusicApp(musicViewModel: MusicViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: "home"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ) {
        Box(modifier = Modifier.weight(1f)) {
            NavHost(
                navController = navController,
                startDestination = "home"                    //修改默认界面
            ) {



                composable("home") {                 //修改底部导航栏名称1
                    HomeScreen(
                        selectedCategory = musicViewModel.selectedCategory,
                        onCategorySelected = { musicViewModel.selectedCategory = it }
                    )
                }

                composable("search") {
                    SearchScreen(
                        searchText = musicViewModel.searchText,
                        onSearchTextChange = { musicViewModel.searchText = it },
                        onSearchClick = { musicViewModel.searchSong() },
                        searchResult = musicViewModel.searchResult
                    )
                }

                composable("library") {
                    LibraryScreen(
                        musicViewModel = musicViewModel,
                        onArtistClick = {
                            navController.navigate("details")
                        }
                    )
                }

                //新增details页面
                composable("details") {
                    DetailsScreen(musicViewModel = musicViewModel)
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        BottomNavigationBar(
            selectedRoute = currentRoute,



            onHomeClick = {
                navController.navigate("home") {                //修改底部导航名称2
                    launchSingleTop = true
                }
            },
            onSearchClick = {
                navController.navigate("search") {
                    launchSingleTop = true
                }
            },
            onLibraryClick = {
                navController.navigate("library") {
                    launchSingleTop = true
                }

            }
        )
    }
}

// =============================
// Home Screen
// =============================
@Composable
fun HomeScreen(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    Column {
        TopHeader()

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {                                                           //新增一个按钮
            CategoryChip(
                text = "All",
                isSelected = selectedCategory == "All",
                onClick = { onCategorySelected("All") }
            )
            CategoryChip(
                text = "Music",
                isSelected = selectedCategory == "Music",
                onClick = { onCategorySelected("Music") }
            )
            CategoryChip(
                text = "Podcasts",
                isSelected = selectedCategory == "Podcasts",
                onClick = { onCategorySelected("Podcasts") }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        RecentPlayCard(
            imageRes = R.drawable.picture1,
            title = "Recently Played: Mikasa"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Artists you like",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            MixCard(
                imageRes = R.drawable.picture2,
                title = "Jay Chou",
                subtitle = "Joker Xue, Ronghao Li and Stefanie Sun"
            )

            MixCard(
                imageRes = R.drawable.picture3,
                title = "Joker Xue",
                subtitle = "Eason Chan, Eric Chou and Mayday"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your Songs",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        SongItem(
            imageRes = R.drawable.picture4,
            title = "你还要我怎样",
            artist = "Joker Xue"
        )

        Spacer(modifier = Modifier.height(12.dp))

        SongItem(
            imageRes = R.drawable.picture5,
            title = "One person thinking about another person",
            artist = "Zeng Peici"
        )
    }
}

@Composable
fun TopHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "M",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = "MusicFlow",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CategoryChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = if (isSelected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.surface
    }

    val textColor = if (isSelected) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Box(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = MaterialTheme.shapes.large
            )
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun RecentPlayCard(
    imageRes: Int,
    title: String
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(56.dp)
                    .clip(MaterialTheme.shapes.small),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun MixCard(
    imageRes: Int,
    title: String,
    subtitle: String
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier.width(180.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(MaterialTheme.shapes.small),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = subtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun SongItem(
    imageRes: Int,
    title: String,
    artist: String
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = title,
                modifier = Modifier
                    .size(56.dp)
                    .clip(MaterialTheme.shapes.small),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(
                    text = title,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = artist,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium
                )

                if (expanded) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "This is a popular song. Tap again to collapse.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

// =============================
// Search Screen
// =============================
@Composable
fun SearchScreen(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onSearchClick: () -> Unit,
    searchResult: String
) {
    Column {
        Text(
            text = "Search",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = searchText,
            onValueChange = onSearchTextChange,
            placeholder = {
                Text("What do you want to listen to?")
            },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                cursorColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onSearchClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            shape = MaterialTheme.shapes.large
        ) {
            Text(
                text = "Search",
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        if (searchResult.isNotEmpty()) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Text(
                    text = searchResult,
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

// =============================
// Library Screen
// =============================
@Composable
fun LibraryScreen(
    musicViewModel: MusicViewModel,
    onArtistClick: () -> Unit
) {
    val artists = listOf(                                               //新增一个artist
        Artist("Joker Xue", "Artist", R.drawable.picture3),
        Artist("JJ Lin", "Artist", R.drawable.picture6),
        Artist("Jay Chou", "Artist", R.drawable.picture2),
    )

    Column {
        Text(
            text = "Your Library",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        artists.forEach { artist ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable {
                        musicViewModel.updateArtist(artist)             //修改data内容
                        onArtistClick()
                    },
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = artist.imageRes),
                        contentDescription = artist.name,
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        //修改data内容



                        Text(
                            text = artist.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = artist.type,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )


                    }
                }
            }
        }
    }
}

// =============================
// Details Screen
// =============================
@Composable
fun DetailsScreen(
    musicViewModel: MusicViewModel
) {
    Column {
        Text(
            text = "Artist Details",
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = MaterialTheme.shapes.medium
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = musicViewModel.currentArtist.imageRes),
                    contentDescription = musicViewModel.currentArtist.name,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column {



                    Text(
                        text = musicViewModel.currentArtist.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = musicViewModel.currentArtist.type,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "This screen gets the selected artist from ViewModel.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

// =============================
// Bottom Navigation
// =============================
@Composable
fun BottomNavigationBar(
    selectedRoute: String,

    onHomeClick: () -> Unit,
    onSearchClick: () -> Unit,
    onLibraryClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.large
            )
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {



        Text(                                                  //修改底部导航栏名称3
            text = "Home",
            color = if (selectedRoute == "home") {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            fontWeight = if (selectedRoute == "home") FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.clickable { onHomeClick() }
        )

        Text(
            text = "Search",
            color = if (selectedRoute == "search") {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            fontWeight = if (selectedRoute == "search") FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.clickable { onSearchClick() }
        )

        Text(
            text = "Library",
            color = if (selectedRoute == "library") {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            },
            fontWeight = if (selectedRoute == "library") FontWeight.Bold else FontWeight.Normal,
            modifier = Modifier.clickable { onLibraryClick() }
        )
    }
}

@Composable
fun AbcScreen(){}



