package com.example.lesson_3.ui.on_board.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lesson_3.data.models.OnBoardModel
import com.example.lesson_3.databinding.ItemOnBoardBinding

class OnBoardAdapter(private val onBoardList: List<OnBoardModel>) :
    RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnBoardViewHolder {
        val binding = ItemOnBoardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OnBoardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OnBoardViewHolder, position: Int) {
        holder.bind(onBoardList[position])
    }

    override fun getItemCount(): Int = onBoardList.size

    inner class OnBoardViewHolder(private val binding: ItemOnBoardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(onBoardModel: OnBoardModel) {
            binding.tvTitle.text = onBoardModel.title
            binding.tvInfo.text = onBoardModel.desc
            binding.lottieAnim.setAnimation(onBoardModel.lottieRes)
            binding.lottieAnim.playAnimation()

        }
    }
}