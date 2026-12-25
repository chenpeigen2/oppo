package com.android.systemui.statusbar.notification.stack;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ExpandableViewState$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ExpandableView f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z = this.f$0;
        ExpandableView expandableView = this.f$1;
        if (z) {
            expandableView.setClipTopAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
        } else {
            expandableView.setClipBottomAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }
}
