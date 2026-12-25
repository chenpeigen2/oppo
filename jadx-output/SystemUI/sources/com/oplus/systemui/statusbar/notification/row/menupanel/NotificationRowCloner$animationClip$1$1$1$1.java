package com.oplus.systemui.statusbar.notification.row.menupanel;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationRowCloner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationRowCloner$animationClip$1$1$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ExpandableNotificationRow $originView;
    public /* synthetic */ RoundClipView $this_animationClip;
    public /* synthetic */ NotificationRowCloner this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        NotificationRowCloner notificationRowCloner = this.this$0;
        NotificationRowCloner.Companion companion = NotificationRowCloner.Companion;
        boolean zIsRtl = notificationRowCloner.isRtl();
        RoundClipView roundClipView = this.$this_animationClip;
        if (zIsRtl) {
            roundClipView.setClipLeftAmount((int) fFloatValue);
        } else {
            roundClipView.setClipRightAmount(this.$originView.getWidth() + ((int) fFloatValue));
        }
        this.$this_animationClip.invalidateOutline();
    }
}
