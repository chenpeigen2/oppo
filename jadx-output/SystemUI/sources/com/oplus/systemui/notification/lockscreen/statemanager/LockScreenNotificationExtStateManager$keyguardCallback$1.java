package com.oplus.systemui.notification.lockscreen.statemanager;

import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.statusbar.util.KeyguardNotificationUploadUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockScreenNotificationExtStateManager$keyguardCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ LockScreenNotificationExtStateManager this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) lockScreenNotificationExtStateManager.keyguardStateController.get())).mShowing;
        boolean z2 = ((KeyguardStateControllerImpl) ((KeyguardStateController) lockScreenNotificationExtStateManager.keyguardStateController.get())).mOccluded;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("LockScreenExtStateController-->", "SystemUi--Notification", TextFieldImplKt$$ExternalSyntheticOutline0.m("[onKeyguardShowingChanged] ", ",isOccluded ", ", lastOccluded ", z, z2), lockScreenNotificationExtStateManager.lastKeyguardOccluded);
        }
        if (!z2 && lockScreenNotificationExtStateManager.lastKeyguardOccluded) {
            lockScreenNotificationExtStateManager.updateKeyguardFpSuppressionState();
        }
        lockScreenNotificationExtStateManager.lastKeyguardOccluded = z2;
        if (!z) {
            KeyguardNotificationUploadUtil.Companion.getInstance().uploadData(((NotificationStackScrollLayoutController) lockScreenNotificationExtStateManager.nsslController.get()).getView().getContext());
        }
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) lockScreenNotificationExtStateManager.keyguardStateController.get())).mShowing || lockScreenNotificationExtStateManager.statusBarStateController.getState() != 0) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "LockScreenExtStateController-->[onKeyguardShowingChanged]: handleExitKeyguard");
        }
        LockScreenNotificationExtStateManager.access$handleExitKeyguard(lockScreenNotificationExtStateManager);
    }
}
