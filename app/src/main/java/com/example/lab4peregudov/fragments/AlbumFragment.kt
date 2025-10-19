package com.example.lab4peregudov.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.example.lab4peregudov.R

class AlbumFragment : Fragment() {
    
    companion object {
        private const val ARG_IMAGE_RES = "image_res"
        
        fun newInstance(imageRes: Int): AlbumFragment {
            val fragment = AlbumFragment()
            val args = Bundle()
            args.putInt(ARG_IMAGE_RES, imageRes)
            fragment.arguments = args
            return fragment
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_album, container, false)
        
        val imageView = view.findViewById<ImageView>(R.id.albumImageView)
        val imageRes = arguments?.getInt(ARG_IMAGE_RES) ?: R.drawable.placeholder
        imageView.setImageResource(imageRes)
        
        return view
    }
}
