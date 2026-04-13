package com.example.ujian1pemrogramanandroidadvance.data.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.ujian1pemrogramanandroidadvance.R
import com.example.ujian1pemrogramanandroidadvance.data.ui.insert.DetailViewModel
import com.example.ujian1pemrogramanandroidadvance.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: DetailViewModel
    private var eventId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        eventId = arguments?.getInt("EVENT_ID") ?: 0
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[DetailViewModel::class.java]

        viewModel.event.observe(viewLifecycleOwner) { event ->
            event?.let {
                binding.tvTitle.text = it.name
                binding.tvSubtitle.text = it.cityName
                binding.tvDescription.text = it.description

                Glide.with(requireContext())
                    .load(it.mediaCover)
                    .into(binding.ivComic)
            }
        }

        viewModel.getDetailEvent(eventId)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}