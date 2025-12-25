package com.example.tbc_collab_android.presentation.screen.create_account.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.tbc_collab_android.presentation.screen.create_account.model.DepartmentUi
import android.widget.TextView

class DepartmentAdapter(
    context: Context,
    private val items: MutableList<DepartmentUi>
) : ArrayAdapter<DepartmentUi>(context, android.R.layout.simple_list_item_1, items) {
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {
        val view = super.getView(position, convertView, parent)
        view.findViewById<TextView>(android.R.id.text1).text =
            items[position].name
        return view
    }
    fun submitList(newItems: List<DepartmentUi>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}

