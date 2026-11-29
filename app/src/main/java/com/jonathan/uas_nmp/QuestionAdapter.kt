package com.jonathan.uas_nmp

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class QuestionAdapter(
    activity: AppCompatActivity,
    private val questionList: ArrayList<Question>
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int {
        return questionList.size
    }

    override fun createFragment(position: Int): Fragment {
        return QuestionFragment.newInstance(
            questionList[position],
            position + 1
        )
    }
}