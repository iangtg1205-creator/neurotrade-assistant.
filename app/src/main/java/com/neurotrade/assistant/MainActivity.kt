package com.neurotrade.assistant
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { App() } }
}
@Composable fun App() {
 var balance by remember { mutableStateOf("5000") }
 var riskPct by remember { mutableStateOf("0.5") }
 var stop by remember { mutableStateOf("5") }
 var value by remember { mutableStateOf("1") }
 var side by remember { mutableStateOf("WAIT") }
 var note by remember { mutableStateOf("") }
 var entries by remember { mutableStateOf(listOf<String>()) }
 val risk = (balance.toDoubleOrNull() ?: 0.0) * (riskPct.toDoubleOrNull() ?: 0.0) / 100
 val dist = stop.toDoubleOrNull() ?: 0.0
 val pointValue = value.toDoubleOrNull() ?: 0.0
 val lots = if (dist > 0 && pointValue > 0) risk / (dist * pointValue) else 0.0
 MaterialTheme {
  Scaffold { p -> Column(Modifier.padding(p).padding(16.dp).fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement=Arrangement.spacedBy(10.dp)) {
   Text("NEUROTRADE ASSISTANT", style=MaterialTheme.typography.headlineSmall)
   Text("Manual trading companion • XAUUSD")
   Card { Column(Modifier.padding(12.dp)) {
    Text("RISK CALCULATOR", style=MaterialTheme.typography.titleMedium)
    Input("Account balance (USD)",balance) { balance=it }
    Input("Risk (%)",riskPct) { riskPct=it }
    Input("Stop distance (broker points)",stop) { stop=it }
    Input("USD value per point per 1 lot",value) { value=it }
    Text("Risk amount: $"+String.format(Locale.US,"%.2f",risk))
    Text("Indicative size: "+String.format(Locale.US,"%.3f",lots)+" lots")
    Text("Only valid if point value matches your broker's XAUUSD contract specification.",style=MaterialTheme.typography.bodySmall)
   } }
   Card { Column(Modifier.padding(12.dp), verticalArrangement=Arrangement.spacedBy(8.dp)) {
    Text("SIGNAL CHECK",style=MaterialTheme.typography.titleMedium)
    Text("Live TradingView webhook is not connected in this prototype.")
    Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) { listOf("BUY","SELL","WAIT").forEach { v -> FilterChip(selected=side==v,onClick={side=v},label={Text(v)}) } }
    OutlinedTextField(note,{note=it},label={Text("Setup / reason")},modifier=Modifier.fillMaxWidth())
    Button(onClick={ entries=listOf(System.currentTimeMillis().toString()+" • "+side+" • "+note)+entries; note="" },modifier=Modifier.fillMaxWidth()) { Text("Save journal entry") }
   } }
   Card { Column(Modifier.padding(12.dp)) { Text("TRADE JOURNAL",style=MaterialTheme.typography.titleMedium); if(entries.isEmpty()) Text("No entries yet."); entries.forEach { Text(it,Modifier.padding(vertical=4.dp)) } } }
   Text("v0.1 • Manual execution only",style=MaterialTheme.typography.bodySmall)
  } }
 }
}
@Composable private fun Input(label:String,value:String,change:(String)->Unit) {
 OutlinedTextField(value,change,label={Text(label)},modifier=Modifier.fillMaxWidth(),singleLine=true)
}