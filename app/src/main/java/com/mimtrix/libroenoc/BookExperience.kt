package com.mimtrix.libroenoc

import android.content.Context
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.launch
import kotlin.math.abs

private val Leather = Color(0xFF38251B)
private val Paper = Color(0xFFF3E6C9)
private val Sepia = Color(0xFF49301F)
private val GoldBook = Color(0xFFC49A58)
private val Wine = Color(0xFF6B2835)
private val NightLeather = Color(0xFF171218)
private val NightPaper = Color(0xFF302832)
private val NightInk = Color(0xFFE9DCC3)

private enum class BookScreen { COVER, FRONT_MATTER, INDEX, READING }

private data class FrontMatterPage(
    val title: String,
    val body: String,
    val titlePage: Boolean = false
)

private val frontMatterPages = listOf(
    FrontMatterPage(
        "EL LIBRO DE ENOC",
        "Edición de lectura y estudio\n\nMauro Iván Maidana\n\nFecha de inicio de edición: 18 de noviembre de 2026",
        titlePage = true
    ),
    FrontMatterPage(
        "Dedicatoria",
        "Espacio reservado para la dedicatoria del autor."
    ),
    FrontMatterPage(
        "Nota editorial",
        "Esta edición digital se propone presentar 1 Enoc con una lectura ordenada, referencias de contexto y un diseño inspirado en manuscritos y libros antiguos. La colección conocida como 1 Enoc no es una obra escrita de una sola vez: reúne composiciones de distintos períodos y tradiciones. La edición completa de 108 capítulos se conserva en Ge'ez (etíope clásico); fragmentos arameos y testimonios griegos permiten estudiar su transmisión. Por eso, el texto principal, las variantes, los fragmentos y las explicaciones se identificarán por separado.\n\nNo se incorporarán reconstrucciones como si fueran pasajes conservados. Antes de publicar una traducción, se comprobarán su fuente, su estado de derechos y las diferencias textuales relevantes."
    ),
    FrontMatterPage(
        "Prólogo",
        "El Libro de Enoc ocupa un lugar singular en la literatura antigua. Sus visiones, relatos sobre seres celestiales, viajes por regiones del cosmos, enseñanzas sobre justicia y reflexiones acerca del destino de la humanidad han sido leídos y estudiados durante siglos. Bajo el nombre de Enoc se transmitieron escritos que reflejan diversas épocas y preocupaciones religiosas.\n\nEsta edición busca acompañar al lector sin confundir historia, texto y tradición interpretativa. Se ofrecerá una guía de lectura, un índice de secciones, notas breves y un apéndice documental. Cuando los manuscritos no permitan recuperar una lectura completa, se indicará la condición fragmentaria y no se rellenará el vacío con texto inventado."
    ),
    FrontMatterPage(
        "Prólogo (continuación)",
        "El objetivo es que el libro pueda leerse en la aplicación como una obra continua y, posteriormente, prepararse con cuidado para una edición imprimible. Los borradores de los capítulos 66–108 se identifican como paráfrasis provisionales basadas en la numeración de Charles 1917; no deben confundirse con traducciones literales ni con una edición crítica. La revisión final deberá distinguir el texto transmitido, los suplementos del traductor, las reconstrucciones, las variantes de testigos y las hipótesis histórico-literarias."
    ),
    FrontMatterPage(
        "Introducción histórica",
        "Los estudios académicos describen 1 Enoc como una colección de escritos en torno a Enoc, compuesta en etapas y en su mayor parte originalmente en arameo. La colección se divide habitualmente en cinco grandes unidades: Libro de los Vigilantes (1–36), Parábolas (37–71), Libro Astronómico (72–82), Visiones de los Sueños (83–90) y Epístola de Enoc (91–108). La tradición etíope conserva la obra completa, mientras que los fragmentos de Qumrán y los testimonios griegos permiten reconstruir su historia textual."
    ),
    FrontMatterPage(
        "Introducción histórica (continuación)",
        "Los fragmentos arameos de Qumrán no conservan todas las secciones: la ausencia de una sección en los restos hallados no demuestra por sí sola que nunca haya circulado en ese entorno. Las diferencias entre testimonios se estudiarán con prudencia y se anotarán cuando sean relevantes."
    ),
    FrontMatterPage(
        "Referencias de consulta inicial",
        "James C. VanderKam, “The Book of Enoch and the Qumran Scrolls”, The Oxford Handbook of the Dead Sea Scrolls, Oxford Academic, DOI: 10.1093/oxfordhb/9780199207237.003.0011.\n\nOnline Critical Pseudepigrapha, entrada y aparato introductorio de 1 Enoch: https://pseudepigrapha.org/reader.html?doc=1En.xml\n\nLoren T. Stuckenbruck, estudios sobre las tradiciones enóquicas tempranas y los manuscritos del Mar Muerto.\n\nEstas son referencias de consulta inicial; no implican que todos los pasajes de esta edición hayan sido cotejados con ellas."
    ),
    FrontMatterPage(
        "Organización de los apéndices",
        "Los materiales documentales se mantendrán separados del cuerpo de 1 Enoc. El primer apéndice resume los testigos y fragmentos conocidos, con rangos de correspondencia y límites de evidencia. El segundo distingue obras y tradiciones relacionadas —Libro de los Gigantes, 2 Enoc, 3 Enoc y materiales noáquicos— para evitar que se confundan con capítulos adicionales de la colección de 108 capítulos. Ambos apéndices son borradores documentales y deberán revisarse antes de la edición imprimible definitiva."
    )
)

@Composable
fun BookExperience(celestialPlayer: CelestialAudioPlayer) {
    val context = LocalContext.current
    val prefs = remember(context) { context.getSharedPreferences("enoc_reader", Context.MODE_PRIVATE) }
    val chapters = remember { EnocContent.chapters.distinctBy { it.number }.sortedBy { it.number } }

    var screen by remember { mutableStateOf(BookScreen.COVER) }
    var chapterNo by remember { mutableIntStateOf(prefs.getInt("last_chapter", 1).coerceIn(1, 108)) }
    var pageNo by remember { mutableIntStateOf(prefs.getInt("last_page", 0).coerceAtLeast(0)) }
    var frontPage by remember { mutableIntStateOf(0) }
    var fontScale by remember { mutableFloatStateOf(prefs.getFloat("font_scale", 1f).coerceIn(.8f, 1.5f)) }
    var night by remember { mutableStateOf(prefs.getBoolean("night_mode", false)) }
    var searchQuery by remember { mutableStateOf("") }
    var bookmarks by remember {
        mutableStateOf(
            prefs.getStringSet("bookmarks", emptySet())
                ?.mapNotNull { it.toIntOrNull() }?.toSet() ?: emptySet()
        )
    }
    var bookmarksOnly by remember { mutableStateOf(false) }
    var ambientEnabled by remember { mutableStateOf(false) }
    var ambientVolume by remember { mutableFloatStateOf(.18f) }

    LaunchedEffect(chapterNo, pageNo, fontScale, night, bookmarks) {
        prefs.edit()
            .putInt("last_chapter", chapterNo)
            .putInt("last_page", pageNo.coerceAtLeast(0))
            .putFloat("font_scale", fontScale)
            .putBoolean("night_mode", night)
            .putStringSet("bookmarks", bookmarks.map { it.toString() }.toSet())
            .apply()
    }
    LaunchedEffect(ambientEnabled, ambientVolume) {
        if (ambientEnabled) celestialPlayer.start(ambientVolume) else celestialPlayer.stop()
    }
    DisposableEffect(celestialPlayer) {
        onDispose { celestialPlayer.stop() }
    }

    val selected = chapters.firstOrNull { it.number == chapterNo }
    val filteredChapters = chapters.filter {
        it.matchesQuery(searchQuery) && (!bookmarksOnly || it.number in bookmarks)
    }

    MaterialTheme {
        Surface(Modifier.fillMaxSize(), color = if (night) NightLeather else Leather) {
            when (screen) {
                BookScreen.COVER -> CoverScreen(
                    lastChapter = chapterNo,
                    onOpen = { frontPage = 0; screen = BookScreen.FRONT_MATTER },
                    onContinue = { screen = BookScreen.READING }
                )
                BookScreen.FRONT_MATTER -> FrontMatterScreen(
                    page = frontMatterPages[frontPage],
                    pageNumber = frontPage,
                    pageCount = frontMatterPages.size,
                    night = night,
                    onPrevious = {
                        if (frontPage > 0) frontPage-- else screen = BookScreen.COVER
                    },
                    onNext = {
                        if (frontPage < frontMatterPages.lastIndex) frontPage++
                        else screen = BookScreen.INDEX
                    },
                    onIndex = { screen = BookScreen.INDEX },
                    onSwipe = { direction ->
                        if (direction > 0) {
                            if (frontPage < frontMatterPages.lastIndex) frontPage++
                            else screen = BookScreen.INDEX
                        } else {
                            if (frontPage > 0) frontPage-- else screen = BookScreen.COVER
                        }
                    }
                )
                BookScreen.INDEX -> IndexScreen(
                    chapters = filteredChapters,
                    query = searchQuery,
                    onQuery = { searchQuery = it },
                    bookmarksOnly = bookmarksOnly,
                    onToggleBookmarksOnly = { bookmarksOnly = !bookmarksOnly },
                    bookmarks = bookmarks,
                    ambientEnabled = ambientEnabled,
                    onAmbientEnabled = { ambientEnabled = it },
                    ambientVolume = ambientVolume,
                    onAmbientVolume = { ambientVolume = it },
                    onSelect = { number ->
                        chapterNo = number
                        pageNo = 0
                        screen = BookScreen.READING
                    },
                    onBackToCover = { screen = BookScreen.COVER },
                    onFrontMatter = { frontPage = 1; screen = BookScreen.FRONT_MATTER }
                )
                BookScreen.READING -> ReadingScreen(
                    chapter = selected,
                    chapterNo = chapterNo,
                    pageNo = pageNo,
                    fontScale = fontScale,
                    night = night,
                    bookmarked = chapterNo in bookmarks,
                    onPageChange = { pageNo = it },
                    onChapterChange = { chapterNo = it },
                    onFontDown = { fontScale = (fontScale - .1f).coerceAtLeast(.8f) },
                    onFontUp = { fontScale = (fontScale + .1f).coerceAtMost(1.5f) },
                    onToggleNight = { night = !night },
                    onToggleBookmark = {
                        bookmarks = if (chapterNo in bookmarks) bookmarks - chapterNo else bookmarks + chapterNo
                    },
                    onIndex = { screen = BookScreen.INDEX },
                    onSwipeBackToCover = { screen = BookScreen.COVER }
                )
            }
        }
    }
}

@Composable
private fun CoverScreen(
    lastChapter: Int,
    onOpen: () -> Unit,
    onContinue: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("MAURO IVÁN MAIDANA", color = GoldBook, fontSize = 11.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
            AndroidView(
                modifier = Modifier.fillMaxHeight(.96f).aspectRatio(2f / 3f),
                factory = { viewContext ->
                    WebView(viewContext).apply {
                        settings.javaScriptEnabled = false
                        settings.allowFileAccess = true
                        isVerticalScrollBarEnabled = false
                        isHorizontalScrollBarEnabled = false
                        setBackgroundColor(android.graphics.Color.TRANSPARENT)
                        webViewClient = WebViewClient()
                        loadUrl("file:///android_asset/book_cover.svg")
                    }
                }
            )
        }
        Button(
            onClick = onOpen,
            colors = ButtonDefaults.buttonColors(containerColor = GoldBook),
            modifier = Modifier.fillMaxWidth(.72f)
        ) {
            Text("Abrir el libro", color = Leather, fontWeight = FontWeight.Bold)
        }
        if (lastChapter > 1) {
            TextButton(onClick = onContinue) {
                Text("Continuar lectura · capítulo " + lastChapter, color = Paper)
            }
        }
    }
}

@Composable
private fun FrontMatterScreen(
    page: FrontMatterPage,
    pageNumber: Int,
    pageCount: Int,
    night: Boolean,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onIndex: () -> Unit,
    onSwipe: (Int) -> Unit
) {
    val paper = if (night) NightPaper else Paper
    val ink = if (night) NightInk else Sepia
    Column(Modifier.fillMaxSize().padding(horizontal = 9.dp, vertical = 10.dp)) {
        Box(
            Modifier.weight(1f).fillMaxWidth()
                .background(Color(0xFF2B1B14), RoundedCornerShape(8.dp))
                .padding(6.dp)
                .pointerInput(pageNumber) {
                    var drag = 0f
                    detectHorizontalDragGestures(
                        onDragStart = { drag = 0f },
                        onDragEnd = {
                            if (drag < -55f) onSwipe(1)
                            else if (drag > 55f) onSwipe(-1)
                            drag = 0f
                        },
                        onDragCancel = { drag = 0f },
                        onHorizontalDrag = { _, amount -> drag += amount }
                    )
                }
        ) {
            Column(
                Modifier.fillMaxSize()
                    .background(paper, RoundedCornerShape(4.dp))
                    .border(1.dp, GoldBook.copy(alpha = .7f), RoundedCornerShape(4.dp))
                    .padding(horizontal = 28.dp, vertical = 30.dp),
                horizontalAlignment = if (page.titlePage) Alignment.CenterHorizontally else Alignment.Start,
                verticalArrangement = if (page.titlePage) Arrangement.Center else Arrangement.Top
            ) {
                if (page.titlePage) {
                    Text("✦", color = GoldBook, fontSize = 30.sp)
                    Spacer(Modifier.height(28.dp))
                    Text(page.title, color = ink, fontSize = 25.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(18.dp))
                    HorizontalDivider(color = GoldBook)
                    Spacer(Modifier.height(18.dp))
                    Text(page.body, color = ink, fontSize = 16.sp, lineHeight = 27.sp, textAlign = TextAlign.Center, fontFamily = FontFamily.Serif)
                } else {
                    Text(page.title.uppercase(), color = GoldBook, fontSize = 11.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    HorizontalDivider(color = GoldBook.copy(alpha = .75f))
                    Spacer(Modifier.height(20.dp))
                    Text(page.body, color = ink, fontSize = 16.sp, lineHeight = 27.sp, textAlign = TextAlign.Justify, fontFamily = FontFamily.Serif)
                }
                Spacer(Modifier.weight(1f))
                Text((pageNumber + 1).toString() + " · " + pageCount, color = ink.copy(alpha = .55f), fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onPrevious) { Text("‹", color = Paper, fontSize = 24.sp) }
            TextButton(onClick = onIndex) { Text("Índice", color = Paper) }
            TextButton(onClick = onNext) { Text("›", color = Paper, fontSize = 24.sp) }
        }
        Text("Deslizá la hoja para pasar de página", color = Paper.copy(alpha = .65f), fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
    }
}

@Composable
private fun IndexScreen(
    chapters: List<ChapterEntry>,
    query: String,
    onQuery: (String) -> Unit,
    bookmarksOnly: Boolean,
    onToggleBookmarksOnly: () -> Unit,
    bookmarks: Set<Int>,
    ambientEnabled: Boolean,
    onAmbientEnabled: (Boolean) -> Unit,
    ambientVolume: Float,
    onAmbientVolume: (Float) -> Unit,
    onSelect: (Int) -> Unit,
    onBackToCover: () -> Unit,
    onFrontMatter: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(10.dp)) {
        Box(
            Modifier.weight(1f).fillMaxWidth()
                .background(Paper, RoundedCornerShape(7.dp))
                .border(1.dp, GoldBook.copy(alpha = .7f), RoundedCornerShape(7.dp))
                .padding(15.dp)
        ) {
            Column(Modifier.fillMaxSize()) {
                Text("ÍNDICE GENERAL", color = Sepia, fontSize = 20.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = onQuery,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Buscar capítulo, versículo o palabra") }
                )
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    TextButton(onClick = onToggleBookmarksOnly) {
                        Text(if (bookmarksOnly) "Mostrar todos" else "Solo marcados", color = Sepia)
                    }
                    Spacer(Modifier.weight(1f))
                    Text(bookmarks.size.toString() + " marcadores", color = Sepia.copy(alpha = .65f), fontSize = 11.sp)
                }
                HorizontalDivider(color = GoldBook.copy(alpha = .65f))
                LazyColumn(
                    Modifier.weight(1f),
                    contentPadding = PaddingValues(vertical = 5.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    if (chapters.isEmpty()) {
                        item {
                            Text("No hay coincidencias para esta búsqueda.", color = Sepia, modifier = Modifier.padding(12.dp))
                        }
                    }
                    items(chapters, key = { it.number }) { chapter ->
                        Row(
                            Modifier.fillMaxWidth()
                                .clickable { onSelect(chapter.number) }
                                .padding(vertical = 8.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(chapter.number.toString().padStart(3, '0'), color = Wine, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(chapter.title, color = Sepia, fontWeight = FontWeight.SemiBold)
                                Text(chapter.status, color = Sepia.copy(alpha = .62f), fontSize = 10.sp, maxLines = 2)
                            }
                            Text(if (chapter.number in bookmarks) "★" else "›", color = GoldBook, fontSize = 22.sp)
                        }
                        HorizontalDivider(color = GoldBook.copy(alpha = .25f))
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Ambiente celestial", color = Sepia, fontSize = 12.sp)
                    Spacer(Modifier.weight(1f))
                    Switch(checked = ambientEnabled, onCheckedChange = onAmbientEnabled)
                }
                if (ambientEnabled) {
                    Slider(value = ambientVolume, onValueChange = onAmbientVolume, valueRange = 0f..0.35f)
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(onClick = onBackToCover) { Text("Portada", color = Paper) }
            TextButton(onClick = onFrontMatter) { Text("Prólogo", color = Paper) }
        }
    }
}

@Composable
private fun ReadingScreen(
    chapter: ChapterEntry?,
    chapterNo: Int,
    pageNo: Int,
    fontScale: Float,
    night: Boolean,
    bookmarked: Boolean,
    onPageChange: (Int) -> Unit,
    onChapterChange: (Int) -> Unit,
    onFontDown: () -> Unit,
    onFontUp: () -> Unit,
    onToggleNight: () -> Unit,
    onToggleBookmark: () -> Unit,
    onIndex: () -> Unit,
    onSwipeBackToCover: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }
    var isTurning by remember { mutableStateOf(false) }
    var pendingPage by remember { mutableIntStateOf(0) }
    var direction by remember { mutableIntStateOf(1) }
    val paper = if (night) NightPaper else Paper

    BoxWithConstraints(Modifier.fillMaxSize()) {
        val maxChars = (
            ((maxWidth.value - 60f) / (8.4f * fontScale)) *
                ((maxHeight.value - 220f) / (25f * fontScale)) * .58f
            ).toInt().coerceIn(320, 820)
        val pages = remember(chapterNo, chapter, maxChars) {
            paginateVerses(chapter?.verses.orEmpty(), maxChars)
        }
        LaunchedEffect(chapterNo, pages.size) {
            if (pageNo !in pages.indices) onPageChange(pages.lastIndex.coerceAtLeast(0))
        }
        val safePage = pageNo.coerceIn(0, pages.lastIndex.coerceAtLeast(0))

        fun turnPage(step: Int) {
            if (isTurning) return
            val target = safePage + step
            if (target in pages.indices) {
                pendingPage = target
                direction = step
                isTurning = true
                scope.launch {
                    rotation.snapTo(0f)
                    rotation.animateTo(
                        if (step > 0) -180f else 180f,
                        animationSpec = tween(520, easing = FastOutSlowInEasing)
                    )
                    onPageChange(target)
                    rotation.snapTo(0f)
                    isTurning = false
                }
            } else if (step > 0 && chapterNo < 108) {
                onChapterChange(chapterNo + 1)
                onPageChange(0)
            } else if (step < 0 && chapterNo > 1) {
                onChapterChange(chapterNo - 1)
                onPageChange(Int.MAX_VALUE)
            } else if (step < 0) {
                onSwipeBackToCover()
            }
        }

        Column(Modifier.fillMaxSize().padding(horizontal = 8.dp, vertical = 8.dp)) {
            Box(
                Modifier.weight(1f).fillMaxWidth()
                    .background(Color(0xFF2B1B14), RoundedCornerShape(8.dp))
                    .padding(6.dp)
                    .pointerInput(chapterNo, safePage, isTurning) {
                        var drag = 0f
                        detectHorizontalDragGestures(
                            onDragStart = { drag = 0f },
                            onDragEnd = {
                                if (drag < -55f) turnPage(1)
                                else if (drag > 55f) turnPage(-1)
                                drag = 0f
                            },
                            onDragCancel = { drag = 0f },
                            onHorizontalDrag = { _, amount -> drag += amount }
                        )
                    }
            ) {
                val underlayPage = if (isTurning) pendingPage else safePage
                BookPage(
                    chapter = chapter,
                    chapterNo = chapterNo,
                    verses = pages.getOrElse(underlayPage) { emptyList() },
                    pageNumber = underlayPage,
                    pageCount = pages.size,
                    fontScale = fontScale,
                    night = night,
                    showIllustration = underlayPage == 0
                )
                if (isTurning) {
                    Box(
                        Modifier.fillMaxSize().graphicsLayer {
                            rotationY = rotation.value
                            transformOrigin = if (direction > 0) TransformOrigin(0f, .5f) else TransformOrigin(1f, .5f)
                            cameraDistance = 28f * density
                            shadowElevation = 18f * density
                            clip = true
                        }
                    ) {
                        if (abs(rotation.value) < 90f) {
                            BookPage(
                                chapter = chapter,
                                chapterNo = chapterNo,
                                verses = pages.getOrElse(safePage) { emptyList() },
                                pageNumber = safePage,
                                pageCount = pages.size,
                                fontScale = fontScale,
                                night = night,
                                showIllustration = safePage == 0
                            )
                        } else {
                            Box(
                                Modifier.fillMaxSize()
                                    .graphicsLayer { rotationY = 180f }
                                    .background(paper, RoundedCornerShape(4.dp))
                                    .border(1.dp, GoldBook.copy(alpha = .7f), RoundedCornerShape(4.dp))
                            )
                        }
                    }
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = { turnPage(-1) }) { Text("‹", color = if (night) NightInk else Paper, fontSize = 23.sp) }
                TextButton(onClick = onIndex) { Text("Índice", color = if (night) NightInk else Paper) }
                TextButton(onClick = onFontDown) { Text("A−", color = if (night) NightInk else Paper) }
                TextButton(onClick = onFontUp) { Text("A+", color = if (night) NightInk else Paper) }
                TextButton(onClick = onToggleNight) { Text(if (night) "☀" else "☾", color = if (night) NightInk else Paper) }
                TextButton(onClick = onToggleBookmark) { Text(if (bookmarked) "★" else "☆", color = GoldBook, fontSize = 18.sp) }
                TextButton(onClick = { turnPage(1) }) { Text("›", color = if (night) NightInk else Paper, fontSize = 23.sp) }
            }
        }
    }
}

@Composable
private fun BookPage(
    chapter: ChapterEntry?,
    chapterNo: Int,
    verses: List<VerseEntry>,
    pageNumber: Int,
    pageCount: Int,
    fontScale: Float,
    night: Boolean,
    showIllustration: Boolean
) {
    val paper = if (night) NightPaper else Paper
    val ink = if (night) NightInk else Sepia
    val accent = if (night) GoldBook else Wine
    Column(
        Modifier.fillMaxSize()
            .shadow(9.dp, RoundedCornerShape(4.dp))
            .clip(RoundedCornerShape(4.dp))
            .background(paper)
            .border(1.dp, GoldBook.copy(alpha = .7f), RoundedCornerShape(4.dp))
            .padding(horizontal = 23.dp, vertical = 22.dp)
    ) {
        Text("CAPÍTULO " + chapterNo, color = accent.copy(alpha = .78f), fontSize = 10.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        if (pageNumber == 0) {
            Text(chapter?.title ?: "El Libro de Enoc", color = ink, fontSize = 21.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif, lineHeight = 26.sp)
            Spacer(Modifier.height(10.dp))
            HorizontalDivider(color = GoldBook.copy(alpha = .7f))
            Spacer(Modifier.height(10.dp))
            if (showIllustration && chapterNo in 66..108) {
                ChapterIllustration(chapterArtPath(chapterNo))
                Spacer(Modifier.height(8.dp))
            }
        } else {
            HorizontalDivider(color = GoldBook.copy(alpha = .55f))
            Spacer(Modifier.height(12.dp))
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (verses.isEmpty()) {
                Text("Contenido en preparación editorial.", color = ink, fontSize = 15.sp)
            } else {
                verses.forEach { verse ->
                    Column {
                        Text(verse.reference, color = accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(2.dp))
                        Text(
                            verse.text,
                            color = ink,
                            fontSize = (15.5f * fontScale).sp,
                            lineHeight = (23.5f * fontScale).sp,
                            textAlign = TextAlign.Justify,
                            fontFamily = FontFamily.Serif
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            (pageNumber + 1).toString() + " · " + pageCount,
            color = ink.copy(alpha = .55f),
            fontSize = 10.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun ChapterIllustration(fileName: String) {
    val url = "file:///android_asset/illustrations/" + fileName
    AndroidView(
        modifier = Modifier.fillMaxWidth().height(104.dp),
        factory = { viewContext ->
            WebView(viewContext).apply {
                settings.javaScriptEnabled = false
                settings.allowFileAccess = true
                settings.allowContentAccess = false
                isVerticalScrollBarEnabled = false
                isHorizontalScrollBarEnabled = false
                setBackgroundColor(android.graphics.Color.TRANSPARENT)
                webViewClient = WebViewClient()
                tag = url
                loadUrl(url)
            }
        },
        update = { view ->
            if (view.tag != url) {
                view.tag = url
                view.loadUrl(url)
            }
        }
    )
}

private fun chapterArtPath(number: Int): String = when (number) {
    92, 97, 106, 107 -> "chapter_" + number + "_generated.svg"
    else -> "chapter_" + number + ".svg"
}

private fun paginateVerses(verses: List<VerseEntry>, maxChars: Int): List<List<VerseEntry>> {
    if (verses.isEmpty()) return listOf(emptyList())
    val pages = mutableListOf<List<VerseEntry>>()
    var current = mutableListOf<VerseEntry>()
    var used = 0

    fun flush() {
        if (current.isNotEmpty()) {
            pages.add(current.toList())
            current = mutableListOf()
            used = 0
        }
    }

    verses.forEach { verse ->
        val cost = verse.reference.length + verse.text.length + 32
        if (cost <= maxChars) {
            if (current.isNotEmpty() && used + cost > maxChars) flush()
            current.add(verse)
            used += cost
        } else {
            val wordLimit = (maxChars - verse.reference.length - 38).coerceAtLeast(120)
            var chunk = StringBuilder()
            var part = 0
            verse.text.split(Regex("\\s+")).forEach { word ->
                if (chunk.isNotEmpty() && chunk.length + word.length + 1 > wordLimit) {
                    flush()
                    pages.add(listOf(VerseEntry(if (part == 0) verse.reference else verse.reference + " (cont.)", chunk.toString())))
                    chunk = StringBuilder()
                    part++
                }
                if (chunk.isNotEmpty()) chunk.append(' ')
                chunk.append(word)
            }
            if (chunk.isNotEmpty()) {
                if (current.isNotEmpty() && used + chunk.length > maxChars) flush()
                current.add(VerseEntry(if (part == 0) verse.reference else verse.reference + " (cont.)", chunk.toString()))
                used += chunk.length
            }
        }
    }
    flush()
    return pages.ifEmpty { listOf(emptyList()) }
}
