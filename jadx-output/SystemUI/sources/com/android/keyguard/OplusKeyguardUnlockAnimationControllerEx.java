package com.android.keyguard;

import android.content.Context;
import android.view.SyncRtSurfaceTransactionApplier;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardUnlockAnimationControllerEx {
    public static final Companion Companion = new Companion();
    private Runnable surfaceBehindEntryAnimationEndRunnable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void afterSkipUnlockAnimation(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
    }

    public Runnable getSurfaceBehindEntryAnimationEndRunnable() {
        return this.surfaceBehindEntryAnimationEndRunnable;
    }

    public void handleAnimForNonApps(AnimatedSurface[] animatedSurfaceArr, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier) {
    }

    public void initAnimRuleWhenskipUnlockAnimation(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
    }

    public boolean isPanoramicAodInShowWhenFpUnlock() {
        return false;
    }

    public boolean isSimPinLocked(Context context) {
        return false;
    }

    public boolean isUnlockToLauncher() {
        return false;
    }

    public void onSurfaceBehindEntryAnimationEnd() {
    }

    public void onSurfaceBehindEntryAnimationStart(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
    }

    public void onUnlockAnimationFinished(NotificationPanelViewController notificationPanelViewController) {
    }

    public void onUnlockAnimationStarted(NotificationPanelViewController notificationPanelViewController) {
    }

    @Deprecated
    public void onUnlockAnimationStartedOld(NotificationPanelViewController notificationPanelViewController) {
    }

    public void recordUnlockSwipeVelocity(float f) {
    }

    public void reloadSimPinLockedDelay() {
    }

    public boolean setOplusSurfaceBehindAppearAmount(float f, float f2, boolean z, KeyguardUnlockAnimationController keyguardUnlockAnimationController, AnimatedSurface[] animatedSurfaceArr, AnimatedSurface[] animatedSurfaceArr2) {
        return false;
    }

    public void setSurfaceBehindEntryAnimationEndRunnable(Runnable runnable) {
        this.surfaceBehindEntryAnimationEndRunnable = runnable;
    }

    public boolean skipUnlockAnimation(Context context, BiometricUnlockController biometricUnlockController) {
        return biometricUnlockController.isWakeAndUnlock();
    }

    public void surfaceBehindEntryAnimatorStartInit(KeyguardUnlockAnimationController keyguardUnlockAnimationController) {
    }

    public void tryToDisableHighLightControl(float f) {
    }

    public boolean unLockToScreenOffAndMaskShow() {
        return false;
    }
}
