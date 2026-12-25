package com.android.settingslib.widget;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.android.settingslib.widget.StatusBannerPreference;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatusBannerPreference$animateTransition$2$updateListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $toView;
    public /* synthetic */ View $view;
    public /* synthetic */ StatusBannerPreference.ViewHolder $views;
    public boolean revealTriggered;
    public /* synthetic */ StatusBannerPreference this$0;

    public final boolean getRevealTriggered() {
        return this.revealTriggered;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        if (this.revealTriggered || f > 0.4f) {
            return;
        }
        this.$view.setVisibility(4);
        ArrayList arrayList = dynamicAnimation.mUpdateListeners;
        int iIndexOf = arrayList.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        View view = this.$toView;
        if (view != null) {
            StatusBannerPreference.startRevealAnimation(view, this.$views);
        }
        this.revealTriggered = true;
    }

    public final void setRevealTriggered(boolean z) {
        this.revealTriggered = z;
    }
}
