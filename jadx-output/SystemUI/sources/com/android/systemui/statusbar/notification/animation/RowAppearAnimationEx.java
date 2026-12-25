package com.android.systemui.statusbar.notification.animation;

import android.animation.ValueAnimator;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface RowAppearAnimationEx extends NotificationEx {
    void doAppearAnimation(boolean z, boolean z2, float f, ExpandableView expandableView);

    void doAppearBoost(ActivatableNotificationView activatableNotificationView, ValueAnimator valueAnimator, boolean z, boolean z2);

    void resetAppearAnimation(ExpandableView expandableView);

    void tryOverlayInterpolatorForAppearAnimation(boolean z, AnimationProperties animationProperties);
}
