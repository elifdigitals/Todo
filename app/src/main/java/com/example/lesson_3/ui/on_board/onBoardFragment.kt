package com.example.lesson_3.ui.on_board
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.example.lesson_3.R
import com.example.lesson_3.data.models.OnBoardModel
import com.example.lesson_3.databinding.FragmentOnBoardBinding
import com.example.lesson_3.ui.Pref
import com.example.lesson_3.ui.on_board.adapter.OnBoardAdapter

class onBoardFragment : Fragment() {

    private lateinit var binding: FragmentOnBoardBinding
    private lateinit var adapter: OnBoardAdapter
    private lateinit var pref: Pref

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentOnBoardBinding.inflate(inflater, container, false)

        pref = Pref(requireContext())

        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = OnBoardAdapter(loadOnBoardData())
        binding.vpOnBoard.adapter = adapter

        binding.circleIndicator.setViewPager(binding.vpOnBoard)

        binding.vpOnBoard.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)


                if (position == adapter.itemCount - 1) {
                    binding.btnStart.visibility = View.VISIBLE
                    binding.btnSkip.visibility = View.GONE
                } else {
                    binding.btnStart.visibility = View.GONE
                    binding.btnSkip.visibility = View.VISIBLE
                }
            }
        })

        binding.btnSkip.setOnClickListener {
            binding.vpOnBoard.currentItem = adapter.itemCount - 1
        }

        binding.btnStart.setOnClickListener {
            pref.saveOnBoardShown(true)
            navigateToHome()
        }
    }

    private fun navigateToHome() {
        findNavController().navigate(R.id.action_onBoardFragment_to_authFragment)
    }

    private fun loadOnBoardData(): List<OnBoardModel> {
        return listOf(
            OnBoardModel(
                title = "Удобство",
                desc = "Создавайте заметки в два клика! Записывайте мысли, идеи и важные задачи мгновенно.",
                lottieRes = R.raw.animation
            ),
            OnBoardModel(
                title = "Организация",
                desc = "Организуйте заметки по папкам и тегам. Легко находите нужную информацию в любое время.",
                lottieRes = R.raw.animation
            ),
            OnBoardModel(
                title = "Синхронизация",
                desc = "Синхронизация на всех устройствах. Доступ к записям в любое время и в любом месте.",
                lottieRes = R.raw.animation
            )
        )
    }
}