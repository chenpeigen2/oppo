package com.oplus.systemui.statusbar.notification.view;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCloseAllButton$executeScaleAnimator$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $isPressed;
    public /* synthetic */ OplusCloseAllButton this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.currentScale = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (this.this$0.isNeedToDelayCancelScaleAnim && this.$isPressed && valueAnimator.getCurrentPlayTime() > valueAnimator.getDuration() * 0.4f) {
            valueAnimator.cancel();
            this.this$0.executeScaleAnimator$1(false);
        } else {
            OplusCloseAllButton oplusCloseAllButton = this.this$0;
            oplusCloseAllButton.setScale(oplusCloseAllButton.currentScale);
        }
    }
}
