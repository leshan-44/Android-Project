import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.temboshawnproject.R

class AdminAddDoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin_add_doctor)

        val btnAdd = findViewById<Button>(R.id.btnAddDoctor)

        btnAdd.setOnClickListener {
            postDoctor()
        }
    }

    private fun postDoctor() {
        val url = "https://leshan.alwaysdata.net/api/add_product" // Your endpoint
        val queue = Volley.newRequestQueue(this)

        // Gather data from EditTexts
        val name = findViewById<EditText>(R.id.edtAdminDocName).text.toString()
        val desc = findViewById<EditText>(R.id.edtAdminDocDesc).text.toString()
        val loc = findViewById<EditText>(R.id.edtAdminDocLocation).text.toString()
        val cost = findViewById<EditText>(R.id.edtAdminDocCost).text.toString()

        val request = object : StringRequest(
            Method.POST, url,
            { response ->
                Toast.makeText(this, "Doctor added successfully!", Toast.LENGTH_SHORT).show()
                finish() // Go back after success
            },
            { error ->
                Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["doctor_name"] = name
                params["doctor_description"] = desc
                params["doctor_location"] = loc
                params["appointment_cost"] = cost
                return params
            }
        }
        queue.add(request)
    }
}

