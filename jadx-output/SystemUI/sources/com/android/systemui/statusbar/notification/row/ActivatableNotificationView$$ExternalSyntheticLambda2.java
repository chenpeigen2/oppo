package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.animation.RowAppearAnimationEx;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ExpandableView.ClipSide f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        boolean z = this.f$1;
        ExpandableView.ClipSide clipSide = this.f$2;
        int i = ActivatableNotificationView.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        activatableNotificationView.mAppearAnimationFraction = fFloatValue;
        RowAppearAnimationEx rowAppearAnimationEx = activatableNotificationView.mRowAppearAnimationEx;
        if (rowAppearAnimationEx != null) {
            rowAppearAnimationEx.doAppearAnimation(z, activatableNotificationView.mIsHeadsUpAnimation, fFloatValue, activatableNotificationView);
        }
        activatableNotificationView.updateAppearAnimationAlpha();
        activatableNotificationView.updateAppearRect(clipSide, activatableNotificationView.getWidth(), activatableNotificationView.getActualHeight());
        activatableNotificationView.invalidate();
    }
}
