package cl.unab.evaluacion_modulo5.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import cl.unab.evaluacion_modulo5.data.ActivityItem
import cl.unab.evaluacion_modulo5.databinding.ItemActivityBinding

class ActivityAdapter(
    private val onClick: (ActivityItem) -> Unit
) : ListAdapter<ActivityItem, ActivityAdapter.VH>(Diff) {

    object Diff : DiffUtil.ItemCallback<ActivityItem>() {
        override fun areItemsTheSame(oldItem: ActivityItem, newItem: ActivityItem): Boolean =
            oldItem.name == newItem.name && oldItem.date == newItem.date && oldItem.time == newItem.time

        override fun areContentsTheSame(oldItem: ActivityItem, newItem: ActivityItem): Boolean =
            oldItem == newItem
    }

    inner class VH(private val b: ItemActivityBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: ActivityItem) {
            b.tvTitle.text = item.name
            b.tvSubtitle.text = "${item.date} • ${item.time}"
            b.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemActivityBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))
}

