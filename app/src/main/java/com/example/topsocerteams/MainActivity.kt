package com.example.topsocerteams

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

fun sliceArray(values: Array<String>, fromIndex: Int, limit: Int = 0): Array<String> {
    val safeFrom = fromIndex.coerceAtLeast(0)
    if (safeFrom >= values.size) return emptyArray()

    val toExclusive = if (limit <= 0) {
        values.size
    } else {
        (safeFrom + limit).coerceAtMost(values.size)
    }

    return values.copyOfRange(safeFrom, toExclusive)
}

fun getLongestString(values: Array<String>): String {
    if (values.isEmpty()) return ""

    var longest = values[0]
    for (value in values) {
        if (value.length > longest.length) {
            longest = value
        }
    }
    return longest
}

fun getShortestString(values: Array<String>): String {
    if (values.isEmpty()) return ""

    var shortest = values[0]
    for (value in values) {
        if (value.length < shortest.length) {
            shortest = value
        }
    }
    return shortest
}

class MainActivity : AppCompatActivity() {

    private val topSoccerTeams = arrayOf(
        "Mamelodi Sundowns",
        "Orlando Pirates",
        "Stellenbosch FC",
        "Sekhukhune United",
        "TS Galaxy"
    )

    private lateinit var txtOutput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtOutput = findViewById(R.id.txtOutput)
        val btnManualDisplay: Button = findViewById(R.id.btnManualDisplay)
        val btnLoopDisplay: Button = findViewById(R.id.btnLoopDisplay)
        val btnShowFunctions: Button = findViewById(R.id.btnShowFunctions)

        btnManualDisplay.setOnClickListener { displayManually() }
        btnLoopDisplay.setOnClickListener { displayWithForLoop() }
        btnShowFunctions.setOnClickListener { runFunctionExamples() }
    }

    private fun displayManually() {
        val message = """
            Manually accessed array elements:
            1. ${topSoccerTeams[0]}
            2. ${topSoccerTeams[1]}
            3. ${topSoccerTeams[2]}
            4. ${topSoccerTeams[3]}
            5. ${topSoccerTeams[4]}
        """.trimIndent()

        txtOutput.text = message
    }

    private fun displayWithForLoop() {
        val builder = StringBuilder()
        builder.append("Displayed using a for loop:\n")

        for (index in topSoccerTeams.indices) {
            builder.append("${index + 1}. ${topSoccerTeams[index]}\n")
        }

        txtOutput.text = builder.toString().trimEnd()
    }

    private fun runFunctionExamples() {
        val topThree = sliceArray(topSoccerTeams, 0, 3)
        val noLimitFromSecond = sliceArray(topSoccerTeams, 1)
        val longest = getLongestString(topSoccerTeams)
        val shortest = getShortestString(topSoccerTeams)

        val message = """
            Function output:
            sliceArray(topSoccerTeams, 0, 3) -> ${topThree.joinToString()}
            sliceArray(topSoccerTeams, 1) -> ${noLimitFromSecond.joinToString()}
            
            Longest team name: $longest
            Shortest team name: $shortest
        """.trimIndent()

        txtOutput.text = message
    }
}