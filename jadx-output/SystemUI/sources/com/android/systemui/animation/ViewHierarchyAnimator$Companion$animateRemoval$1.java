package com.android.systemui.animation;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewHierarchyAnimator$Companion$animateRemoval$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $rootView;
    public /* synthetic */ float[] $startAlphas;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int childCount = ((ViewGroup) this.$rootView).getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((ViewGroup) this.$rootView).getChildAt(i).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue() * this.$startAlphas[i]);
        }
    }
}
