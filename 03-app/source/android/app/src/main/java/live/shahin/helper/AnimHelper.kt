package live.shahin.helper

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.AccelerateInterpolator

object AnimHelper {
    fun animateExitToLeft(view: View) {
        val screenWidth = view.resources.displayMetrics.widthPixels
        val translationAnim =
            ObjectAnimator.ofFloat(view, View.TRANSLATION_X, 0f, -screenWidth.toFloat())
        val fadeAnim = ObjectAnimator.ofFloat(view, View.ALPHA, 1f, 0f)
        val animatorSet = AnimatorSet().apply {
            playTogether(translationAnim, fadeAnim)
            duration = 300
            interpolator = AccelerateInterpolator()
        }
        animatorSet.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                view.visibility = View.GONE
            }
        })
        animatorSet.start()
    }

    fun animateExitToTop(view: View) {
        val screenHeight = view.resources.displayMetrics.heightPixels
        val translationAnim = ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, 0f, -screenHeight.toFloat())
        val fadeAnim = ObjectAnimator.ofFloat(view, View.ALPHA, 1f, 0f)
        val animatorSet = AnimatorSet().apply {
            playTogether(translationAnim, fadeAnim)
            duration = 300
            interpolator = AccelerateInterpolator()
        }
        animatorSet.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                view.visibility = View.GONE
            }
        })
        animatorSet.start()
    }

}