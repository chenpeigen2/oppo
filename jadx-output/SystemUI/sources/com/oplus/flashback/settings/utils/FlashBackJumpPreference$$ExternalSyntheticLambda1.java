package com.oplus.flashback.settings.utils;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackJumpPreference$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ FlashBackJumpPreference f$0;
    public /* synthetic */ View f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FlashBackJumpPreference flashBackJumpPreference = this.f$0;
        View view = this.f$1;
        flashBackJumpPreference.mItemAnimationPressValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (!flashBackJumpPreference.mIsNeedToDelayCancelScaleAnim || valueAnimator.getCurrentPlayTime() <= valueAnimator.getDuration() * 0.4f) {
            return;
        }
        flashBackJumpPreference.mIsNeedToDelayCancelScaleAnim = false;
        valueAnimator.cancel();
        flashBackJumpPreference.animateNormal(view);
    }
}
