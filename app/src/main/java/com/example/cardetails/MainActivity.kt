package com.example.cardetails

import android.os.Bundle
import android.util.Log.v
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }//ViewCompat
        //Code goes below here
        //Declarations
        //UI Elements
        //constant contName = findViewById<ElementTye>(WhereToFindElement.WhatWeWantTFind.ElementId)



        // Connect variables to XML components
        val CarMake = findViewById<EditText>(R.id.edtCarMake)
        val CarModel = findViewById<EditText>(R.id.edtCarModel)
        val Year = findViewById<EditText>(R.id.edtYear)
        val LicensePlate = findViewById<EditText>(R.id.edtMileage)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // Button click event≤
        btnSubmit.setOnClickListener {

            val carMake = CarMake.text.toString()
            val carModel = CarModel.text.toString()
            val year = Year.text.toString()
            val licensePlate = LicensePlate.text.toString()

            if (carMake.isEmpty() || carModel.isEmpty() || year.isEmpty() || licensePlate.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Car Details Submitted, Thank you", Toast.LENGTH_SHORT).show()

                val saveButton: Button = findViewById(R.id.btnSubmit)
                saveButton.setOnClickListener {
                    val yearEditText: EditText = findViewById(R.id.edtYear)
                    val year = yearEditText.text.toString().toInt()

                    saveButton.setOnClickListener {
                        val yearStr = yearEditText.text.toString()

                        //Check empty field
                        if (yearStr.isEmpty()) {
                            yearEditText.error = "Year is required"
                            return@setOnClickListener
                        }

                        //Validation year
                        val year = yearStr.toInt()
                        if (year == null || year !in 1900..2026) {
                            yearEditText.error = "Enter 4-digits year must be between 1900 and 2026"
                            return@setOnClickListener
                        }else {
                            // Proceed with confirmation
                            Toast.makeText(this, "Car Details Submitted", Toast.LENGTH_SHORT).show()
                            //hello sir
                        }
                    }
                }
            }
        }
    }
}
