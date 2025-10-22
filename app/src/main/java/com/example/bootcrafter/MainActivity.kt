package com.example.bootcrafter

// Created by Stephen Harr on October 14, 2025
/* Kotlin application that displays an image of a boot shape,
   which applies colors within each section. Selectable leather types will give values and
   a random generator will establish a quality value and color code to apply towards the end results.
 */
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.bootcrafter.ui.theme.BootCrafterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BootCrafterScreen()
        }
    }
}

@Composable
fun BootImage(
    liner_1_quality: String = "None",
    upper_1_quality: String = "None",
    lower_1_quality: String= "None",
    sole_1_quality: String= "None",
    liner_1_image: Painter? = null,
    upper_1_image: Painter? = painterResource(id = R.drawable.black_paisley),
    lower_1_image: Painter? = null,
    sole_1_image: Painter? = null
) {
    Column(modifier = Modifier.padding(start = 8.dp)) {

        // liner_1
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(15.dp)
                .border(1.dp, Color.Black)
                .background(qualityToColor(liner_1_quality)),
            contentAlignment = Alignment.Center
        ) {
            liner_1_image?.let {
                Image(painter = it, contentDescription = "liner_1 image", modifier = Modifier.fillMaxSize())
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // upper_1
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(110.dp)
                .border(1.dp, Color.Black)
                .background(qualityToColor(upper_1_quality)),
            contentAlignment = Alignment.Center
        ) {
            upper_1_image?.let {
                Image(painter = it, contentDescription = "upper_1 image", modifier = Modifier.fillMaxSize())
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // lower_1
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
                .border(1.dp, Color.Black)
                .background(qualityToColor(lower_1_quality)),
            contentAlignment = Alignment.Center
        ) {
            lower_1_image?.let {
                Image(painter = it, contentDescription = "lower_1 image", modifier = Modifier.fillMaxSize())
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // sole_1
        Box(
            modifier = Modifier
                .width(200.dp)
                .height(10.dp)
                .border(1.dp, Color.Black)
                .background(qualityToColor(sole_1_quality)),
            contentAlignment = Alignment.Center
        ) {
            sole_1_image?.let {
                Image(painter = it, contentDescription = "sole_1 image", modifier = Modifier.fillMaxSize())
            }
        }

    } // End of main Column
} // End of function BootImage

fun qualityToColor(quality: String): Color {
    return when (quality) {
        "Green" -> Color(0xFF4CAF50)
        "Blue" -> Color(0xFF2196F3)
        "Purple" -> Color(0xFF9C27B0)
        "None", "Empty" -> Color.LightGray
        else -> Color.Gray
    }
}


open class Leather(
    var agility: Int,
    var strength: Int,
    var intelligence: Int,
    var leatherCount: Int = 0
) {
    fun decreaseLeather() {
        leatherCount -= 2
    }

    fun increaseAttribute(value: Int) {
        agility += value
        strength += value
        intelligence += value
    }

    override fun toString(): String {
        return "Agility: $agility, Strength: $strength, Intelligence: $intelligence"
    }
}

class RabbitLeather : Leather(8, 1, 12)
class FoxLeather : Leather(12, 2, 8)
class WolfLeather : Leather(8, 8, 4)
class BearLeather : Leather(4, 16, 3)


class Boot(
    var lining: Leather,
    var upper: Leather,
    var lower: Leather,
    var sole: Leather
) {
    val sectionQualities = mutableMapOf<String, String>()

    fun rollQualityPerSection() {
        sectionQualities["Lining"] = rollQuality(lining)
        sectionQualities["Upper"] = rollQuality(upper)
        sectionQualities["Lower"] = rollQuality(lower)
        sectionQualities["Sole"] = rollQuality(sole)
    }

    private fun rollQuality(leather: Leather): String {
        val chance = (1..100).random()
        return when {
            chance <= 78 -> "Green"
            chance <= 96 -> {
                leather.increaseAttribute(2)
                "Blue"
            }
            else -> {
                leather.increaseAttribute(4)
                "Purple"
            }
        }
    } // End of function rollQuality

    fun applyQualityEffects() {
        sectionQualities["Lining"] = applyQualityToSection(lining)
        sectionQualities["Upper"] = applyQualityToSection(upper)
        sectionQualities["Lower"] = applyQualityToSection(lower)
        sectionQualities["Sole"] = applyQualityToSection(sole)
    }

    private fun applyQualityToSection(leather: Leather): String {
        val chance = (1..100).random()
        return when {
            chance <= 78 -> "Green"
            chance <= 96 -> {
                leather.increaseAttribute(2)
                "Blue"
            }
            else -> {
                leather.increaseAttribute(4)
                "Purple"
            }
        }
    }


    fun decreaseLeather() {
        listOf(lining, upper, lower, sole).forEach { it.decreaseLeather() }
    }

    override fun toString(): String {
        return "Lining: $lining\nUpper: $upper\nLower: $lower\nSole: $sole"
    }
}

@Composable
fun BootCrafterScreen() {
    var selectedLining by remember { mutableStateOf("Rabbit") }
    var selectedUpper by remember { mutableStateOf("Fox") }
    var selectedLower by remember { mutableStateOf("Wolf") }
    var selectedSole by remember { mutableStateOf("Bear") }

    var rabbitCount by remember { mutableStateOf(160) }
    var foxCount by remember { mutableStateOf(110) }
    var wolfCount by remember { mutableStateOf(100) }
    var bearCount by remember { mutableStateOf(75) }

    val rabbitLeather = RabbitLeather()
    val foxLeather = FoxLeather()
    val wolfLeather = WolfLeather()
    val bearLeather = BearLeather()
    // use the above values within the leather classes to display the base values in the Text Column below
    // A very pale, soothing blue
    val PaleBlue = Color(0xFFE3F2FD) // Corresponds to Material light blue 50


    var craftedBoot by remember { mutableStateOf<Boot?>(null) }

    // Use scrollable layout to prevent overflow
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Boot image always shown at top
        Text("BOOT CRAFTING PANEL", style = MaterialTheme.typography.headlineLarge)
        Text("Boot Preview:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        BootImage(
            liner_1_quality = craftedBoot?.sectionQualities?.get("Lining") ?: "None",
            upper_1_quality = craftedBoot?.sectionQualities?.get("Upper") ?: "None",
            lower_1_quality = craftedBoot?.sectionQualities?.get("Lower") ?: "None",
            sole_1_quality = craftedBoot?.sectionQualities?.get("Sole") ?: "None"
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Select Leather Types:", style = MaterialTheme.typography.titleMedium)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column (
                modifier = Modifier
                    // 1. Add background color (e.g., a light gray, or Theme.colorScheme.surfaceVariant)
                    .background(color = PaleBlue, shape = RoundedCornerShape(8.dp))
                    // 2. Add some internal padding so the content doesn't touch the edges of the background
                    .padding(16.dp)
            ){
                LeatherDropdown("Lining", selectedLining) { selectedLining = it }
                LeatherDropdown("Upper", selectedUpper) { selectedUpper = it }
                LeatherDropdown("Lower", selectedLower) { selectedLower = it }
                LeatherDropdown("Sole", selectedSole) { selectedSole = it }
            }

            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text("Leather Inventory:", style = MaterialTheme.typography.titleMedium)
                Text("Rabbit: $rabbitCount")
                Text("Fox: $foxCount")
                Text("Wolf: $wolfCount")
                Text("Bear: $bearCount")

                Column {
                    Text("Leather Attributes:", style = MaterialTheme.typography.titleMedium)
//                    Text("Rabbit → Agility: 8, Strength: 1, Intelligence: 12")
//                    Text("Fox → Agility: 12, Strength: 2, Intelligence: 8")
//                    Text("Wolf → Agility: 8, Strength: 8, Intelligence: 4")
//                    Text("Bear → Agility: 4, Strength: 16, Intelligence: 3")
                    Text("Rabbit → " + rabbitLeather.toString())
                    Text("Fox → " + foxLeather.toString())
                    Text("Wolf → " + wolfLeather.toString())
                    Text("Bear → " + bearLeather.toString())
                } // uses the class leathers to display the base values

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {

            // If all sections use Rabbit, they’ll share the same RabbitLeather instance, and attribute increases will accumulate correctly.
            fun createLeather(type: String): Leather {
                return when (type) {
                    "Rabbit" -> RabbitLeather()
                    "Fox" -> FoxLeather()
                    "Bear" -> BearLeather()
                    "Wolf" -> WolfLeather()
                    else -> throw IllegalArgumentException("Unknown leather type: $type")
                }
            }

            val boot = Boot(
                lining = createLeather(selectedLining),
                upper = createLeather(selectedUpper),
                lower = createLeather(selectedLower),
                sole = createLeather(selectedSole)
            )


            //boot.rollQualityPerSection()
            boot.applyQualityEffects()
            boot.decreaseLeather()

            listOf(selectedLining, selectedUpper, selectedLower, selectedSole).forEach {
                when (it) {
                    "Rabbit" -> rabbitCount -= 2
                    "Fox" -> foxCount -= 2
                    "Bear" -> bearCount -= 2
                    "Wolf" -> wolfCount -= 2
                }
            }

            craftedBoot = boot
        }) {
            Text("Craft the Boot")
        }

        Spacer(modifier = Modifier.height(16.dp))

        craftedBoot?.let { boot ->
            val totalAgility = boot.lining.agility + boot.upper.agility + boot.lower.agility + boot.sole.agility
            val totalStrength = boot.lining.strength + boot.upper.strength + boot.lower.strength + boot.sole.strength
            val totalIntelligence = boot.lining.intelligence + boot.upper.intelligence + boot.lower.intelligence + boot.sole.intelligence

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                // Left column: Boot Quality and Totals
                Column(modifier = Modifier.weight(1f)) {
                    Text("Boot Quality:", style = MaterialTheme.typography.titleMedium)
                    boot.sectionQualities.forEach { (section, quality) ->
                        Text("$section = $quality", style = MaterialTheme.typography.bodyMedium)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Total Attributes:", style = MaterialTheme.typography.titleMedium)
                    Text("Agility: $totalAgility")
                    Text("Strength: $totalStrength")
                    Text("Intelligence: $totalIntelligence")
                }

                // Right column: Section Breakdown
                Column(modifier = Modifier.weight(1f)) {
                    Text("Section Breakdown:", style = MaterialTheme.typography.titleMedium)
                    Text("Lining → A: ${boot.lining.agility}, S: ${boot.lining.strength}, I: ${boot.lining.intelligence}")
                    Text("Upper → A: ${boot.upper.agility}, S: ${boot.upper.strength}, I: ${boot.upper.intelligence}")
                    Text("Lower → A: ${boot.lower.agility}, S: ${boot.lower.strength}, I: ${boot.lower.intelligence}")
                    Text("Sole → A: ${boot.sole.agility}, S: ${boot.sole.strength}, I: ${boot.sole.intelligence}")
                } // End of Column
            } // End of last Row

        } // End craftedBoot
    } // End of main Column
} // End function BootCrafterScreen


@Composable
fun LeatherDropdown(label: String, selected: String, onSelected: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val options = listOf("Rabbit", "Fox", "Bear", "Wolf")

    Column {
        Text("$label Leather:", style = MaterialTheme.typography.bodyMedium)
        Box {
            TextButton(onClick = { expanded = true }) {
                Text(selected)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            onSelected(it)
                            expanded = false
                        }
                    )

                } // End forEach
            } // End DropdownMenu
        } // End Box
    } // End Column
} // End function LeatherDropdown

// TO DO:
/* - Make individual objects craftable and give an experience bar with xp value for each item crafted.
   - Make green items first and if blue item processes "procs" declare that a new recipe is learned.
   Then allow for this to be crafted, but uses 2x more leather to make, as an option. If a blue item is crafted,
   increase chance to make purple by 2%. If user continues to craft green, a purple item (recipe) is still possible to learn
   at the current proc rate.
   - Higher experience gives better chances on crafting quality and disassembly. Add bonus 1% per level.
   Each level will be doubled experience needed. Crafting green will be base, blue item doubled, etc.
   - Make an inventory scrollable list for every item crafted and call it Leather Shelf. Organize the shelf
   according to item types, with green items on top level, then blue, then purple.
   - Make a button to go to disassemble screen. Disassembly screen will have inventory of boots crafted (needs name) and
   will have inventory list of Leather Shelf. Upon disassembly of boot give chance of failure for each item being removed. Higher chance for green etc.
   Place disassembled parts back into Leather Shelf if successful (show items and make selectable and trashed?)
   Disassembly of Leather Shelf items will have chance of failure as well and will place leather type back into leather inv.
   - Make a button to go to Boot Craft screen. Boot craft screen will have inventory of Leather Shelf and
   options to assemble object quality types. After assembly show boot values and attributes.
   - Make a button to go to Boot Crafting Panel and Modify Boot Crafting Panel to assemble boot from available parts.
   The crafted boot will go into the Inventory of boots "Bag" (needs name). Display boot stats and have button to place into bag.
   This button will allow you to proceed with making another boot.
   - Add buttons within each screen to segue to other screens.
 */

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BootCrafterTheme {
        BootCrafterScreen()
    }
}