package com.android.systemui.statusbar;

import android.animation.ValueAnimator;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.statusbar.phone.ScrimController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SplitShadeLockScreenOverScroller$releaseOverScroll$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitShadeLockScreenOverScroller this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        QS qs = this.this$0.getQS();
        if (qs != null) {
            qs.setOverScrollAmount(iIntValue);
        }
        ((ScrimController) this.this$0.scrimController.get()).setNotificationsOverScrollAmount(iIntValue);
        this.this$0.getNsslController().setOverScrollAmount(iIntValue);
    }
}
