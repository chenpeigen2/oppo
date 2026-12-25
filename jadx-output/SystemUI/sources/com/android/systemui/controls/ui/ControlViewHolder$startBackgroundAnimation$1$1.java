package com.android.systemui.controls.ui;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.MathUtils;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.controls.ui.ControlViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlViewHolder$startBackgroundAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Drawable $clipDrawable;
    public /* synthetic */ int $newBaseColor;
    public /* synthetic */ int $newClipColor;
    public /* synthetic */ float $oldAlpha;
    public /* synthetic */ int $oldBaseColor;
    public /* synthetic */ int $oldClipColor;
    public /* synthetic */ ControlViewHolder this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int iBlendARGB = ColorUtils.blendARGB(this.$oldClipColor, this.$newClipColor, valueAnimator.getAnimatedFraction());
        int iBlendARGB2 = ColorUtils.blendARGB(this.$oldBaseColor, this.$newBaseColor, valueAnimator.getAnimatedFraction());
        float fLerp = MathUtils.lerp(this.$oldAlpha, 1.0f, valueAnimator.getAnimatedFraction());
        ControlViewHolder controlViewHolder = this.this$0;
        Drawable drawable = this.$clipDrawable;
        ControlViewHolder.Companion companion = ControlViewHolder.Companion;
        controlViewHolder.applyBackgroundChange(drawable, iIntValue, iBlendARGB, iBlendARGB2, fLerp);
    }
}
