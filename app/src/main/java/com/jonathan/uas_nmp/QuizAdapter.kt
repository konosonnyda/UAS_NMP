package com.jonathan.uas_nmp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jonathan.uas_nmp.QuizActivity.Companion.QUIZ_ID
import com.jonathan.uas_nmp.databinding.ActivityMainBinding
import com.jonathan.uas_nmp.databinding.QuizCardBinding
import com.squareup.picasso.Picasso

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

        val url = quizList[position].image
        val builder = Picasso.Builder(holder.itemView.context)
        builder.listener { picasso, uri, exception -> exception.printStackTrace() }
        Picasso.get().load(url).into(holder.binding.imgQuestion)

        holder.binding.txtQuestionTitle.text = quiz.title
//        holder.binding.txtDifficulty.text = quiz.difficulty
        holder.binding.txtEasy.visibility = View.GONE
        holder.binding.txtMedium.visibility = View.GONE
        holder.binding.txtHard.visibility = View.GONE
        if(quiz.difficulty == "Easy") {
            holder.binding.txtEasy.visibility = View.VISIBLE
        } else if(quiz.difficulty == "Medium") {
            holder.binding.txtMedium.visibility = View.VISIBLE
        } else {
            holder.binding.txtHard.visibility = View.VISIBLE
        }
//        holder.binding.imgQuestion.setImageResource(quiz.gambarSoal)
        holder.binding.btnPlay.setOnClickListener {
            val intent = Intent(holder.itemView.context, QuizActivity::class.java)
            intent.putExtra(QUIZ_ID, quiz.id)
            holder.itemView.context.startActivity(intent)
        }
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
