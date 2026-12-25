package com.android.systemui;

import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SwipeHelper$$ExternalSyntheticLambda1 implements PhysicsAnimator.EndListener {
    public /* synthetic */ NotificationSwipeHelper f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ float f$3;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.EndListener
    public final void onAnimationEnd(Object obj, FloatPropertyCompat floatPropertyCompat, boolean z, boolean z2, float f, float f2, boolean z3) {
        NotificationSwipeHelper notificationSwipeHelper = this.f$0;
        View view = this.f$1;
        boolean z4 = this.f$2;
        float f3 = this.f$3;
        notificationSwipeHelper.mSnappingChild = false;
        notificationSwipeHelper.mSnapBackDirection = 0.0f;
        if (!z2) {
            notificationSwipeHelper.updateSwipeProgressFromOffset(view, notificationSwipeHelper.getTranslation(view), z4);
            if (notificationSwipeHelper.getSwipedView() == view) {
                notificationSwipeHelper.resetSwipeStates(false);
            }
            if (notificationSwipeHelper.getSwipeHelperEx().isNeedResetTouchedView(view, notificationSwipeHelper.mTouchedView, notificationSwipeHelper.mIsSwiping)) {
                notificationSwipeHelper.mTouchedView = null;
            }
        }
        notificationSwipeHelper.onChildSnappedBack(f3, view);
    }
}
