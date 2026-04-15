package com.example.mahirapplabtask5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    lateinit var listView: ListView
    lateinit var btnAdd: Button
    lateinit var searchView: SearchView

    lateinit var adapter: ContactAdapter

    val contactList = mutableListOf<Contact>()
    val filteredList = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView)
        btnAdd = findViewById(R.id.btnAdd)
        searchView = findViewById(R.id.searchView)

        adapter = ContactAdapter(this, filteredList)

        listView.adapter = adapter

        btnAdd.setOnClickListener {


            val etName = EditText(this)
            val etPhone = EditText(this)
            val etEmail = EditText(this)

            etName.hint="Name"
            etPhone.hint="Phone"
            etEmail.hint="Email"

            val layout = LinearLayout(this)
            layout.orientation=LinearLayout.VERTICAL
            layout.addView(etName)
            layout.addView(etPhone)
            layout.addView(etEmail)

            AlertDialog.Builder(this)
                .setTitle("Add Contact")
                .setView(layout)
                .setPositiveButton("Add"){_,_->

                    val contact = Contact(
                        etName.text.toString(),
                        etPhone.text.toString(),
                        etEmail.text.toString()
                    )

                    contactList.add(contact)
                    filteredList.add(contact)

                    adapter.notifyDataSetChanged()

                }
                .setNegativeButton("Cancel",null)
                .show()

        }

        listView.setOnItemClickListener { _,_,position,_ ->

            val c = filteredList[position]

            Toast.makeText(this,
                "Name: ${c.name}\nPhone: ${c.phone}\nEmail: ${c.email}",
                Toast.LENGTH_LONG).show()

        }

        listView.setOnItemLongClickListener { _,_,position,_ ->

            AlertDialog.Builder(this)
                .setTitle("Delete Contact?")
                .setPositiveButton("Delete"){_,_->

                    val c = filteredList[position]

                    contactList.remove(c)
                    filteredList.remove(c)

                    adapter.notifyDataSetChanged()

                }
                .setNegativeButton("Cancel",null)
                .show()

            true
        }

        searchView.setOnQueryTextListener(object:SearchView.OnQueryTextListener{

            override fun onQueryTextSubmit(query: String?) = false

            override fun onQueryTextChange(newText: String?): Boolean {

                filteredList.clear()

                contactList.filterTo(filteredList){
                    it.name.contains(newText!!,true)
                }

                adapter.notifyDataSetChanged()

                return true
            }

        })
    }
}