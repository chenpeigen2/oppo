package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.PathInterpolator;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.ViewUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MaterialMainContainerBackHelper extends MaterialBackAnimationHelper {
    public float[] expandedCornerRadii;
    public Rect initialHideFromClipBounds;
    public Rect initialHideToClipBounds;
    public float initialTouchY;
    public float maxTranslationY;
    public float minEdgeGap;

    public final AnimatorSet createResetScaleAndTranslationAnimator(final View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.view, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.view, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.view, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.motion.MaterialMainContainerBackHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        return animatorSet;
    }

    public float[] getExpandedCornerRadii() {
        float[] fArr;
        RoundedCorner roundedCorner;
        RoundedCorner roundedCorner2;
        RoundedCorner roundedCorner3;
        RoundedCorner roundedCorner4;
        if (this.expandedCornerRadii == null) {
            WindowInsets rootWindowInsets = this.view.getRootWindowInsets();
            if (rootWindowInsets != null) {
                DisplayMetrics displayMetrics = this.view.getResources().getDisplayMetrics();
                int i = displayMetrics.widthPixels;
                int i2 = displayMetrics.heightPixels;
                int[] iArr = new int[2];
                this.view.getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                int width = this.view.getWidth();
                int height = this.view.getHeight();
                int radius = (i3 == 0 && i4 == 0 && (roundedCorner4 = rootWindowInsets.getRoundedCorner(0)) != null) ? roundedCorner4.getRadius() : 0;
                int i5 = width + i3;
                int radius2 = (i5 < i || i4 != 0 || (roundedCorner3 = rootWindowInsets.getRoundedCorner(1)) == null) ? 0 : roundedCorner3.getRadius();
                int radius3 = (i5 < i || i4 + height < i2 || (roundedCorner2 = rootWindowInsets.getRoundedCorner(2)) == null) ? 0 : roundedCorner2.getRadius();
                int radius4 = (i3 != 0 || i4 + height < i2 || (roundedCorner = rootWindowInsets.getRoundedCorner(3)) == null) ? 0 : roundedCorner.getRadius();
                float f = radius;
                float f2 = radius2;
                float f3 = radius3;
                float f4 = radius4;
                fArr = new float[]{f, f, f2, f2, f3, f3, f4, f4};
            } else {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            }
            this.expandedCornerRadii = fArr;
        }
        return this.expandedCornerRadii;
    }

    public Rect getInitialHideFromClipBounds() {
        return this.initialHideFromClipBounds;
    }

    public Rect getInitialHideToClipBounds() {
        return this.initialHideToClipBounds;
    }

    public void startBackProgress(float f, View view) {
        this.initialHideToClipBounds = ViewUtils.calculateRectFromBounds(this.view);
        if (view != null) {
            this.initialHideFromClipBounds = ViewUtils.calculateOffsetRectFromBounds(this.view, view);
        }
        this.initialTouchY = f;
    }

    public void updateBackProgress(float f, boolean z, float f2, float f3) {
        float f4 = this.minEdgeGap;
        float interpolation = ((PathInterpolator) this.progressInterpolator).getInterpolation(f);
        float width = this.view.getWidth();
        float height = this.view.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fLerp = AnimationUtils.lerp(1.0f, 0.9f, interpolation);
        float fLerp2 = AnimationUtils.lerp(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f4), interpolation) * (z ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fLerp * height)) / 2.0f) - f4), this.maxTranslationY);
        float f5 = f2 - this.initialTouchY;
        float fLerp3 = AnimationUtils.lerp(0.0f, fMin, Math.abs(f5) / height) * Math.signum(f5);
        if (Float.isNaN(fLerp) || Float.isNaN(fLerp2) || Float.isNaN(fLerp3)) {
            return;
        }
        this.view.setScaleX(fLerp);
        this.view.setScaleY(fLerp);
        this.view.setTranslationX(fLerp2);
        this.view.setTranslationY(fLerp3);
        View view = this.view;
        if (view instanceof ClippableRoundedCornerLayout) {
            float[] expandedCornerRadii = getExpandedCornerRadii();
            ((ClippableRoundedCornerLayout) view).updateCornerRadii(new float[]{AnimationUtils.lerp(expandedCornerRadii[0], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[1], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[2], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[3], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[4], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[5], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[6], f3, interpolation), AnimationUtils.lerp(expandedCornerRadii[7], f3, interpolation)});
        }
    }
}
