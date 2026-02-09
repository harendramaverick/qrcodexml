package com.microsoft.qrcode

import android.content.Intent
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class BottomNavigationHandler(private val activity: AppCompatActivity, private val bottomNavigationView: BottomNavigationView) {

    fun setup() {
        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.home -> {
                    if (activity !is DashboardActivity) {
                        activity.startActivity(Intent(activity, DashboardActivity::class.java))
                        activity.finish()
                    }
                    true
                }
                R.id.tickets -> {
                    if (activity !is ActiveTicketActivity) {
                        activity.startActivity(Intent(activity, ActiveTicketActivity::class.java))
                        activity.finish()
                    }
                    true
                }
                R.id.history -> {
                    if (activity !is TripHistoryActivity) {
                        activity.startActivity(Intent(activity, TripHistoryActivity::class.java))
                        activity.finish()
                    }
                    true
                }
                R.id.profile -> {
                    if (activity !is ProfileActivity) {
                        activity.startActivity(Intent(activity, ProfileActivity::class.java))
                        activity.finish()
                    }
                    true
                }
                else -> false
            }
        }
    }
}
