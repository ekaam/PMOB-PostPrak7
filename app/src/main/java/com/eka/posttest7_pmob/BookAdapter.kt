package com.eka.posttest7_pmob

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.eka.posttest7_pmob.Book
import com.eka.posttest7_pmob.R

class BookAdapter(private val list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgBook: ImageView = view.findViewById(R.id.imgBook)
        val txtTitle: TextView = view.findViewById(R.id.txtTitle)
        val txtDate: TextView = view.findViewById(R.id.txtDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = list[position]

        holder.imgBook.setImageResource(book.imageResId)
        holder.txtTitle.text = book.title
        holder.txtDate.text = book.releaseDate

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("title", book.title)
            intent.putExtra("date", book.releaseDate)
            intent.putExtra("desc", book.description)
            intent.putExtra("image", book.imageResId)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
