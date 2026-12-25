package com.android.systemui;

import android.util.ArrayMap;
import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SwipeHelper$$ExternalSyntheticLambda0 implements PhysicsAnimator.UpdateListener {
    public /* synthetic */ NotificationSwipeHelper f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ float f$2;

    @Override // com.android.wm.shell.shared.animation.PhysicsAnimator.UpdateListener
    public final void onAnimationUpdateForProperty(Object obj, ArrayMap arrayMap) {
        NotificationSwipeHelper notificationSwipeHelper = this.f$0;
        boolean z = this.f$1;
        float f = this.f$2;
        View view = (View) obj;
        float translation = notificationSwipeHelper.getTranslation(view);
        notificationSwipeHelper.updateSwipeProgressFromOffset(view, translation, z);
        float f2 = notificationSwipeHelper.mSnapBackDirection;
        if ((f2 <= 0.0f || translation >= f) && (f2 >= 0.0f || translation <= f)) {
            return;
        }
        ((SwipeHelper) notificationSwipeHelper).mCallback.onChildSnapBackOvershoots();
        notificationSwipeHelper.mSnapBackDirection = 0.0f;
    }
}
