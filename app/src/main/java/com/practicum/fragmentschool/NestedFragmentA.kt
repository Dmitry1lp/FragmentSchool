package com.practicum.fragmentschool

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.practicum.fragmentschool.databinding.FragmentANestedBinding

class NestedFragmentA : Fragment() {

    private var _binding: FragmentANestedBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentANestedBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.songText.text = (requireActivity() as Song).getName()
            .plus(other = " | A")
        /**
         * При нажатии на кнопку заменяем фрагмент, который находится внутри контейнера
         * "fragment_child_container", на новый
         */
        binding.button.setOnClickListener {
            // Тут транзакция реализована через extension-функцию, а не через цепочку из методов
            (parentFragment as? SelectPage)?.navigateTo(page = 1)
            }
        }
    }
