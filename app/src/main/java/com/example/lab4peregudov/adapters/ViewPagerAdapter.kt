package com.example.lab4peregudov.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.lab4peregudov.R
import com.example.lab4peregudov.fragments.AlbumFragment

class ViewPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    
    private val albums = listOf(
        R.drawable.album1,
        R.drawable.album2,
        R.drawable.album3
    )
    
    override fun getItemCount(): Int = albums.size
    
    override fun createFragment(position: Int): Fragment {
        return AlbumFragment.newInstance(albums[position])
    }
}
