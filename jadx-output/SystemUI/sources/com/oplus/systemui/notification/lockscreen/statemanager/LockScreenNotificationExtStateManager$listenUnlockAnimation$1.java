package com.oplus.systemui.notification.lockscreen.statemanager;

import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.seedling.LockScreenSeedingInteractor;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockScreenNotificationExtStateManager$listenUnlockAnimation$1 implements KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener {
    public /* synthetic */ LockScreenNotificationExtStateManager this$0;

    @Override // com.android.systemui.keyguard.KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener
    public final void onUnlockAnimationStarted(boolean z, boolean z2) {
        FocusCard focusCard;
        String key;
        LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(lockScreenNotificationExtStateManager.getExtState(), "[onUnlockAnimationStarted]:", "LockScreenExtStateController-->", "SystemUi--Notification");
        }
        if (lockScreenNotificationExtStateManager.getExtState() != 2 || (focusCard = ((ImmersiveCardControl) lockScreenNotificationExtStateManager.immersiveCardControl.get()).getFocusCard()) == null || (key = focusCard.getKey()) == null) {
            return;
        }
        ((LockScreenSeedingInteractor) lockScreenNotificationExtStateManager.lockScreenSeedingInteractor.get()).notifyUnlockAnimationStarted(key);
        lockScreenNotificationExtStateManager.focusCardKey = key;
    }
}
