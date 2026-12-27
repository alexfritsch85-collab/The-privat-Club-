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
    ClubCategory("✚", "Transport", "Chauffeur and premium mobility")
)

private val translations = mapOf(
    "Deutsch" to listOf("MITGLIEDER ONLY", "EINE WELT JENSEITS DES GEWÖHNLICHEN", "Willkommen in\ndeiner Welt.", "Dein Zugang. Dein Lifestyle. Dein Netzwerk.", "Deine private Welt", "Entdecke den Club", "Erlebnisse entdecken", "Persönlicher Concierge", "Mitgliedschaft", "Dein Zugang"),
    "English" to listOf("MEMBERS ONLY", "A WORLD BEYOND ORDINARY", "Welcome to\nyour world.", "Your access. Your lifestyle. Your network.", "Your private world", "Explore the club", "Discover experiences", "Personal concierge", "Membership", "Your access"),
    "Español" to listOf("SOLO MIEMBROS", "UN MUNDO EXTRAORDINARIO", "Bienvenido a\ntu mundo.", "Tu acceso. Tu estilo de vida. Tu red.", "Tu mundo privado", "Explora el club", "Descubrir experiencias", "Conserjería personal", "Membresía", "Tu acceso"),
    "Русский" to listOf("ТОЛЬКО ДЛЯ ЧЛЕНОВ", "МИР ЗА ГРАНЬЮ ОБЫЧНОГО", "Добро пожаловать\nв свой мир.", "Твой доступ. Твой стиль жизни. Твои связи.", "Твой личный мир", "Открой клуб", "Открыть впечатления", "Персональный консьерж", "Членство", "Твой доступ"),
    "العربية" to listOf("للأعضاء فقط", "عالم يتجاوز المألوف", "مرحباً بك في\nعالمك.", "دخولك. أسلوب حياتك. شبكتك.", "عالمك الخاص", "استكشف النادي", "اكتشف التجارب", "خدمة الكونسيرج الشخصية", "العضوية", "مستوى وصولك"),
    "Français" to listOf("MEMBRES UNIQUEMENT", "UN MONDE HORS DU COMMUN", "Bienvenue dans\nvotre univers.", "Votre accès. Votre style de vie. Votre réseau.", "Votre monde privé", "Explorer le club", "Découvrir des expériences", "Conciergerie personnelle", "Adhésion", "Votre accès")
)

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
                var expanded by remember { mutableStateOf(false) }
                Box {
                    Text("🌐  $language  ▾", color = Gold, fontSize = 11.sp, modifier = Modifier.clickable { expanded = true })
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, containerColor = Panel) {
                        listOf("Deutsch", "English", "Español", "Русский", "العربية", "Français").forEach { lang ->
                            DropdownMenuItem(text = { Text(lang, color = Cream) }, onClick = { onLanguage(lang); expanded = false })
                        }
                    }
                }
            }
        }
        item {
            Box(Modifier.fillMaxWidth().padding(horizontal = 18.dp).height(230.dp).background(Panel2, RoundedCornerShape(22.dp))
                .border(1.dp, Gold.copy(alpha = .28f), RoundedCornerShape(22.dp)).padding(22.dp), contentAlignment = Alignment.BottomStart) {
                Column {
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
                TierCard("Silver", "Your entry to the private club", "Member community · Selected privileges")
                TierCard("Gold", "VIP events and priority requests", "Exclusive invitations · Fine hotels and dining")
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
        LazyColumn(contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            items(filtered) { item -> FeatureRow(item.icon, item.title, item.subtitle) { onSelect(item) } }
        }
    }
}

@Composable
private fun CategoryDetail(item: ClubCategory, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(22.dp)) {
        Text("‹  BACK TO DISCOVER", color = Gold, fontSize = 12.sp, modifier = Modifier.clickable { onBack() })
        Spacer(Modifier.height(45.dp))
        Text(item.icon, color = Gold, fontSize = 50.sp)
        Spacer(Modifier.height(18.dp))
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
                    Text("MEMBER ID  •••• 0000", color = Gold, fontSize = 10.sp)
                }
            }
            Text("MEMBERSHIP TIERS", color = Gold, fontSize = 10.sp, letterSpacing = 1.8.sp, fontWeight = FontWeight.Bold)
            TierCard("Silver", "Your entry to the club", "Community · Selected privileges")
            TierCard("Gold", "VIP membership", "Priority requests · Exclusive invitations")
            TierCard("Black", "Elite access", "Priority concierge · Premium experiences")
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
        }
        Icon(Icons.Filled.ChevronRight, null, tint = Gold)
    }
}
