package com.android.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import com.android.app.animation.Interpolators;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationStackRebindingHiderImpl implements NotificationStackRebindingHider {
    private final Lazy nsslController;

    public NotificationStackRebindingHiderImpl(Lazy lazy) {
        this.nsslController = lazy;
    }

    public final void setVisible(boolean z, boolean z2) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) this.nsslController.get();
        ObjectAnimator objectAnimator = notificationStackScrollLayoutController.mRebindAlphaAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        if (!z2) {
            NotificationStackScrollLayoutController.HIDE_DURING_REBINDING_PROPERTY.set(notificationStackScrollLayoutController, Float.valueOf(f));
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(notificationStackScrollLayoutController, NotificationStackScrollLayoutController.HIDE_DURING_REBINDING_PROPERTY, f);
        objectAnimatorOfFloat.setInterpolator(Interpolators.STANDARD);
        objectAnimatorOfFloat.setDuration(360L);
        notificationStackScrollLayoutController.mRebindAlphaAnimator = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }
}
