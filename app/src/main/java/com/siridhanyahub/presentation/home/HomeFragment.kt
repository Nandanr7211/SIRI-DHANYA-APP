package com.siridhanyahub.presentation.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.siridhanyahub.R
import com.siridhanyahub.data.repository.MilletRepository
import com.siridhanyahub.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var milletRepository: MilletRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupMilletsRecyclerView()
        setupCategoriesRecyclerView()
    }

    private fun setupMilletsRecyclerView() {
        val adapter = MilletAdapter { millet ->
            // Handle millet click
        }
        binding.milletsRecyclerView.adapter = adapter
        adapter.submitList(milletRepository.getAllMillets())
    }

    private fun setupCategoriesRecyclerView() {
        val categories = listOf(
            Category("Mandi Watch", "Live market prices", R.drawable.ic_mandi, "mandi"),
            Category("Recipe Lab", "Delicious millet dishes", R.drawable.ic_home, "recipes"),
            Category("Health Benefits", "Why eat millets?", R.drawable.ic_favorite, "health"),
            Category("AI Assistant", "Ask Gemini anything", R.drawable.ic_ai, "ai")
        )

        val adapter = CategoryAdapter(categories) { category ->
            when (category.id) {
                "mandi" -> findNavController().navigate(R.id.marketFragment)
                "ai" -> findNavController().navigate(R.id.aiFragment)
                // Add others as needed
            }
        }
        binding.categoriesRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
