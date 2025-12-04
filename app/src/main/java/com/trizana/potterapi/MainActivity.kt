package com.trizana.potterapi

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.trizana.potterapi.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvBooks.layoutManager = LinearLayoutManager(this)

        fetchBooks()
    }

    private fun fetchBooks() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://potterapi-fedeperin.vercel.app/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()


        val api = retrofit.create(ApiService::class.java)

        api.getBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(
                call: Call<List<Book>>,
                response: Response<List<Book>>
            ) {
                if (response.isSuccessful) {
                    val books = response.body() ?: emptyList()
                    Log.d("MainActivityCallEndPoint", response.body().toString())

                    adapter = BookAdapter(books) { book ->
                        val intent = Intent(this@MainActivity, DetailActivity::class.java).apply {
                            putExtra("TITLE", book.title)
                            putExtra("RELEASE", book.releaseDate)
                            putExtra("COVER", book.coverUrl)
                            putExtra("DESCRIPTION", book.description)
                            putExtra("PAGES", book.pages)
                        }
                        startActivity(intent)
                    }
                    binding.rvBooks.adapter = adapter
                } else {
                    adapter = BookAdapter(emptyList()){ }
                    binding.rvBooks.adapter = adapter
                    Toast.makeText(this@MainActivity, "Gagal memuat data: ${response.code()}",
                        Toast.LENGTH_SHORT).show()
                }


            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}