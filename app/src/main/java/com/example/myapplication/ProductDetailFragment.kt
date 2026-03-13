package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name = arguments?.getString("name")
        val price = arguments?.getInt("price")
        val description = arguments?.getString("description")

        val tvName = view.findViewById<TextView>(R.id.tvDetailName)
        val tvPrice = view.findViewById<TextView>(R.id.tvDetailPrice)
        val tvDesc = view.findViewById<TextView>(R.id.tvDetailDescription)

        tvName.text = name
        tvPrice.text = "Цена: $price Сом"
        tvDesc.text = description
    }
}