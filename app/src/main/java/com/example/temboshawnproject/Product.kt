package com.example.temboshawnproject
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import org.json.JSONArray
 
data class Product(
    val doctor_id: Int,
    val doctor_name: String,
    val doctor_description: String?,
    val doctor_location: String?,
    val appointment_cost: Int,
    val doctor_photo: String?
)
 
class ProductAdapter(private val productList: List<Product>) :
    RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {
 
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtName: TextView = itemView.findViewById(R.id.doctor_name)
        val txtDesc: TextView = itemView.findViewById(R.id.doctor_description)
        val txtLocation: TextView=itemView.findViewById(R.id.doctor_location)
        val txtPrice: TextView = itemView.findViewById(R.id.appointment_cost)
        val imgProduct: ImageView = itemView.findViewById(R.id.doctor_photo)
        val btnPurchase: Button = itemView.findViewById(R.id.purchase)
    }
    //Access the Layout - Single Item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.single_item, parent, false)
        return ProductViewHolder(view)
    }
 
    //Access Views in Single Item XML and Bind Data
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.txtName.text = product.doctor_name
        holder.txtDesc.text = product.doctor_description ?: "No description"
        holder.txtLocation.text=product.doctor_location
        holder.txtPrice.text = "Ksh ${product.appointment_cost}"
        //Change/Replace modcom2 below to your Python Anywhere username
        val imageUrl = "https://leshan.alwaysdata.net/static/images/${product.doctor_photo}"
 
        //Load image using Glide, Load Faster with Glide
        Glide.with(holder.itemView.context)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(holder.imgProduct)
 
                //Handle Purchase Button Listener
                holder.btnPurchase.setOnClickListener {
                    val context = holder.itemView.context
                    val intent = android.content.Intent(context, PaymentActivity::class.java).apply {
                        putExtra("doctor_id", product.doctor_id)
                        putExtra("doctor_name", product.doctor_name)
                        putExtra("doctor_description", product.doctor_description)
                        putExtra("doctor_location",product.doctor_location)
                        putExtra("doctor_cost", product.appointment_cost)
                        putExtra("doctor_photo", product.doctor_photo)
                    }
                    context.startActivity(intent)
                }
    }
 
    override fun getItemCount(): Int = productList.size
   //Return all products Details as a LIST
    companion object {
        fun fromJsonArray(jsonArray: JSONArray): List<Product> {
            val list = mutableListOf<Product>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    Product(
                        doctor_id = obj.getInt("doctor_id"),
                        doctor_name = obj.getString("doctor_name"),
                        doctor_description = obj.optString("doctor_description", ""),
                        appointment_cost = obj.getInt("doctor_cost"),
                        doctor_photo = obj.optString("doctor_photo", ""),
                        doctor_location=obj.getString("doctor_location")
                    )
                )
            }
            return list
        }
    }
}
