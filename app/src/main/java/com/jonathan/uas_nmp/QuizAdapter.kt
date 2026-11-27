package com.jonathan.uas_nmp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jonathan.uas_nmp.databinding.ActivityMainBinding
import com.jonathan.uas_nmp.databinding.QuizCardBinding

class QuizAdapter(
    val quizList: ArrayList<Quiz>
) : RecyclerView.Adapter<QuizAdapter.QuizViewHolder>() {

    class QuizViewHolder(
        val binding: QuizCardBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): QuizAdapter.QuizViewHolder {
        val binding = QuizCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,false)
        return QuizViewHolder(binding)
    }

    override fun onBindViewHolder(holder: QuizAdapter.QuizViewHolder, position: Int) {
        val quiz = quizList[position]

        holder.binding.txtQuestionTitle.text = quiz.namaAnime
        holder.binding.txtDifficulty.text = quiz.difficulty
        holder.binding.imgQuestion.setImageResource(quiz.gambarSoal)
    }

    override fun getItemCount(): Int {
        return quizList.size
    }

    fun updateData(newList: ArrayList<Quiz>) {
        quizList.clear()
        quizList.addAll(newList)
        notifyDataSetChanged()
    }

}
