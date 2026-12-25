package com.android.settingslib.widget;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatusBannerPreference$animateTransition$2$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $view;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.$view.setVisibility(8);
        this.$view.setScaleX(1.0f);
        this.$view.setScaleY(1.0f);
        View view = this.$view;
        if (view instanceof ImageView) {
            ((ImageView) view).clearColorFilter();
        }
        if (this.$view.getId() == -1 && (this.$view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.$view.getParent()).removeView(this.$view);
        }
    }
}
