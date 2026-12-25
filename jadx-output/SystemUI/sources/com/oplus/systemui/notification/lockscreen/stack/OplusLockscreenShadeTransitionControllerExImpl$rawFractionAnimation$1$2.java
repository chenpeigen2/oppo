package com.oplus.systemui.notification.lockscreen.stack;

import com.android.systemui.keyguard.IKeyguardTipsViewController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationSwipeHelper;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl;
import com.oplus.systemui.statusbar.notification.helper.OsenseHelperImpl$requestSystemUiSwipeBoost$1;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockscreenShadeTransitionControllerExImpl$rawFractionAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OplusLockscreenShadeTransitionControllerExImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        NotificationStackScrollLayout view;
        NotificationStackScrollLayout view2;
        NotificationListContainer notificationListContainer;
        OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl = this.this$0;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusLockscreenShadeTransitionControllerExImpl", "fractionAnimation onAnimationEnd, value=" + f + ", currentState=" + oplusLockscreenShadeTransitionControllerExImpl.getCurrentState(), null, 8);
        boolean z2 = oplusLockscreenShadeTransitionControllerExImpl.getCurrentState() == 2 && f == 0.0f;
        oplusLockscreenShadeTransitionControllerExImpl.setNotificationDragAmount(0.0f);
        oplusLockscreenShadeTransitionControllerExImpl.setRawFraction(f);
        if (oplusLockscreenShadeTransitionControllerExImpl.getCurrentState() == 1 && f == 1.0f) {
            oplusLockscreenShadeTransitionControllerExImpl.statusBarStateController.setState(2);
        } else if (oplusLockscreenShadeTransitionControllerExImpl.getCurrentState() == 2 && f == 0.0f) {
            oplusLockscreenShadeTransitionControllerExImpl.holdLockscreenShadeExpansion = true;
            oplusLockscreenShadeTransitionControllerExImpl.statusBarStateController.setState(1);
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = oplusLockscreenShadeTransitionControllerExImpl.nsslController;
            if (notificationStackScrollLayoutController == null || (view = notificationStackScrollLayoutController.getView()) == null) {
                oplusLockscreenShadeTransitionControllerExImpl.holdLockscreenShadeExpansion = false;
            } else {
                OplusLockscreenShadeTransitionControllerExImpl.AnonymousClass3 anonymousClass3 = new OplusLockscreenShadeTransitionControllerExImpl.AnonymousClass3(1);
                anonymousClass3.this$0 = oplusLockscreenShadeTransitionControllerExImpl;
                VarHandle.storeStoreFence();
                view.post(anonymousClass3);
            }
        }
        ((IKeyguardTipsViewController) oplusLockscreenShadeTransitionControllerExImpl.oplusKeyguardTipsViewController.get()).onStatusBarStateAnimtionStart(f == 1.0f);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = oplusLockscreenShadeTransitionControllerExImpl.nsslController;
        Object swipeActionHelper = (notificationStackScrollLayoutController2 == null || (notificationListContainer = notificationStackScrollLayoutController2.getNotificationListContainer()) == null) ? null : notificationListContainer.getSwipeActionHelper();
        NotificationSwipeHelper notificationSwipeHelper = swipeActionHelper instanceof NotificationSwipeHelper ? (NotificationSwipeHelper) swipeActionHelper : null;
        if (notificationSwipeHelper != null) {
            notificationSwipeHelper.resetExposedMenuView(false, true);
        }
        if (z2) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController3 = oplusLockscreenShadeTransitionControllerExImpl.nsslController;
            if (notificationStackScrollLayoutController3 != null && (view2 = notificationStackScrollLayoutController3.getView()) != null) {
                view2.requestChildrenUpdate$1();
            }
        } else {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController4 = oplusLockscreenShadeTransitionControllerExImpl.nsslController;
            if (notificationStackScrollLayoutController4 != null) {
                NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController4.mView;
                if (notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAnimationsEnabled) {
                    notificationStackScrollLayout.mEverythingNeedsAnimation = true;
                    notificationStackScrollLayout.mNeedsAnimation = true;
                    notificationStackScrollLayout.requestChildrenUpdate$1();
                }
            }
        }
        NotificationPanelViewController notificationPanelViewController = oplusLockscreenShadeTransitionControllerExImpl.notificationPanelViewController;
        if (notificationPanelViewController != null) {
            notificationPanelViewController.requestScrollerTopPaddingUpdate();
        }
        if (oplusLockscreenShadeTransitionControllerExImpl.isLowEndDevice()) {
            OsenseHelperImpl osenseHelperImpl = (OsenseHelperImpl) oplusLockscreenShadeTransitionControllerExImpl.getOsenseHelper();
            osenseHelperImpl.getClass();
            OsenseHelperImpl$requestSystemUiSwipeBoost$1 osenseHelperImpl$requestSystemUiSwipeBoost$1 = new OsenseHelperImpl$requestSystemUiSwipeBoost$1();
            osenseHelperImpl$requestSystemUiSwipeBoost$1.$enable = false;
            osenseHelperImpl$requestSystemUiSwipeBoost$1.$timeout = 3000;
            osenseHelperImpl$requestSystemUiSwipeBoost$1.this$0 = osenseHelperImpl;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnWorkThread(osenseHelperImpl$requestSystemUiSwipeBoost$1);
        }
        OplusLockscreenShadeTransitionControllerExImpl.access$runAnimationFinishedRunnables(oplusLockscreenShadeTransitionControllerExImpl);
    }
}
