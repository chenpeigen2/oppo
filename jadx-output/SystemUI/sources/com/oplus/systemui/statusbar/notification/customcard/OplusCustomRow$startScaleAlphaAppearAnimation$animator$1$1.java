package com.oplus.systemui.statusbar.notification.customcard;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.animation.RowAppearAnimationEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusCustomRow$startScaleAlphaAppearAnimation$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $isAppearing;
    public /* synthetic */ boolean $isHeadsUpAnimation;
    public /* synthetic */ OplusCustomRow this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.appearAnimationFraction = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        RowAppearAnimationEx rowAppearAnimationEx = this.this$0.getRowAppearAnimationEx();
        boolean z = this.$isAppearing;
        boolean z2 = this.$isHeadsUpAnimation;
        OplusCustomRow oplusCustomRow = this.this$0;
        rowAppearAnimationEx.doAppearAnimation(z, z2, oplusCustomRow.appearAnimationFraction, oplusCustomRow);
    }
}
