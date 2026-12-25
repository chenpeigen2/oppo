package com.oplus.systemui.notification.lockscreen.statemanager;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.notification.stack.NotificationStackScrollLayoutExtImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockScreenNotificationRectManager$requestHeight$2 implements Runnable {
    public /* synthetic */ int $newExpectedHeight;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockScreenNotificationRectManager this$0;

    public /* synthetic */ LockScreenNotificationRectManager$requestHeight$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LockScreenNotificationRectManager lockScreenNotificationRectManager = this.this$0;
                lockScreenNotificationRectManager.rectMayChangeNextFrame = false;
                ((NotificationStackScrollLayout) lockScreenNotificationRectManager.nssl.get()).mAnimateNextTopPaddingChange = true;
                NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) this.this$0.npvc.get();
                notificationPanelViewController.mExt.onNotificationExpectedHeightChanged(this.$newExpectedHeight);
                notificationPanelViewController.positionClockAndNotifications(true);
                LockScreenNotificationRectManager lockScreenNotificationRectManager2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(((NotificationPanelViewController) lockScreenNotificationRectManager2.npvc.get()).getExt().getKeyguardNotificationBottomPadding(), "LockScreenNotificationRectManager-->", "SystemUi--Notification", KeyboardBacklightDialog$RootProperties$$ExternalSyntheticOutline0.m(((NotificationStackScrollLayoutExtImpl) ((NotificationStackScrollLayoutExt) lockScreenNotificationRectManager2.nsslExt.get())).getLockscreenNotificationDisplayHeight(false), ((AmbientState) lockScreenNotificationRectManager2.ambientState.get()).getTopPadding(), "[requestHeight]result in next frame: newDisplayHeight=", ",ambientState.get().topPadding=", ",keyguardNotificationBottomPadding="));
                }
                this.this$0.expectedHeight = this.$newExpectedHeight;
                break;
            default:
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "LockScreenNotificationRectManager", TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$newExpectedHeight, this.this$0.nextRequestedBasedHighFingerprintIconTop, "[updateCurrHighFingerprintIconTop] requestChildrenUpdateWithAnimation, last=", ", new="), null, 8);
                NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController) this.this$0.nsslc.get()).mView;
                if (notificationStackScrollLayout.mIsExpanded && notificationStackScrollLayout.mAnimationsEnabled) {
                    notificationStackScrollLayout.mEverythingNeedsAnimation = true;
                    notificationStackScrollLayout.mNeedsAnimation = true;
                    notificationStackScrollLayout.requestChildrenUpdate$1();
                }
                ((NotificationStackScrollLayout) this.this$0.nssl.get()).requestChildrenUpdate$1();
                break;
        }
    }
}
