package com.example.temboshawnproject

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley

class AppointmentsActivity : AppCompatActivity() {

    lateinit var recyclerAppointments: RecyclerView
    lateinit var appointmentList: List<Appointment>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_appointments)

        // CONNECT RECYCLER VIEW
        recyclerAppointments = findViewById(R.id.recyclerAppointments)

        recyclerAppointments.layoutManager =
            LinearLayoutManager(this)

        // GET APPOINTMENTS
        getAppointments()
    }

    private fun getAppointments() {

        // CHANGE THIS TO LOGGED IN USER ID LATER
        val patientId = 1

        val url =
            "https://leshan.alwaysdata.net/api/get_appointments?patient_id=$patientId"

        // CREATE REQUEST QUEUE
        val queue = Volley.newRequestQueue(this)

        // JSON ARRAY REQUEST
        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,

            { response ->

                // CONVERT JSON TO LIST
                appointmentList =
                    AppointmentAdapter.fromJsonArray(response)

                // SET ADAPTER
                recyclerAppointments.adapter =
                    AppointmentAdapter(appointmentList)
            },

            { error ->

                Toast.makeText(
                    this,
                    "Error: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        // SEND REQUEST
        queue.add(request)
    }
}
