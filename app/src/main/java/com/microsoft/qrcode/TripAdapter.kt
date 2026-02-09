package com.microsoft.qrcode

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TripAdapter(private val trips: List<Trip>) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    class TripViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val fromTo: TextView = view.findViewById(R.id.trip_from_to)
        val duration: TextView = view.findViewById(R.id.trip_duration)
        val dateTime: TextView = view.findViewById(R.id.trip_date_time)
        val amount: TextView = view.findViewById(R.id.trip_amount)
        val status: TextView = view.findViewById(R.id.trip_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = trips[position]
        holder.fromTo.text = "${trip.from} → ${trip.to}"
        holder.duration.text = "${trip.duration} mins"
        holder.dateTime.text = trip.dateTime
        holder.amount.text = trip.amount
        holder.status.text = trip.status.name
    }

    override fun getItemCount() = trips.size
}
