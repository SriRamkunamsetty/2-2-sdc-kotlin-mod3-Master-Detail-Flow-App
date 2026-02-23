package sriram.master_detailflowapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val products = listOf(
            Product("Laptop", "High performance laptop", "₹75,000"),
            Product("Phone", "Latest Android smartphone", "₹30,000"),
            Product("Headphones", "Noise cancelling headphones", "₹5,000"),
            Product("Smart Watch", "Fitness tracking smartwatch", "₹10,000")
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ProductAdapter(products)
    }
}