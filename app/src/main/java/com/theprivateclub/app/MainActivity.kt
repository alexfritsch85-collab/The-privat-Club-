package com.theprivateclub.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import coil.compose.AsyncImage
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090909)
private val Panel = Color(0xFF171613)
private val Panel2 = Color(0xFF201E19)
private val Gold = Color(0xFFD6B66C)
private val Muted = Color(0xFFAAA397)
private val Cream = Color(0xFFF4F0E7)

private data class ClubCategory(val icon: String, val title: String, val subtitle: String)
private val categories = listOf(
    ClubCategory("✦", "Nightlife & VIP", "Tables, guest lists and private parties"),
    ClubCategory("✈", "Travel & Hotels", "Curated stays and private transfers"),
    ClubCategory("♨", "Restaurants", "Fine dining and priority reservations"),
    ClubCategory("◈", "Yachts & Aviation", "Private charters and experiences"),
    ClubCategory("⌖", "Wellness", "Spas, fitness and retreats"),
    ClubCategory("◇", "Fashion & Shopping", "Personal shopping and boutiques"),
    ClubCategory("♛", "Art & Culture", "Galleries, openings and performances"),
    ClubCategory("◎", "Networking", "Meet members and build connections"),
    ClubCategory("◆", "Real Estate", "Exceptional homes and properties"),
    ClubCategory("⌂", "Concierge", "Personal requests and assistance"),
    ClubCategory("⚑", "Sports", "Golf, motorsport and premium access"),
    ClubCategory("☼", "Beach Clubs", "Daybeds and seaside experiences"),
    ClubCategory("♫", "Music", "Concerts and exclusive performances"),
    ClubCategory("✧", "Experiences", "One-of-a-kind moments"),
    ClubCategory("✧", "Business", "Private meetings and introductions"),
    ClubCategory("♡", "Wellbeing", "Lifestyle and personal services"),
    ClubCategory("◉", "Events", "Invitations and member gatherings"),
    ClubCategory("✚", "Transport", "Chauffeur and premium mobility"),
    ClubCategory("🛡", "Private Security", "Personal protection, security drivers and teams")
)

private val translations = mapOf(
    "Deutsch" to listOf("MITGLIEDER ONLY", "EINE WELT JENSEITS DES GEWÖHNLICHEN", "Willkommen in\ndeiner Welt.", "Dein Zugang. Dein Lifestyle. Dein Netzwerk.", "Deine private Welt", "Entdecke den Club", "Erlebnisse entdecken", "Persönlicher Concierge", "Mitgliedschaft", "Dein Zugang"),
    "English" to listOf("MEMBERS ONLY", "A WORLD BEYOND ORDINARY", "Welcome to\nyour world.", "Your access. Your lifestyle. Your network.", "Your private world", "Explore the club", "Discover experiences", "Personal concierge", "Membership", "Your access"),
    "Español" to listOf("SOLO MIEMBROS", "UN MUNDO EXTRAORDINARIO", "Bienvenido a\ntu mundo.", "Tu acceso. Tu estilo de vida. Tu red.", "Tu mundo privado", "Explora el club", "Descubrir experiencias", "Conserjería personal", "Membresía", "Tu acceso"),
    "Русский" to listOf("ТОЛЬКО ДЛЯ ЧЛЕНОВ", "МИР ЗА ГРАНЬЮ ОБЫЧНОГО", "Добро пожаловать\nв свой мир.", "Твой доступ. Твой стиль жизни. Твои связи.", "Твой личный мир", "Открой клуб", "Открыть впечатления", "Персональный консьерж", "Членство", "Твой доступ"),
    "العربية" to listOf("للأعضاء فقط", "عالم يتجاوز المألوف", "مرحباً بك في\nعالمك.", "دخولك. أسلوب حياتك. شبكتك.", "عالمك الخاص", "استكشف النادي", "اكتشف التجارب", "خدمة الكونسيرج الشخصية", "العضوية", "مستوى وصولك"),
    "Français" to listOf("MEMBRES UNIQUEMENT", "UN MONDE HORS DU COMMUN", "Bienvenue dans\nvotre univers.", "Votre accès. Votre style de vie. Votre réseau.", "Votre monde privé", "Explorer le club", "Découvrir des expériences", "Conciergerie personnelle", "Adhésion", "Votre accès")
)


private fun categoryImage(title: String): String = when {
    title.contains("Nachtleben", true) -> "https://images.unsplash.com/photo-1519671482749-fd09be7ccebf?w=1000"
    title.contains("Reisen", true) || title.contains("Hotel", true) -> "https://images.unsplash.com/photo-1571896349842-33c89424de2d?w=1000"
    title.contains("Restaurant", true) -> "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=1000"
    title.contains("Yachten", true) || title.contains("Flugreisen", true) -> "https://images.unsplash.com/photo-1569263979104-865ab7cd8d13?w=1000"
    title.contains("Wellness", true) -> "https://images.unsplash.com/photo-1540555700478-4be289fbecef?w=1000"
    title.contains("Mode", true) -> "https://images.unsplash.com/photo-1483985988355-763728e1935b?w=1000"
    title.contains("Kunst", true) -> "https://images.unsplash.com/photo-1579783902614-a3fb3927b6a5?w=1000"
    title.contains("Beachclub", true) -> "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=1000"
    title.contains("Event", true) -> "https://images.unsplash.com/photo-1511795409834-ef04bbd61622?w=1000"
    title.contains("Transport", true) -> "https://images.unsplash.com/photo-1503376780353-7e6692767b70?w=1000"
    title.contains("Security", true) -> "https://images.unsplash.com/photo-1521791136064-7986c2920216?w=1000"
    else -> "https://images.unsplash.com/photo-1511818966892-d7d671e672a2?w=1000"
}

@Composable
private fun CategoryImageCard(item: ClubCategory, onClick: () -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(17.dp)).background(Panel)
        .border(1.dp, Gold.copy(alpha = .18f), RoundedCornerShape(17.dp)).clickable(onClick = onClick)) {
        Box(Modifier.fillMaxWidth().height(155.dp)) {
            AsyncImage(categoryImage(item.title), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color(0x99000000)))))
            Text(item.title.uppercase(), Modifier.align(Alignment.BottomStart).padding(14.dp), color = Cream, fontSize = 14.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        }
        Row(Modifier.fillMaxWidth().padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(item.subtitle, color = Muted, fontSize = 11.sp)
                Text(when {
                    item.title.contains("Hotel", true) || item.title.contains("Reisen", true) -> "ab 390 € / Nacht"
                    item.title.contains("Restaurant", true) -> "ab 95 € / Person"
                    item.title.contains("Yachten", true) -> "ab 1.200 € / Tag"
                    item.title.contains("Nachtleben", true) -> "ab 250 €"
                    item.title.contains("Beachclub", true) -> "ab 120 € / Tag"
                    else -> "Auf Anfrage"
                }, color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Icon(Icons.Filled.ArrowForward, null, tint = Gold)
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PrivateClubApp() }
    }
}

@Composable
private fun PrivateClubApp() {
    var tab by remember { mutableStateOf("Home") }
    var language by remember { mutableStateOf("Deutsch") }
    var category by remember { mutableStateOf<ClubCategory?>(null) }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, onPrimary = Ink, background = Ink, surface = Panel, onSurface = Cream, secondary = Muted)) {
        CompositionLocalProvider(LocalLayoutDirection provides if (language == "العربية") LayoutDirection.Rtl else LayoutDirection.Ltr) {
            Surface(Modifier.fillMaxSize(), color = Ink) {
                Column {
                    Box(Modifier.weight(1f).fillMaxWidth()) {
                        when {
                            category?.title == "Private Security" -> SecurityDetail { category = null }
                            category != null -> CategoryDetail(category!!) { category = null }
                            tab == "Home" -> HomeScreen(language, { language = it }, { tab = "Discover" }, { tab = "Concierge" })
                            tab == "Discover" -> DiscoverScreen { category = it }
                            tab == "Map" -> MapScreen()
                            tab == "Concierge" -> ConciergeScreen()
                            else -> MyClubScreen()
                        }
                    }
                    if (category == null) {
                        NavigationBar(containerColor = Color(0xFF11110F), contentColor = Gold, tonalElevation = 0.dp) {
                            listOf(
                                Triple("Home", Icons.Filled.Home, "Home"),
                                Triple("Discover", Icons.Filled.Explore, "Discover"),
                                Triple("Map", Icons.Filled.Map, "Map"),
                                Triple("Concierge", Icons.Filled.SupportAgent, "Concierge"),
                                Triple("My Club", Icons.Filled.Person, "My Club")
                            ).forEach { (label, icon, key) ->
                                NavigationBarItem(selected = tab == key, onClick = { tab = key }, icon = { Icon(icon, label) },
                                    label = { Text(label, fontSize = 10.sp, maxLines = 1) },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = Gold, selectedTextColor = Gold,
                                        unselectedIconColor = Muted, unselectedTextColor = Muted, indicatorColor = Panel2))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Header(kicker: String, title: String, subtitle: String? = null) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp)) {
        Text(kicker.uppercase(), color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(7.dp))
        Text(title, color = Cream, fontSize = 29.sp, fontWeight = FontWeight.SemiBold, lineHeight = 34.sp)
        subtitle?.let { Spacer(Modifier.height(6.dp)); Text(it, color = Muted, fontSize = 13.sp) }
    }
}

@Composable
private fun HomeScreen(language: String, onLanguage: (String) -> Unit, onExplore: () -> Unit, onConcierge: () -> Unit) {
    val t = translations[language] ?: translations.getValue("Deutsch")
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 22.dp)) {
        item {
            Row(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("THE PRIVATE CLUB", color = Gold, fontSize = 17.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(t[0], color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                }
                Text("🌐  Deutsch", color = Gold, fontSize = 11.sp)
            }
        }
        item {
            Box(Modifier.fillMaxWidth().padding(horizontal = 18.dp).height(260.dp).clip(RoundedCornerShape(22.dp))
                .border(1.dp, Gold.copy(alpha = .38f), RoundedCornerShape(22.dp)), contentAlignment = Alignment.BottomStart) {
                AsyncImage("https://images.unsplash.com/photo-1533104816931-20fa691ff6ca?w=1200", null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xE6000000)))))
                Column(Modifier.padding(22.dp)) {
                    Text(t[1], color = Gold, fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    Text(t[2], color = Cream, fontSize = 34.sp, lineHeight = 38.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(9.dp))
                    Text(t[3], color = Muted, fontSize = 12.sp)
                }
            }
        }
        item { SectionTitle(t[4], t[5]) }
        item {
            Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                FeatureRow("✦", t[6], "Explore our curated member categories", onExplore)
                FeatureRow("◆", t[7], "Tell us what you need", onConcierge)
            }
        }
        item { SectionTitle(t[8], t[9]) }
        item {
            Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                TierCard("Gold", "Your entry to the private club", "Member community · Selected privileges")
                TierCard("Platinum", "VIP events and priority requests", "Exclusive invitations · Fine hotels and dining")
                TierCard("Black", "The highest level of club access", "Priority concierge · Premium experiences")
                Text("Monthly and annual plans · Invitation access. Demo preview only.", color = Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun SectionTitle(kicker: String, title: String) {
    Column(Modifier.padding(start = 22.dp, end = 22.dp, top = 25.dp, bottom = 12.dp)) {
        Text(kicker.uppercase(), color = Gold, fontSize = 9.sp, letterSpacing = 1.8.sp, fontWeight = FontWeight.Bold)
        Text(title, color = Cream, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun FeatureRow(icon: String, title: String, subtitle: String, action: () -> Unit) {
    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).clickable(onClick = action).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(42.dp).background(Panel2, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Text(icon, color = Gold, fontSize = 21.sp)
        }
        Column(Modifier.weight(1f).padding(start = 13.dp)) {
            Text(title, color = Cream, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
        Icon(Icons.Filled.ChevronRight, null, tint = Gold)
    }
}

@Composable
private fun DiscoverScreen(onSelect: (ClubCategory) -> Unit) {
    var search by remember { mutableStateOf("") }
    val filtered = categories.filter { it.title.contains(search, true) || it.subtitle.contains(search, true) }
    Column(Modifier.fillMaxSize()) {
        Header("The collection", "Discover", "A curated world of privileges and experiences.")
        OutlinedTextField(value = search, onValueChange = { search = it }, modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
            placeholder = { Text("Search categories", color = Muted) }, leadingIcon = { Icon(Icons.Filled.Search, null, tint = Gold) },
            singleLine = true, colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Panel2,
                focusedTextColor = Cream, unfocusedTextColor = Cream, cursorColor = Gold), shape = RoundedCornerShape(14.dp))
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filtered) { item -> CategoryImageCard(item) { onSelect(item) } }
        }
    }
}

@Composable
private fun CategoryDetail(item: ClubCategory, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Text("‹  BACK TO DISCOVER", color = Gold, fontSize = 12.sp, modifier = Modifier.clickable { onBack() })
        Spacer(Modifier.height(45.dp))
        AsyncImage(categoryImage(item.title), null, Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(18.dp)), contentScale = ContentScale.Crop)
        Spacer(Modifier.height(18.dp))
        Text(item.icon, color = Gold, fontSize = 34.sp)
        Text(item.title, color = Cream, fontSize = 30.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Text(item.subtitle, color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(30.dp))
        Text("CURATED FOR MEMBERS", color = Gold, fontSize = 11.sp, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(8.dp))
        Text("Discover selected partners, experiences and privileges in this category. Live listings will appear here once the club directory is connected.",
            color = Cream, fontSize = 14.sp, lineHeight = 22.sp)
    }
}

@Composable
private fun MapScreen() {
    Column(Modifier.fillMaxSize()) {
        Header("Around the world", "Club map", "Explore destinations and partner locations.")
        Box(Modifier.fillMaxWidth().weight(1f).padding(18.dp).background(Panel, RoundedCornerShape(20.dp))
            .border(1.dp, Gold.copy(alpha = .25f), RoundedCornerShape(20.dp)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(28.dp)) {
                Icon(Icons.Filled.Map, null, tint = Gold, modifier = Modifier.size(48.dp))
                Spacer(Modifier.height(14.dp))
                Text("YOUR PRIVATE MAP", color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(8.dp))
                Text("A live map of verified club partners and experiences will appear here when a location provider is connected.",
                    color = Muted, fontSize = 13.sp, lineHeight = 20.sp)
            }
        }
    }
}

@Composable
private fun ConciergeScreen() {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var request by remember { mutableStateOf("") }
    var sent by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        Header("At your service", "Concierge", "Tell us what would make your experience exceptional.")
        if (sent) {
            Column(Modifier.padding(22.dp)) {
                Text("REQUEST SAVED", color = Gold, fontWeight = FontWeight.Bold)
                Text("Thank you.", color = Cream, fontSize = 28.sp, fontWeight = FontWeight.SemiBold)
                Text("This is a local demo. No live concierge team is connected yet.", color = Muted, fontSize = 13.sp)
                Button(onClick = { sent = false; name = ""; email = ""; request = "" }) { Text("NEW REQUEST") }
            }
        } else {
            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FormField("Your name", name) { name = it }
                FormField("Email address", email) { email = it }
                OutlinedTextField(value = request, onValueChange = { request = it }, modifier = Modifier.fillMaxWidth().height(135.dp),
                    placeholder = { Text("Describe your request…", color = Muted) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Panel2,
                        focusedTextColor = Cream, unfocusedTextColor = Cream), shape = RoundedCornerShape(13.dp))
                Button(onClick = { sent = true }, enabled = name.isNotBlank() && email.contains("@") && request.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().height(52.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink),
                    shape = RoundedCornerShape(12.dp)) { Text("SUBMIT DEMO REQUEST", fontWeight = FontWeight.Bold) }
                Text("Demo only — no request is sent to a real concierge.", color = Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun FormField(label: String, value: String, onChange: (String) -> Unit) {
    Column {
        Text(label, color = Muted, fontSize = 11.sp)
        OutlinedTextField(value = value, onValueChange = onChange, modifier = Modifier.fillMaxWidth(), singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold, unfocusedBorderColor = Panel2,
                focusedTextColor = Cream, unfocusedTextColor = Cream, cursorColor = Gold), shape = RoundedCornerShape(13.dp))
    }
}

@Composable
private fun MyClubScreen() {
    Column(Modifier.fillMaxSize()) {
        Header("Your membership", "My Club", "Your private access, all in one place.")
        Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).border(1.dp, Gold.copy(alpha = .4f), RoundedCornerShape(18.dp)).padding(20.dp)) {
                Column {
                    Text("THE PRIVATE CLUB", color = Gold, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(30.dp))
                    Text("PRIVATE MEMBER", color = Cream, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                    Text("MEMBERSHIP PREVIEW", color = Muted, fontSize = 9.sp, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(15.dp))
                    Text("MITGLIEDS-ID  •••• 0000", color = Gold, fontSize = 10.sp)
                }
            }
            Text("MEMBERSHIP TIERS", color = Gold, fontSize = 10.sp, letterSpacing = 1.8.sp, fontWeight = FontWeight.Bold)
            TierCard("Gold", "Dein Einstieg in den Club", "Community · Selected privileges")
            TierCard("Platinum", "VIP-Mitgliedschaft", "Priority requests · Exclusive invitations")
            TierCard("Black", "Elite-Zugang", "Priority concierge · Premium experiences")
            Text("Preview only. No account, payment or access validation is connected.", color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun TierCard(name: String, tagline: String, benefits: String) {
    Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).border(1.dp, Gold.copy(alpha = .18f), RoundedCornerShape(14.dp)).padding(15.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(name.uppercase(), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Text(tagline, color = Cream, fontSize = 12.sp)
            Text(benefits, color = Muted, fontSize = 10.sp)
            Spacer(Modifier.height(6.dp))
            Text(when (name.uppercase()) { "GOLD" -> "79 € / Monat  ·  790 € / Jahr"; "PLATINUM" -> "199 € / Monat  ·  1.990 € / Jahr"; else -> "499 € / Monat  ·  4.990 € / Jahr" }, color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Icon(Icons.Filled.ChevronRight, null, tint = Gold)
    }
}


@Composable
private fun SecurityDetail(onBack: () -> Unit) {
    var bookingType by remember { mutableStateOf("Einzelperson") }
    var role by remember { mutableStateOf("Personenschutz / Bodyguard") }
    var location by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var details by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    val roles = listOf(
        "Personenschutz / Bodyguard",
        "VIP-Begleitschutz",
        "Sicherheitsfahrer",
        "Reiseschutz",
        "Event-Security"
    )

    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 28.dp)) {
        item {
            Column(Modifier.fillMaxWidth().padding(horizontal = 22.dp, vertical = 18.dp)) {
                Text("‹  ZURÜCK ZU DISCOVER", color = Gold, fontSize = 12.sp,
                    modifier = Modifier.clickable { onBack() })
                Spacer(Modifier.height(24.dp))
                Text("PRIVATE SECURITY", color = Gold, fontSize = 10.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Spacer(Modifier.height(8.dp))
                Text("Sicherheit nach
Deinen Wünschen.", color = Cream, fontSize = 30.sp,
                    fontWeight = FontWeight.SemiBold, lineHeight = 35.sp)
                Spacer(Modifier.height(8.dp))
                Text("Wähle eine einzelne Sicherheitskraft oder frage ein komplettes Team an.",
                    color = Muted, fontSize = 13.sp, lineHeight = 20.sp)
                Spacer(Modifier.height(22.dp))
                AsyncImage(
                    "https://images.unsplash.com/photo-1521791136064-7986c2920216?w=1200",
                    null, Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(Modifier.height(22.dp))
                Text("WAS BENÖTIGST DU?", color = Gold, fontSize = 11.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                    listOf("Einzelperson", "Sicherheitsteam").forEach { option ->
                        val selected = bookingType == option
                        Box(
                            Modifier.weight(1f).clip(RoundedCornerShape(12.dp))
                                .background(if (selected) Gold else Panel)
                                .border(1.dp, Gold.copy(alpha = if (selected) 1f else .3f), RoundedCornerShape(12.dp))
                                .clickable { bookingType = option }
                                .padding(vertical = 15.dp, horizontal = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(option, color = if (selected) Ink else Cream,
                                fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text(if (bookingType == "Einzelperson") "PERSON AUSWÄHLEN" else "TEAM-TYP",
                    color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Spacer(Modifier.height(8.dp))
                roles.forEach { option ->
                    Row(
                        Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (role == option) Panel2 else Panel)
                            .border(1.dp, if (role == option) Gold else Gold.copy(alpha = .14f), RoundedCornerShape(12.dp))
                            .clickable { role = option }.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(if (role == option) Icons.Filled.RadioButtonChecked else Icons.Filled.RadioButtonUnchecked,
                            null, tint = Gold)
                        Text(option, Modifier.padding(start = 11.dp).weight(1f),
                            color = Cream, fontSize = 13.sp)
                        if (role == option) Text("AUSGEWÄHLT", color = Gold, fontSize = 9.sp,
                            fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(18.dp))
                FormField("Einsatzort / Stadt", location) { location = it }
                Spacer(Modifier.height(10.dp))
                FormField("Gewünschtes Datum", date) { date = it }
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = details, onValueChange = { details = it },
                    modifier = Modifier.fillMaxWidth().height(115.dp),
                    placeholder = { Text("Dauer, Personenzahl und besondere Wünsche …", color = Muted) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Gold,
                        unfocusedBorderColor = Panel2, focusedTextColor = Cream, unfocusedTextColor = Cream),
                    shape = RoundedCornerShape(13.dp)
                )
                Spacer(Modifier.height(14.dp))
                if (submitted) {
                    Text("ANFRAGE VORBEREITET", color = Gold, fontWeight = FontWeight.Bold)
                    Text("Dies ist aktuell eine Demo. Es wurde noch kein Sicherheitsanbieter kontaktiert.",
                        color = Muted, fontSize = 11.sp, lineHeight = 17.sp)
                }
                Button(
                    onClick = { submitted = true },
                    enabled = location.isNotBlank() && date.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(if (bookingType == "Einzelperson") "PERSON ANFRAGEN" else "SICHERHEITSTEAM ANFRAGEN",
                        fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                Text("Anfrage-Demo · Anbieter, Qualifikationen und Verfügbarkeit müssen vor echten Buchungen geprüft und angebunden werden.",
                    color = Muted, fontSize = 10.sp, lineHeight = 15.sp)
            }
        }
    }
}
