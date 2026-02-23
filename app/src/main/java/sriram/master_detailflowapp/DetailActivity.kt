package sriram.master_detailflowapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val product = intent.getParcelableExtra<Product>("product")

        findViewById<TextView>(R.id.tvDetailName).text = product?.name
        findViewById<TextView>(R.id.tvDetailDescription).text = product?.description
        findViewById<TextView>(R.id.tvDetailPrice).text = product?.price
    }
}