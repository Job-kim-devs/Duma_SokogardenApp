package com.example.duma_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        retrieving the information about the product passed using the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)

//        fetching the textviews for the name and cost
        val txtname = findViewById<TextView>(R.id.txtproductname)
        val txtcost = findViewById<TextView>(R.id.txtproductcost)

//        updating the textviews with the retrieved data
        txtname.text = name
        txtcost.text = "Ksh $cost"

//        fetching the button and edittext
        val btnpay = findViewById<Button>(R.id.pay)
        val phone = findViewById<EditText>(R.id.phone)

//        setting the onclicklistener to the button
        btnpay.setOnClickListener {
//            setting the api end point
            val api = "http://dumajob.alwaysdata.net/api/mpesa_payment"
//            attaching user inputs to params variable
            val params = RequestParams()
            params.put("amount", cost)
            params.put("phone", phone.text.toString())

//            posting the data to the database
            val helper = ApiHelper(applicationContext)
            helper.post(api, params)
        }
    }
}