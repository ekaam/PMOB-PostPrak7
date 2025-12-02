package com.eka.posttest7_pmob

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import com.eka.posttest7_pmob.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val img = findViewById<ImageView>(R.id.detailImage)
        val title = findViewById<TextView>(R.id.detailTitle)
        val date = findViewById<TextView>(R.id.detailDate)
        val desc = findViewById<TextView>(R.id.detailDesc)

        img.setImageResource(intent.getIntExtra("image", 0))
        title.text = intent.getStringExtra("title")
        date.text = intent.getStringExtra("date")
        desc.text = intent.getStringExtra("desc")
    }
}
