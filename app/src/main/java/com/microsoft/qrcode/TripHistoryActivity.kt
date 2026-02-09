package com.microsoft.qrcode

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class TripHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trip_history)

        val trips = listOf(
            Trip("Central Station", "North Park", 22, "Oct 24, 2023 · 08:30 AM", "${'$'}2.75", TripStatus.Completed),
            Trip("West End", "Downtown", 45, "Oct 23, 2023 · 05:15 PM", "${'$'}3.50", TripStatus.Completed),
            Trip("Airport", "Central Station", 30, "Oct 23, 2023 · 09:10 AM", "${'$'}5.00", TripStatus.Completed),
            Trip("University", "Library Plaza", 12, "Oct 22, 2023 · 11:45 AM", "${'$'}1.50", TripStatus.Completed),
            Trip("East Harbor", "North Park", 18, "Oct 22, 2023 · 08:15 AM", "${'$'}2.25", TripStatus.Completed),
            Trip("Downtown", "West End", 42, "Oct 21, 2023 · 06:40 PM", "${'$'}3.50", TripStatus.Adjusted),
            Trip("Central Station", "Airport", 32, "Oct 21, 2023 · 01:20 PM", "${'$'}5.00", TripStatus.Completed),
            Trip("North Park", "East Harbor", 15, "Oct 21, 2023 · 09:00 AM", "${'$'}2.25", TripStatus.Completed),
            Trip("Library Plaza", "University", 14, "Oct 20, 2023 · 04:30 PM", "${'$'}1.50", TripStatus.Completed),
            Trip("Stadium", "Central Station", 10, "Oct 20, 2023 · 07:45 PM", "${'$'}1.75", TripStatus.Completed)
        )

        val recyclerView = findViewById<RecyclerView>(R.id.tripsRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = TripAdapter(trips)

        val topAppBar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.topAppBar)
        topAppBar.setNavigationOnClickListener {
            finish()
        }

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNavigationView.selectedItemId = R.id.history
        val bottomNavigationHandler = BottomNavigationHandler(this, bottomNavigationView)
        bottomNavigationHandler.setup()
    }
}

data class Trip(
    val from: String,
    val to: String,
    val duration: Int,
    val dateTime: String,
    val amount: String,
    val status: TripStatus
)

enum class TripStatus {
    Completed, Adjusted
}
