package com.oplus.systemui.keyguard.watcher;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdImmersiveController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardDismissAnimationFinished() {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onKeyguardDismissAnimationFinished delayHideSurface:", "OplusKgdImmersiveController", oplusKgdImmersiveController.delayHideSurface);
        if (oplusKgdImmersiveController.delayHideSurface) {
            if (OplusKgdImmersiveController.access$shouldDelayHideSurface(oplusKgdImmersiveController)) {
                oplusKgdImmersiveController.setImmersiveWallpaperState(0);
                oplusKgdImmersiveController.immersiveAnimateTo(oplusKgdImmersiveController.surfaceAlpha, 0.0f, false);
            }
            oplusKgdImmersiveController.delayHideSurface = false;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardGoingAway() {
        this.this$0.clearPendingMusicScreenOffEnter(true);
        if (this.this$0.isImmersiveWallpaperState >= 3) {
            if (((Boolean) ((OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get()).isLockScreenWallpaperEnableFlow().getValue()).booleanValue() || !OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncherByRemoteTarget(((KeyguardUnlockAnimationController) this.this$0.keyguardUnlockAnimationController.get()).getSurfacesBehind())) {
                KgdLogUtil.i("OplusKgdImmersiveController", "onKeyguardGoingAway delayHideSurface");
                this.this$0.delayHideSurface = true;
                return;
            }
            KgdLogUtil.i("OplusKgdImmersiveController", "onKeyguardGoingAway");
            boolean z = AodData.getInstance(this.this$0.context).getAodType() == 2;
            boolean z2 = AODDisplayUtil.getInstance(this.this$0.context).getDeviceDisplayState() == 1;
            if (!KeyguardRapidUnlockUtils.Companion.getInstance().hasResume || ((z && !z2) || this.this$0.lastUiState == SmoothTransitionController.SmoothTransitionUiState.KEYGUARD)) {
                this.this$0.setImmersiveWallpaperState(0);
                OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                oplusKgdImmersiveController.immersiveAnimateTo(oplusKgdImmersiveController.surfaceAlpha, 0.0f, false);
                this.this$0.delayHideSurface = false;
                return;
            }
            KgdLogUtil.i("OplusKgdImmersiveController", "onKeyguardGoingAway rapid unlock, safeReleaseActiveImmersiveSurface directly");
            this.this$0.getImmersiveAlphaAnimation().cancel();
            this.this$0.setImmersiveWallpaperState(0);
            if (this.this$0.immersiveRenderMode == OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW) {
                this.this$0.getMusicArtHostContainer().setVisibility(8);
            }
            this.this$0.safeReleaseActiveImmersiveSurface();
            this.this$0.delayHideSurface = false;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        OlockStateUtil$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged visible=", " delayHideSurface:", "OplusKgdImmersiveController", z, oplusKgdImmersiveController.delayHideSurface);
        if (!z && oplusKgdImmersiveController.delayHideSurface) {
            if (OplusKgdImmersiveController.access$shouldDelayHideSurface(oplusKgdImmersiveController)) {
                oplusKgdImmersiveController.setImmersiveWallpaperState(0);
                oplusKgdImmersiveController.immersiveAnimateTo(oplusKgdImmersiveController.surfaceAlpha, 0.0f, false);
            }
            oplusKgdImmersiveController.delayHideSurface = false;
        }
        if (z) {
            oplusKgdImmersiveController.restoreImmersiveForKeyguardShow();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        OplusKgdImmersiveController$handler$1 oplusKgdImmersiveController$handler$1 = oplusKgdImmersiveController.handler;
        OplusKgdImmersiveController$checkIfSurfaceLeak$1 oplusKgdImmersiveController$checkIfSurfaceLeak$1 = new OplusKgdImmersiveController$checkIfSurfaceLeak$1(3);
        oplusKgdImmersiveController$checkIfSurfaceLeak$1.this$0 = oplusKgdImmersiveController;
        VarHandle.storeStoreFence();
        oplusKgdImmersiveController$handler$1.post(oplusKgdImmersiveController$checkIfSurfaceLeak$1);
    }
}
