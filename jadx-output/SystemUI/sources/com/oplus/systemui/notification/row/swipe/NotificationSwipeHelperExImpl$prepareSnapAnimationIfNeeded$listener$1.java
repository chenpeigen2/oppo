package com.oplus.systemui.notification.row.swipe;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationSwipeHelperExImpl$prepareSnapAnimationIfNeeded$listener$1 implements PhysicsAnimator.EndListener {
    public /* synthetic */ ExpandableNotificationRow $view;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
    public final void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2, boolean z3) {
        ExpandableNotificationRow expandableNotificationRow = this.$view;
        if (expandableNotificationRow.isHeadsUpState() && expandableNotificationRow.mPinnedStatus.isPinned()) {
            expandableNotificationRow.mRowEx.setBoostFrameRate(false);
        }
    }
}
