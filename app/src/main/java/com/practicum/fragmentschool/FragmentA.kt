package com.practicum.fragmentschool

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.practicum.fragmentschool.databinding.FragmentABinding

class FragmentA : Fragment(), SelectPage {

    private var _binding: FragmentABinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentABinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.songText.text = requireArguments().getString("SONG_ID_KEY")

        val adapter = PagerAdapter(hostFragment = this)
        binding.pager.adapter = adapter
    }

    override fun navigateTo(page: Int) {
        binding.pager.currentItem - page
    }
    companion object {
        const val SONG_ID_KEY = "SONG_ID_KEY"

        fun newInstance(songName: String) = FragmentA().apply {
            arguments = bundleOf(SONG_ID_KEY to songName)
        }
    }



}