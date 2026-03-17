package com.example.tp1

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    val tag = "life cycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(tag, "This is the onCreate() stage")
        Toast.makeText(this, "onCreate() called", Toast.LENGTH_SHORT).show()

        val e1: EditText= findViewById(R.id.etValue1)
        val e2: EditText= findViewById(R.id.etValue2)
        val e3: EditText= findViewById(R.id.etValue3)
        val b : Button= findViewById(R.id.btnCalculate)
        val r : TextView= findViewById(R.id.tvResult)

        b.setOnClickListener {
            val v1= e1.text.toString().toDouble()
            val v2= e2.text.toString().toDouble()
            val v3= e3.text.toString().toDouble()

            val s = (v1+v2+v3)/3

            r.text=s.toString()

        }


    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "This is the onStart() stage")
        Toast.makeText(this, "onStart() called", Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "This is the onResume() stage")
        Toast.makeText(this, "onResume() called", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "This is the onPause() stage")
        Toast.makeText(this, "onPause() called", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "This is the onStop() stage")
        Toast.makeText(this, "onStop() called", Toast.LENGTH_SHORT).show()
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tag, "This is the onRestart() stage")
        Toast.makeText(this, "onRestart() called", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "This is the onDestroy() stage")
        Toast.makeText(this, "onDestroy() called", Toast.LENGTH_SHORT).show()
    }

   /* Handler(Looper.getMainLooper()).postDelayed({
        toast.cancel()
    }, 1000)
   */

}

