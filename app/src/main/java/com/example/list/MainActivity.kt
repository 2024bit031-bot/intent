package com.example.list

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
val ListView: ListView = findViewById(R.id.listView)
val ListItem= arrayOf("Item1","Item2","Item3","Item4","Item5")
val listAdapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,ListItem)
ListView.adapter=listAdapter
        ListView.setOnItemClickListener { parent, _, position, _ ->
            val selectedItem = parent.getItemAtPosition(position) as String
            Toast.makeText(this, "You clicked on $selectedItem", Toast.LENGTH_SHORT).show()
        }

    }
}