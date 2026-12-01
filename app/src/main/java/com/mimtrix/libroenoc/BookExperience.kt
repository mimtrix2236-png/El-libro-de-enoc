package com.mimtrix.libroenoc
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
private val Leather=Color(0xFF38251B)
private val Paper=Color(0xFFF3E6C9)
private val Sepia=Color(0xFF49301F)
private val GoldBook=Color(0xFFC49A58)
@Composable fun BookExperience(celestialPlayer:CelestialAudioPlayer) {
 val context=androidx.compose.ui.platform.LocalContext.current
 val prefs=remember{context.getSharedPreferences("enoc_reader",android.content.Context.MODE_PRIVATE)}
 val chapters=remember{(EnocContent.chapters+LaterEnocContent66_80.chapters+LaterEnocContent81_95.chapters+LaterEnocContent96_108.chapters).distinctBy{it.number}.sortedBy{it.number}}
 var chapterNo by remember{mutableIntStateOf(prefs.getInt("last_chapter",1).coerceIn(1,108))}
 var pageNo by remember{mutableIntStateOf(0)}
 var opened by remember{mutableStateOf(false)}
 var fontScale by remember{mutableFloatStateOf(prefs.getFloat("font_scale",1f))}
 val chapter=chapters.firstOrNull{it.number==chapterNo}
 val pages=remember(chapterNo,chapter){val lines=chapter?.verses.orEmpty().flatMap{listOf(it.reference,it.text)};if(lines.isEmpty()) listOf("Contenido en preparación editorial.") else lines.chunked(4).map{it.joinToString("\n\n")}}
 fun nextPage(){if(pageNo<pages.lastIndex)pageNo++ else if(chapterNo<108){chapterNo++;pageNo=0}}
 fun previousPage(){if(pageNo>0)pageNo-- else if(chapterNo>1){chapterNo--;pageNo=0}}
 LaunchedEffect(chapterNo){prefs.edit().putInt("last_chapter",chapterNo).apply()}
 Surface(Modifier.fillMaxSize(),color=Leather){
  if(!opened) Column(Modifier.fillMaxSize().padding(24.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
   Text("MAURO IVÁN MAIDANA",color=GoldBook,fontSize=12.sp,letterSpacing=2.sp);Spacer(Modifier.height(24.dp))
   Box(Modifier.fillMaxWidth(.84f).weight(1f).background(Color(0xFF4A2D1D),RoundedCornerShape(9.dp)).padding(12.dp),contentAlignment=Alignment.Center){
    Column(Modifier.fillMaxSize().background(Paper,RoundedCornerShape(5.dp)).padding(18.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
     Text("✦",color=GoldBook,fontSize=30.sp);Spacer(Modifier.height(22.dp));Text("EL LIBRO",color=Sepia,fontSize=18.sp,letterSpacing=3.sp,fontFamily=FontFamily.Serif);Text("DE ENOC",color=Sepia,fontSize=31.sp,fontWeight=FontWeight.Bold,fontFamily=FontFamily.Serif);Spacer(Modifier.height(16.dp));HorizontalDivider(color=GoldBook);Spacer(Modifier.height(14.dp));Text("EDICIÓN ILUSTRADA",color=Sepia,fontSize=11.sp,letterSpacing=2.sp);Spacer(Modifier.height(26.dp));Text("ABRIR EL LIBRO",color=Sepia,fontWeight=FontWeight.Bold)
    }
   };Spacer(Modifier.height(22.dp));Button(onClick={opened=true;pageNo=0},colors=ButtonDefaults.buttonColors(containerColor=GoldBook)){Text("Abrir",color=Leather)}
  } else Column(Modifier.fillMaxSize().padding(horizontal=10.dp,vertical=12.dp)){
   Box(Modifier.weight(1f).fillMaxWidth().background(Color(0xFF2B1B14),RoundedCornerShape(8.dp)).padding(5.dp)){
    Column(Modifier.fillMaxSize().graphicsLayer{cameraDistance=18f*density}.background(Paper,RoundedCornerShape(4.dp)).pointerInput(chapterNo,pageNo){
     var drag=0f
     detectHorizontalDragGestures(onDragStart={drag=0f},onDragEnd={if(drag < -55f)nextPage() else if(drag>55f)previousPage();drag=0f},onHorizontalDrag={_,d->drag+=d})
    }.padding(start=25.dp,end=23.dp,top=25.dp,bottom=22.dp)){
     Text("CAPÍTULO $chapterNo",color=Sepia.copy(alpha=.72f),fontSize=10.sp,letterSpacing=2.sp);Spacer(Modifier.height(13.dp));Text(chapter?.title?:"El Libro de Enoc",color=Sepia,fontSize=22.sp,fontWeight=FontWeight.Bold,fontFamily=FontFamily.Serif,lineHeight=28.sp);Spacer(Modifier.height(15.dp));HorizontalDivider(color=GoldBook.copy(alpha=.7f));Spacer(Modifier.height(16.dp));Text(pages.getOrElse(pageNo){""},color=Sepia,fontSize=(16f*fontScale).sp,lineHeight=(26f*fontScale).sp,fontFamily=FontFamily.Serif);Spacer(Modifier.weight(1f));Text("${pageNo+1} · ${pages.size}",Modifier.align(Alignment.CenterHorizontally),color=Sepia.copy(alpha=.55f),fontSize=10.sp)
    }
   };Spacer(Modifier.height(8.dp));Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
    TextButton(onClick={if(chapterNo==1&&pageNo==0)opened=false else previousPage()}){Text("‹",color=Paper,fontSize=25.sp)}
    Text("$chapterNo / 108",color=Paper,fontSize=12.sp)
    Row{TextButton(onClick={fontScale=(fontScale-.1f).coerceAtLeast(.8f)}){Text("A−",color=Paper)};TextButton(onClick={fontScale=(fontScale+.1f).coerceAtMost(1.5f)}){Text("A+",color=Paper)}}
    TextButton(onClick={nextPage}){Text("›",color=Paper,fontSize=25.sp)}
   };Text("Deslizá la página hacia la izquierda para avanzar; hacia la derecha para volver.",color=Paper.copy(alpha=.68f),fontSize=10.sp,modifier=Modifier.align(Alignment.CenterHorizontally))
  }
 }
}