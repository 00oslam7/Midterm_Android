package com.example.myapplication

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val adapter = ProductAdapter(ProductRepository.products) { product ->
            goToDetails(product)
        }
        recyclerView.adapter = adapter
    }

    private fun goToDetails(product: Product) {
        val bundle = bundleOf(
            "name" to product.name,
            "price" to product.price,
            "description" to product.description
        )
        findNavController().navigate(
            R.id.action_productListFragment_to_productDetailFragment,
            bundle
        )
    }
}