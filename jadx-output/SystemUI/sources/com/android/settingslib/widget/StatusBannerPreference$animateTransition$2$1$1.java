package com.android.settingslib.widget;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatusBannerPreference$animateTransition$2$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ((ImageView) this.$view).setColorFilter(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
