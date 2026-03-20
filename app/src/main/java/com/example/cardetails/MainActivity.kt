package com.example.cardetails

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }

        // Connect variables to XML components
        val edtCarMake = findViewById<EditText>(R.id.edtCarMake)
        val edtCarModel = findViewById<EditText>(R.id.edtCarModel)
        val edtYear = findViewById<EditText>(R.id.edtYear)
        val edtMileage = findViewById<EditText>(R.id.edtMileage)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        // Button click event
        btnSubmit.setOnClickListener {
            val carMake = edtCarMake.text.toString().trim()
            val carModel = edtCarModel.text.toString().trim()
            val yearStr = edtYear.text.toString().trim()
            val mileageStr = edtMileage.text.toString().trim()

            // Validation: Check if any fields are empty
            if (carMake.isEmpty() || carModel.isEmpty() || yearStr.isEmpty() || mileageStr.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validation: Year check
            val year = yearStr.toIntOrNull()
            if (year == null || year !in 1900..2026) {
                edtYear.error = "Enter a valid year between 1900 and 2026"
                return@setOnClickListener
            }

            // Show confirmation dialog if validation passes
            showConfirmDialog(edtCarMake, edtCarModel, edtYear, edtMileage)
        }
    }

    private fun showConfirmDialog(
        edtCarMake: EditText,
        edtCarModel: EditText,
        edtYear: EditText,
        edtMileage: EditText
    ) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Confirm Details")
        builder.setMessage("Do you want to save these car details?")

        builder.setPositiveButton("Save") { _, _ ->
            // Handle save logic
            Toast.makeText(this, "Car Details Submitted, Thank you", Toast.LENGTH_SHORT).show()
        }

        builder.setNegativeButton("Delete") { _, _ ->
            // Clear input fields
            edtCarMake.text.clear()
            edtCarModel.text.clear()
            edtYear.text.clear()
            edtMileage.text.clear()
            Toast.makeText(this, "Fields cleared", Toast.LENGTH_SHORT).show()
        }

        builder.setNeutralButton("Cancel", null)

        builder.show()
    }
}
