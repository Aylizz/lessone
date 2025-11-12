package com.example.lessone.iu.detail.main.on_boardd.adapter

import android.view.ViewGroup
import androidx.core.view.LayoutInflaterCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.lessone.databinding.ItemOnBoardBinding


class OnBoardAdapter(val onBoardList: List<OnBoardModel>) :
        RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnBoardViewHolder {
        return OnBoardViewHolder(ItemOnBoardBinding.inflate(LayoutInflater.from(parent.context),parent,false))

        }

    override fun onBindViewHolder(
        holder: OnBoardViewHolder
        position: Int
        ) {
        holder.onBind(onBoardList[position])
    }
}

    override fun getItemCount(): Int {
        return onBoardList.size
    }
class OnBoardAdapter: RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {
    class OnBoardViewHolder(private val binding: ItemOnBoardBinding) :
            RecyclerView.ViewHolder(binding.root) {
        fun onBind(onBoardModel: OnBoardModel) {
            binding.apply {
                tvTitle.text = onBoardModel.title
                tvDesc.text = onBoardModel.desc
            }
        }
            }


}