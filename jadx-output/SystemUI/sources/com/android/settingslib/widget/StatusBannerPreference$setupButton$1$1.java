package com.android.settingslib.widget;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.button.MaterialButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatusBannerPreference$setupButton$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int[][] $backgroundStates;
    public /* synthetic */ MaterialButton $this_apply;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.$this_apply.setBackgroundTintList(new ColorStateList(this.$backgroundStates, new int[]{iIntValue, ColorUtils.setAlphaComponent(iIntValue, 97)}));
    }
}
