package com.rmspl.todo;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

public class Splashscreenanimation {

    public static void start(ImageView logo, TextView appName) {
        // Initial states
        logo.setAlpha(0f);
        logo.setScaleX(0.5f);
        logo.setScaleY(0.5f);
        logo.setRotation(-180f);

        appName.setAlpha(0f);
        appName.setTranslationY(100f);

        // Logo Animation: Rotate, Scale Up, and Fade In
        logo.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .rotation(0f)
                .setDuration(1500)
                .setInterpolator(new AnticipateOvershootInterpolator())
                .start();

        // Text Animation: Slide Up and Fade In
        appName.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(1200)
                .setStartDelay(600)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();
    }
}
