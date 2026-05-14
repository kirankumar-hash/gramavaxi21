package com.rural.gramavaxi

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rural.gramavaxi.data.Animal
import com.rural.gramavaxi.data.AnimalCard
import com.rural.gramavaxi.data.AnimalSpecies
import com.rural.gramavaxi.data.CampEvent
import com.rural.gramavaxi.data.Severity
import com.rural.gramavaxi.data.VaccinationRecord
import com.rural.gramavaxi.data.VaccinationStatus
import com.rural.gramavaxi.ui.GramaVaxiViewModel
import com.rural.gramavaxi.ui.GramaVaxiViewModelFactory
import com.rural.gramavaxi.ui.theme.GramaVaxiTheme
import com.rural.gramavaxi.ui.theme.Green
import com.rural.gramavaxi.ui.theme.Orange
import com.rural.gramavaxi.ui.theme.Red
import com.rural.gramavaxi.ui.theme.Teal
import java.time.LocalDate
import java.time.temporal.ChronoUnit

private enum class Screen(val title: String, val icon: ImageVector) {
    Home("Animals", Icons.Default.Home),
    Calendar("Calendar", Icons.Default.CalendarMonth),
    Alerts("Alerts", Icons.Default.Alarm),
    Settings("Settings", Icons.Default.Settings),
    AddAnimal("Register Animal", Icons.Default.Add),
    Detail("Health Card", Icons.Default.Pets),
    ReportSick("Report Sick", Icons.Default.LocalHospital)
}

class MainActivity : ComponentActivity() {
    private val viewModel: GramaVaxiViewModel by viewModels {
        GramaVaxiViewModelFactory((application as GramaVaxiApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
        }
        setContent {
            GramaVaxiTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    GramaVaxiApp(viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GramaVaxiApp(viewModel: GramaVaxiViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var screen by remember(state.profile) { mutableStateOf(if (state.profile == null) Screen.Settings else Screen.Home) }
    var selectedAnimal by remember { mutableStateOf<Animal?>(null) }

    if (state.profile == null) {
        OnboardingScreen(onSave = { name, village, taluk -> viewModel.saveProfile(name, village, taluk) })
        return
    }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(screen.title, fontWeight = FontWeight.Bold) }) },
        floatingActionButton = {
            if (screen == Screen.Home) {
                FloatingActionButton(onClick = { screen = Screen.AddAnimal }, containerColor = Orange) {
                    Icon(Icons.Default.Add, contentDescription = "Add animal", tint = Color.White)
                }
            }
        },
        bottomBar = {
            NavigationBar {
                listOf(Screen.Home, Screen.Calendar, Screen.Alerts, Screen.Settings).forEach { item ->
                    NavigationBarItem(
                        selected = screen == item,
                        onClick = { screen = item },
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) }
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (screen) {
                Screen.Home -> HomeScreen(
                    farmerName = state.profile?.name.orEmpty(),
                    village = state.profile?.village.orEmpty(),
                    cards = state.animalCards,
                    onAdd = { screen = Screen.AddAnimal },
                    onOpen = {
                        selectedAnimal = it
                        screen = Screen.Detail
                    }
                )
                Screen.AddAnimal -> AddAnimalScreen(
                    onSave = { name, species, breed, dob ->
                        viewModel.addAnimal(name, species, breed, dob)
                        screen = Screen.Home
                    },
                    onCancel = { screen = Screen.Home }
                )
                Screen.Detail -> AnimalDetailScreen(
                    animal = selectedAnimal,
                    records = state.vaccinations.filter { it.animalId == selectedAnimal?.id }.sortedBy { it.nextDueOn },
                    onDone = viewModel::markVaccinated,
                    onReport = { screen = Screen.ReportSick },
                    onBack = { screen = Screen.Home }
                )
                Screen.Calendar -> CalendarScreen(
                    cards = state.animalCards,
                    onDone = viewModel::markVaccinated
                )
                Screen.Alerts -> AlertsScreen(
                    cards = state.animalCards,
                    camps = state.camps,
                    onAddCamp = viewModel::addCamp
                )
                Screen.ReportSick -> ReportSickScreen(
                    animal = selectedAnimal,
                    onSubmit = { animal, symptoms, severity, days ->
                        viewModel.addSickReport(animal, symptoms, severity, days)
                        screen = Screen.Detail
                    },
                    onCancel = { screen = Screen.Detail }
                )
                Screen.Settings -> SettingsScreen(
                    profileName = state.profile?.name.orEmpty(),
                    village = state.profile?.village.orEmpty(),
                    taluk = state.profile?.taluk.orEmpty(),
                    animalCount = state.animalCards.size,
                    reportsCount = state.reports.size,
                    onSave = viewModel::saveProfile
                )
            }
        }
    }
}

@Composable
private fun OnboardingScreen(onSave: (String, String, String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var village by remember { mutableStateOf("") }
    var taluk by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Teal, Green)))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Pets, contentDescription = null, tint = Color.White, modifier = Modifier.size(92.dp))
        Text("Grama-Vaxi", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text("Your Livestock Health Guardian", color = Color.White, fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))
        FormField(value = name, onValue = { name = it }, label = "Farmer name")
        FormField(value = village, onValue = { village = it }, label = "Village")
        FormField(value = taluk, onValue = { taluk = it }, label = "Taluk")
        AnimatedVisibility(error.isNotBlank()) {
            Text(error, color = Color.White, modifier = Modifier.padding(8.dp))
        }
        Button(
            onClick = {
                if (name.isBlank() || village.isBlank() || taluk.isBlank()) {
                    error = "Please fill all fields"
                } else {
                    onSave(name, village, taluk)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) { Text("Start", fontSize = 18.sp) }
    }
}

@Composable
private fun HomeScreen(
    farmerName: String,
    village: String,
    cards: List<AnimalCard>,
    onAdd: () -> Unit,
    onOpen: (Animal) -> Unit
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            HeaderCard(
                title = "Namaskara, $farmerName",
                subtitle = "$village • ${cards.size} animals registered"
            )
        }
        if (cards.isEmpty()) {
            item { EmptyState(onAdd) }
        } else {
            item {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(160.dp),
                    modifier = Modifier.height(((cards.size + 1) / 2 * 230).coerceAtLeast(230).dp),
                    userScrollEnabled = false,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cards) { card ->
                        AnimalCardItem(card = card, onClick = { onOpen(card.animal) })
                    }
                }
            }
        }
    }
}

@Composable
private fun AddAnimalScreen(
    onSave: (String, AnimalSpecies, String, LocalDate) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var species by remember { mutableStateOf(AnimalSpecies.CATTLE) }
    var breed by remember { mutableStateOf("Malnad Gidda") }
    var dobText by remember { mutableStateOf(LocalDate.now().minusYears(1).toString()) }
    var error by remember { mutableStateOf("") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            HeaderCard("Register Animal", "Add a health card and automatic vaccine schedule")
        }
        item {
            CardSection {
                Text("Photo", fontWeight = FontWeight.Bold)
                Box(
                    Modifier
                        .size(140.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Pets, contentDescription = null, modifier = Modifier.size(70.dp), tint = Teal)
                }
                Text("Camera/gallery hooks are ready to add when device testing starts.", color = Color.DarkGray)
            }
        }
        item {
            CardSection {
                Text("Species", fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    SpeciesButton("Cattle", AnimalSpecies.CATTLE, species, Modifier.weight(1f)) { species = it; breed = "Malnad Gidda" }
                    SpeciesButton("Goat", AnimalSpecies.GOAT, species, Modifier.weight(1f)) { species = it; breed = "Osmanabadi" }
                    SpeciesButton("Sheep", AnimalSpecies.SHEEP, species, Modifier.weight(1f)) { species = it; breed = "Bannur" }
                }
            }
        }
        item {
            CardSection {
                FormField(name, { name = it }, "Animal name")
                FormField(breed, { breed = it }, "Breed")
                FormField(dobText, { dobText = it }, "Date of birth (YYYY-MM-DD)", KeyboardType.Text)
                if (error.isNotBlank()) Text(error, color = Red)
            }
        }
        item {
            Button(
                onClick = {
                    val dob = runCatching { LocalDate.parse(dobText) }.getOrNull()
                    if (name.isBlank() || breed.isBlank() || dob == null) {
                        error = "Enter name, breed, and a valid date"
                    } else {
                        onSave(name, species, breed, dob)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) { Text("Save Animal") }
            TextButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) { Text("Cancel") }
        }
    }
}

@Composable
private fun AnimalDetailScreen(
    animal: Animal?,
    records: List<VaccinationRecord>,
    onDone: (VaccinationRecord) -> Unit,
    onReport: () -> Unit,
    onBack: () -> Unit
) {
    if (animal == null) {
        EmptyMessage("No animal selected", onBack)
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Teal),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(animal.name, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text("${animal.species.name.lowercase().replaceFirstChar { it.uppercase() }} • ${animal.breed}", color = Color.White)
                    Text("Age: ${animal.ageLabel} • ID: GV-${animal.id.toString().padStart(4, '0')}", color = Color.White)
                }
            }
        }
        item {
            val next = records.minByOrNull { it.nextDueOn }
            StatusBanner(next)
        }
        item {
            Text("Vaccination Timeline", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        items(records) { record ->
            TimelineRow(record, onDone)
        }
        item {
            OutlinedButton(onClick = onReport, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Default.LocalHospital, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Report Sick")
            }
            TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back to animals") }
        }
    }
}

@Composable
private fun CalendarScreen(cards: List<AnimalCard>, onDone: (VaccinationRecord) -> Unit) {
    val dueThisMonth = cards.filter { it.nextRecord?.nextDueOn?.month == LocalDate.now().month }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { HeaderCard("This Month", "${dueThisMonth.size} vaccinations on the ledger") }
        items(cards.sortedBy { it.nextRecord?.nextDueOn }) { card ->
            DueRow(card, onDone)
        }
    }
}

@Composable
private fun AlertsScreen(
    cards: List<AnimalCard>,
    camps: List<CampEvent>,
    onAddCamp: (String, LocalDate, String, String) -> Unit
) {
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(LocalDate.now().plusDays(7).toString()) }
    var time by remember { mutableStateOf("10:00 AM") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            CardSection {
                Text("Veterinary Camp", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                FormField(location, { location = it }, "Camp location")
                FormField(date, { date = it }, "Date (YYYY-MM-DD)")
                FormField(time, { time = it }, "Time")
                Button(
                    onClick = {
                        runCatching { LocalDate.parse(date) }.getOrNull()?.let {
                            onAddCamp(location, it, time, "Bring due and overdue animals")
                            location = ""
                        }
                    },
                    enabled = location.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Save Camp Alert") }
            }
        }
        item { HeaderCard("Upcoming reminders", "${cards.count { it.status != VaccinationStatus.UP_TO_DATE }} animals need attention") }
        items(camps) { camp ->
            SmallInfoCard("Camp at ${camp.location}", "${camp.date} • ${camp.timeLabel}\n${camp.notes}")
        }
        items(cards.filter { it.status != VaccinationStatus.UP_TO_DATE }) { card ->
            SmallInfoCard("${card.animal.name}: ${card.status.label()}", "Next vaccine: ${card.nextRecord?.vaccineType} on ${card.nextRecord?.nextDueOn}")
        }
    }
}

@Composable
private fun ReportSickScreen(
    animal: Animal?,
    onSubmit: (Animal, List<String>, Severity, Int) -> Unit,
    onCancel: () -> Unit
) {
    if (animal == null) {
        EmptyMessage("No animal selected", onCancel)
        return
    }
    val symptoms = listOf("Fever", "Limping", "Loss of appetite", "Salivation", "Breathing trouble", "Diarrhea")
    var selected by remember { mutableStateOf(setOf<String>()) }
    var severity by remember { mutableStateOf(Severity.MODERATE) }
    var days by remember { mutableStateOf("1") }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { HeaderCard("Illness Report", animal.name) }
        items(symptoms) { symptom ->
            OutlinedButton(
                onClick = { selected = if (symptom in selected) selected - symptom else selected + symptom },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (symptom in selected) "✓ $symptom" else symptom)
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                Severity.values().forEach { item ->
                    OutlinedButton(onClick = { severity = item }, modifier = Modifier.weight(1f)) {
                        Text(if (severity == item) "✓ ${item.name}" else item.name)
                    }
                }
            }
            FormField(days, { days = it }, "Duration in days", KeyboardType.Number)
            Button(
                enabled = selected.isNotEmpty(),
                onClick = { onSubmit(animal, selected.toList(), severity, days.toIntOrNull()?.coerceIn(1, 14) ?: 1) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Send to Vet") }
            Text("For emergencies, contact a veterinary doctor immediately.", color = Red, fontSize = 13.sp)
            TextButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) { Text("Cancel") }
        }
    }
}

@Composable
private fun SettingsScreen(
    profileName: String,
    village: String,
    taluk: String,
    animalCount: Int,
    reportsCount: Int,
    onSave: (String, String, String) -> Unit
) {
    var name by remember(profileName) { mutableStateOf(profileName) }
    var villageText by remember(village) { mutableStateOf(village) }
    var talukText by remember(taluk) { mutableStateOf(taluk) }

    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            CardSection {
                Text("Profile", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                FormField(name, { name = it }, "Farmer name")
                FormField(villageText, { villageText = it }, "Village")
                FormField(talukText, { talukText = it }, "Taluk")
                Button(onClick = { onSave(name, villageText, talukText) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Save Profile")
                }
            }
        }
        item { SmallInfoCard("Language", "English resources are active. Kannada strings are included for localization.") }
        item { SmallInfoCard("Notifications", "WorkManager worker is included for vaccine and camp reminders.") }
        item { SmallInfoCard("Data", "$animalCount animals • $reportsCount illness reports • offline Room database") }
        item { SmallInfoCard("About", "Grama-Vaxi 1.0\nLivestock vaccination ledger for rural farmers.") }
    }
}

@Composable
private fun FormField(
    value: String,
    onValue: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValue,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    )
}

@Composable
private fun HeaderCard(title: String, subtitle: String) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary), shape = RoundedCornerShape(8.dp)) {
        Column(Modifier.fillMaxWidth().padding(18.dp)) {
            Text(title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color.White.copy(alpha = 0.9f))
        }
    }
}

@Composable
private fun CardSection(content: @Composable ColumnScope.() -> Unit) {
    Card(shape = RoundedCornerShape(8.dp), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}

@Composable
private fun SpeciesButton(label: String, value: AnimalSpecies, selected: AnimalSpecies, modifier: Modifier, onSelect: (AnimalSpecies) -> Unit) {
    val isSelected = value == selected
    Button(onClick = { onSelect(value) }, modifier = modifier, contentPadding = PaddingValues(6.dp)) {
        Text(if (isSelected) "✓ $label" else label, textAlign = TextAlign.Center, fontSize = 12.sp)
    }
}

@Composable
private fun AnimalCardItem(card: AnimalCard, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.78f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Teal.copy(alpha = 0.10f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Pets, contentDescription = null, tint = Teal, modifier = Modifier.size(54.dp))
            }
            Text(card.animal.name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            AssistChip(onClick = {}, label = { Text(card.status.label()) }, leadingIcon = { StatusIcon(card.status) })
            Text("Next: ${card.nextRecord?.nextDueOn ?: "Not set"}", fontSize = 12.sp)
        }
    }
}

@Composable
private fun StatusBanner(record: VaccinationRecord?) {
    val status = record?.let { com.rural.gramavaxi.data.VaccineScheduler.status(it.nextDueOn) } ?: VaccinationStatus.DUE_SOON
    val color = status.color()
    Card(colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.12f)), shape = RoundedCornerShape(8.dp)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            StatusIcon(status)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(status.label(), color = color, fontWeight = FontWeight.Bold)
                Text("Next: ${record?.vaccineType ?: "Vaccine"} on ${record?.nextDueOn ?: "not scheduled"}")
            }
        }
    }
}

@Composable
private fun TimelineRow(record: VaccinationRecord, onDone: (VaccinationRecord) -> Unit) {
    CardSection {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(record.vaccineType.name, fontWeight = FontWeight.Bold)
                Text("Last: ${record.administeredOn}")
                Text("Next due: ${record.nextDueOn}")
            }
            Button(onClick = { onDone(record) }) { Text("Done") }
        }
    }
}

@Composable
private fun DueRow(card: AnimalCard, onDone: (VaccinationRecord) -> Unit) {
    val record = card.nextRecord ?: return
    CardSection {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Column(Modifier.weight(1f)) {
                Text(card.animal.name, fontWeight = FontWeight.Bold)
                Text("${record.vaccineType} due ${record.nextDueOn} (${daysLabel(record.nextDueOn)})")
            }
            OutlinedButton(onClick = { onDone(record) }) { Text("Mark done") }
        }
    }
}

@Composable
private fun SmallInfoCard(title: String, subtitle: String) {
    CardSection {
        Text(title, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Color.DarkGray)
    }
}

@Composable
private fun EmptyState(onAdd: () -> Unit) {
    CardSection {
        Icon(Icons.Default.Pets, contentDescription = null, tint = Teal, modifier = Modifier.size(80.dp).align(Alignment.CenterHorizontally))
        Text("Add your first animal", fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        Text("Create a digital health card and vaccine reminders.", textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("Add Animal") }
    }
}

@Composable
private fun EmptyMessage(message: String, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Text(message)
        Button(onClick = onBack) { Text("Back") }
    }
}

@Composable
private fun StatusIcon(status: VaccinationStatus) {
    val icon = if (status == VaccinationStatus.UP_TO_DATE) Icons.Default.CheckCircle else Icons.Default.Warning
    Icon(icon, contentDescription = status.label(), tint = status.color())
}

private fun VaccinationStatus.label(): String = when (this) {
    VaccinationStatus.UP_TO_DATE -> "Up to Date"
    VaccinationStatus.DUE_SOON -> "Due Soon"
    VaccinationStatus.OVERDUE -> "Overdue"
}

private fun VaccinationStatus.color(): Color = when (this) {
    VaccinationStatus.UP_TO_DATE -> Green
    VaccinationStatus.DUE_SOON -> Orange
    VaccinationStatus.OVERDUE -> Red
}

private fun daysLabel(date: LocalDate): String {
    val days = ChronoUnit.DAYS.between(LocalDate.now(), date)
    return when {
        days < 0 -> "${-days} days overdue"
        days == 0L -> "today"
        else -> "in $days days"
    }
}
