package com.example.temboshawnproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        fetch the data

        val doctorname=intent.getStringExtra("doctor_name")
        val doctordescription=intent.getStringExtra("doctor_description")
        val doctorlocation=intent.getStringExtra("doctor_location")
        val appointmentcost=intent.getIntExtra("appointment_cost",0)
        val doctorphoto=intent.getStringExtra("doctor_photo")

        val imageUrl="https://leshan.alwaysdata.net/static/images/${doctorphoto}"


//        fetch the views
        val name=findViewById<TextView>(R.id.doctor_name)
        val description=findViewById<TextView>(R.id.doctor_description)
        val location=findViewById<TextView>(R.id.doctor_location)
        val cost=findViewById<TextView>(R.id.appointment_cost)
        val phone=findViewById<EditText>(R.id.phone)
        val image=findViewById<ImageView>(R.id.doctor_photo)
        val purchasebutton=findViewById<Button>(R.id.purchase)

        name.text=doctorname
        description.text=doctordescription
        location.text=doctorlocation
        cost.text="ksh $appointmentcost"


        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .into(image)

        purchasebutton.setOnClickListener {
            val helper= ApiHelper(this)

            val api="https://leshan.alwaysdata.net/api/mpesa_payment"

            val data= RequestParams()
            data.put("phone",phone.text.toString())
            data.put("amount",appointmentcost)


            helper.post(api,data)
        }
    }
}