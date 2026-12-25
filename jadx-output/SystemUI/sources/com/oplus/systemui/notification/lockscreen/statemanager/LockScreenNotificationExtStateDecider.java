package com.oplus.systemui.notification.lockscreen.statemanager;

import android.os.Bundle;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.statusbar.notification.helper.NotificationKeyguardHelper;
import dagger.Lazy;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockScreenNotificationExtStateDecider {
    public static final Companion Companion = new Companion();
    private final Lazy extStateSkipStrategy;
    private final Lazy lockScreenExtStateController;
    private final Lazy notificationKeyguardHelper;
    private final Lazy nsslController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public LockScreenNotificationExtStateDecider(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.lockScreenExtStateController = lazy;
        this.nsslController = lazy2;
        this.notificationKeyguardHelper = lazy3;
        this.extStateSkipStrategy = lazy4;
    }

    private final boolean getEnableLockScreenNotificationSinking() {
        return ((NotificationKeyguardHelper) this.notificationKeyguardHelper.get()).mLockScreenNotificationEnableSinkingObserver.getLockScreenNotificationEnableSinking();
    }

    private final boolean getHasNotificationStacked() {
        return ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getHasNotificationStacked();
    }

    private final String getImmersiveCardKey() {
        Bundle extra = ((ILockScreenExtStateController.ExtStateEvent) ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getExtStateEvent().getValue()).getExtra();
        if (extra != null) {
            return ILockScreenExtStateController.ExtStateEvent.Companion.getImmersiveKey(extra);
        }
        return null;
    }

    public final Integer onCapsuleSlideToUp() {
        if (!((ILockScreenExtStateController) this.lockScreenExtStateController.get()).isImmersiveState()) {
            return ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getDefaultExtState() == 3 ? 3 : 0;
        }
        if (getImmersiveCardKey() != null) {
            return Integer.valueOf(slideToUpFromImmersive());
        }
        return null;
    }

    public final int onNsslSlideToDown(int i) {
        if (i != 0 || !((NotificationKeyguardHelper) this.notificationKeyguardHelper.get()).mLockScreenNotificationEnableSinkingObserver.getLockScreenNotificationEnableSinking()) {
            return 1;
        }
        if (((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getHasNotificationStacked()) {
            return ((LockScreenExtStateSkipStrategy) this.extStateSkipStrategy.get()).shouldSkipTargetStateToNext(3) ? 1 : 3;
        }
        Iterator<ExpandableView> it = ((NotificationStackScrollLayoutController) this.nsslController.get()).getView().getVisibleChildren().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if ((it.next() instanceof ExpandableNotificationRow) && (i2 = i2 + 1) > 1) {
                return 3;
            }
        }
        return 1;
    }

    public final Integer onNsslSlideToUp(int i) {
        if (i == 0) {
            return getHasNotificationStacked() ? 10 : null;
        }
        if (i == 1) {
            return Integer.valueOf(getEnableLockScreenNotificationSinking() ? 3 : 0);
        }
        if (i == 2) {
            if (getImmersiveCardKey() != null) {
                return Integer.valueOf(slideToUpFromImmersive());
            }
            return null;
        }
        if (i == 3 && getHasNotificationStacked()) {
            return Integer.valueOf(((LockScreenExtStateSkipStrategy) this.extStateSkipStrategy.get()).shouldSkipTargetStateToNext(0) ? 10 : 0);
        }
        return null;
    }

    public final int slideToUpFromImmersive() {
        int lastExtState = ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getLastExtState();
        ILockScreenExtStateController.Companion.getClass();
        return lastExtState == 1 ? ((ILockScreenExtStateController) this.lockScreenExtStateController.get()).getDefaultExtState() == 3 ? 3 : 0 : lastExtState;
    }
}
