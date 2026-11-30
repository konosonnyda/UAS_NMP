package com.jonathan.uas_nmp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment
import com.jonathan.uas_nmp.databinding.FragmentQuestionBinding
import com.squareup.picasso.Picasso

class QuestionFragment : Fragment() {

    private var _binding: FragmentQuestionBinding? = null
    private val binding get() = _binding!!
    private var question: Question? = null
    private var nomorSoal: Int = 1

    companion object {
        private const val ARG_QUESTION = "question"
        private const val ARG_NUMBER = "number"

        val userAnswers = HashMap<Int, Int>()

        fun newInstance(question: Question, nomorSoal: Int) =
            QuestionFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(ARG_QUESTION, question)
                    putInt(ARG_NUMBER, nomorSoal)
                }
            }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            question = BundleCompat.getParcelable(
                it,
                ARG_QUESTION,
                Question::class.java
            )

            nomorSoal = it.getInt(ARG_NUMBER)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuestionBinding.inflate(
            inflater,
            container,
            false
        )
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        question?.let { q ->

            val url = q.image
            val builder = Picasso.Builder(view.context)
            builder.listener { picasso, uri, exception -> exception.printStackTrace() }
            Picasso.get().load(url).into(binding.imageView)

            binding.txtNomorSoal.text = "Soal $nomorSoal"
            binding.txtIsiSoal.text = q.soal

            binding.rdoPilihanJawaban.clearCheck()

            val pilihan = q.pilihan

            binding.rdoPilihanA.text = pilihan[0].pilihan
            binding.rdoPilihanB.text = pilihan[1].pilihan
            binding.rdoPilihanC.text = pilihan[2].pilihan
            binding.rdoPilihanD.text = pilihan[3].pilihan

            binding.rdoPilihanJawaban.setOnCheckedChangeListener { _, checkedId ->
                val indexDipilih = when (checkedId) {
                    R.id.rdoPilihanA -> 0
                    R.id.rdoPilihanB -> 1
                    R.id.rdoPilihanC -> 2
                    R.id.rdoPilihanD -> 3
                    else -> -1
                }
                if (indexDipilih != -1) {
                    userAnswers[nomorSoal] = pilihan[indexDipilih].is_benar
                }

            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}