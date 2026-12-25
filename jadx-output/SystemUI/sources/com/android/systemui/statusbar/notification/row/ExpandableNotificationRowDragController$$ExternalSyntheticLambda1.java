package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ExpandableNotificationRowDragController$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SurfaceControl.Transaction transaction = this.f$0;
        transaction.setAlpha(this.f$1, 1.0f - valueAnimator.getAnimatedFraction());
        transaction.apply();
    }
}
