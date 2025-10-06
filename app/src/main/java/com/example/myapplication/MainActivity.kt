package com.example.myapplication

import android.animation.Animator
import android.animation.ObjectAnimator
import android.animation.PropertyValuesHolder
import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.Keep
import androidx.core.animation.doOnEnd
import androidx.core.animation.doOnStart
import androidx.transition.Fade
import androidx.transition.Slide
import androidx.transition.TransitionManager
import androidx.transition.TransitionSet
import androidx.transition.TransitionValues
import androidx.transition.Visibility
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val parent: FrameLayout = binding.root
        val redSquare = View(this)
        redSquare.setBackgroundColor(Color.RED)
        val sizeInDp =
            TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 100f, resources.displayMetrics)
                .toInt()
        val params = FrameLayout.LayoutParams(sizeInDp, sizeInDp)
        parent.addView(redSquare, params)

        // Create a transition manager for the parent layout
        val transition = TransitionSet()
            .addTransition(Fade())
            .addTransition(ScaleIn())
        // Post a delayed task to change the red square to blue after 2 seconds
        parent.postDelayed({
            TransitionManager.beginDelayedTransition(parent, transition)
            parent.removeAllViews()
            val blueSquare = View(this)
            blueSquare.setBackgroundColor(Color.BLUE)
            parent.addView(blueSquare, params)
        }, 2000)
    }
}

class ScaleIn : Visibility() {
    init {
        mode = MODE_IN
    }

    override fun onAppear(
        sceneRoot: ViewGroup,
        view: View,
        startValues: TransitionValues?,
        endValues: TransitionValues?,
    ): Animator? {
        if (endValues?.view == null) return null
        endValues.view.scaleX = 0f
        endValues.view.scaleY = 0f
        val anim = ObjectAnimator.ofPropertyValuesHolder(
            endValues.view,
            PropertyValuesHolder.ofFloat(View.SCALE_X, 0f, 1f),
            PropertyValuesHolder.ofFloat(View.SCALE_Y, 0f, 1f)
        )
        anim.doOnStart {
            android.util.Log.d("ScaleIn", "onAppear: start")
        }
        anim.addUpdateListener {
            android.util.Log.d("ScaleIn", "onAppear: ${it.animatedValue}")
        }
        anim.doOnEnd {
            android.util.Log.d("ScaleIn", "onAppear: end")
            endValues.view.scaleX = 1f
            endValues.view.scaleY = 1f
        }
        android.util.Log.d("ScaleIn", "onAppear: $anim")
        return anim
    }
}