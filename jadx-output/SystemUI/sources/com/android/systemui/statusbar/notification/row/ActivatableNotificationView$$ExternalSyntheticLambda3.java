package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import android.view.Choreographer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda3 implements Choreographer.FrameCallback {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ boolean f$2;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        ValueAnimator valueAnimator = this.f$1;
        boolean z = this.f$2;
        ValueAnimator valueAnimator2 = activatableNotificationView.mAppearAnimator;
        if (valueAnimator2 == valueAnimator) {
            valueAnimator2.start();
        } else {
            activatableNotificationView.onAppearAnimationSkipped(z);
        }
    }
}
