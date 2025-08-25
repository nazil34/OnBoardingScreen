package com.pkm.onboardingscreen

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.pkm.onboardingscreen.databinding.FragmentOnboardingItemBinding

class OnboardingItemFragment : Fragment() {

    private var imageResId: Int = 0
    private var title: String? = null
    private var desc: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            imageResId = it.getInt(ARG_IMAGE)
            title = it.getString(ARG_TITLE)
            desc = it.getString(ARG_DESC)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_onboarding_item, container, false)

        val imageView = view.findViewById<ImageView>(R.id.img_slide)
        val titleView = view.findViewById<TextView>(R.id.tv_title)
        val descView = view.findViewById<TextView>(R.id.tv_description)

        Glide.with(this)
            .load(imageResId)
            .into(imageView)

        titleView.text = title
        descView.text = desc

        return view
    }

    companion object {
        private const val ARG_IMAGE = "arg_image"
        private const val ARG_TITLE = "arg_title"
        private const val ARG_DESC = "arg_desc"

        fun newInstance(imageResId: Int, title: String, desc: String) =
            OnboardingItemFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_IMAGE, imageResId)
                    putString(ARG_TITLE, title)
                    putString(ARG_DESC, desc)
                }
            }
    }
}

