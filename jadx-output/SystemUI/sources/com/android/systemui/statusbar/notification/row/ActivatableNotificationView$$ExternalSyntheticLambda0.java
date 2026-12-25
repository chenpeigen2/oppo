package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.NotificationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ActivatableNotificationView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        activatableNotificationView.setBackgroundTintColor(NotificationUtils.interpolateColors(valueAnimator.getAnimatedFraction(), activatableNotificationView.mStartTint, activatableNotificationView.mTargetTint));
    }
}
