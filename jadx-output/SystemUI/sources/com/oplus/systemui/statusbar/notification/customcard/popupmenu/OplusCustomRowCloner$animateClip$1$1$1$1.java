package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.animation.ValueAnimator;
import android.view.View;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomRowCloner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRowCloner$animateClip$1$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusCustomViewRoundClipView $clonedView;
    public /* synthetic */ View $originView;
    public /* synthetic */ OplusCustomRowCloner this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        OplusCustomRowCloner oplusCustomRowCloner = this.this$0;
        OplusCustomRowCloner.Companion companion = OplusCustomRowCloner.Companion;
        boolean zIsRtl = oplusCustomRowCloner.isRtl();
        OplusCustomViewRoundClipView oplusCustomViewRoundClipView = this.$clonedView;
        if (zIsRtl) {
            oplusCustomViewRoundClipView.setClipLeftAmount((int) fFloatValue);
        } else {
            oplusCustomViewRoundClipView.setClipRightAmount(((OplusCustomRow) this.$originView).getWidth() + ((int) fFloatValue));
        }
        this.$clonedView.invalidateOutline();
    }
}
