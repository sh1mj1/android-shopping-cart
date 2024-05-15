package woowacourse.shopping

import android.util.Log
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView

import woowacourse.shopping.placeholder.PlaceholderContent.PlaceholderItem
import woowacourse.shopping.databinding.FragmentItemBinding

/**
 * [RecyclerView.Adapter] that can display a [PlaceholderItem].
 * TODO: Replace the implementation with code for your data type.
 */
class MyItemRecyclerViewAdapter(
    private val values: List<PlaceholderItem>
) : RecyclerView.Adapter<MyItemRecyclerViewAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        return ViewHolder(FragmentItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = values[position]
        holder.idView.text = item.id
        holder.contentView.text = item.content

        holder.root.setOnClickListener {
            Log.d(TAG, "onBindViewHolder: root CLicked")
        }

//        holder.contentView.setOnClickListener {
//            Log.d(TAG, "onBindViewHolder: button CLicked")
//        }

    }

    override fun getItemCount(): Int = values.size

    inner class ViewHolder(binding: FragmentItemBinding) : RecyclerView.ViewHolder(binding.root) {
        val root: View = binding.root
        val idView: TextView = binding.itemNumber
        val contentView: Button = binding.content

        override fun toString(): String {
            return super.toString() + " '" + contentView.text + "'"
        }
    }

    companion object {
        private const val TAG = "MyItemRecyclerViewAdapter"
    }
}


// make the listViewAdpater using ListView & BaseAdpater which has same feature of  the RecyclerViewAdapter above
class MyItemListViewAdapter(
    private val values: List<PlaceholderItem>
) : BaseAdapter() {

    override fun getCount(): Int {
        return values.size
    }

    override fun getItem(position: Int): Any {
        return values[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View = convertView ?: LayoutInflater.from(parent?.context).inflate(R.layout.fragment_item, parent, false)

        val idView: TextView = view.findViewById(R.id.item_number)
        val contentView: Button = view.findViewById(R.id.content)

        val item = values[position]
        idView.text = item.id
        contentView.text = item.content

        view.setOnClickListener {
            Log.d(TAG, "getView: root CLicked")
        }
//
        contentView.isEnabled = false
//        contentView.setOnClickListener {
//            Log.d(TAG, "getView: button CLicked")
//        }

        return view
    }

    companion object {
        private const val TAG = "MyItemListViewAdapter"
    }
}

