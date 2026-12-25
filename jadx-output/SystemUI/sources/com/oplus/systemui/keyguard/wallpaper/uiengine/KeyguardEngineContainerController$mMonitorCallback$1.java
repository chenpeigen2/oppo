package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardEngineContainerController$mMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardEngineContainerController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        keyguardEngineContainerController.mBouncerShow = z;
        if (z || keyguardEngineContainerController.mStatusBarState == 1) {
            KeyguardEngineContainerController.access$updateVisibilityState(keyguardEngineContainerController, (keyguardEngineContainerController.mIsQsExpanded || z) ? false : true);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        boolean z2 = z && ((KeyguardStateControllerImpl) keyguardEngineContainerController.getMKeyguardStateControllerImpl()).mShowing;
        if (keyguardEngineContainerController.mReloadOplusKeyguardLater) {
            KgdLogUtil.i("KeyguardEngineContainer", "onKeyguardVisibilityChanged mReloadOplusKeyguardLater");
            keyguardEngineContainerController.getMHandler().removeCallbacks(keyguardEngineContainerController.mReloadOplusKeyguardTask);
            keyguardEngineContainerController.getMHandler().postDelayed(keyguardEngineContainerController.mReloadOplusKeyguardTask, 100L);
        }
        KeyguardEngineContainerController.access$updateVisibilityState(keyguardEngineContainerController, z2);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onOSThemeChanged() {
        KgdLogUtil.i("KeyguardEngineContainer", "onOSThemeChanged");
        this.this$0.needReloadOplusKeyguard();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onResolutionChanged() {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        OlockStateUtil$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged onResolutionChanged isKeyguardVisible:", ", mReloadOplusKeyguardLater:", "KeyguardEngineContainer", keyguardEngineContainerController.getMUpdateMonitor().isKeyguardVisible$1(), keyguardEngineContainerController.mReloadOplusKeyguardLater);
        if (!keyguardEngineContainerController.getMUpdateMonitor().isKeyguardVisible$1()) {
            keyguardEngineContainerController.mReloadOplusKeyguardLater = true;
        } else {
            keyguardEngineContainerController.getMHandler().removeCallbacks(keyguardEngineContainerController.mReloadOplusKeyguardTask);
            keyguardEngineContainerController.getMHandler().postDelayed(keyguardEngineContainerController.mReloadOplusKeyguardTask, 100L);
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        this.this$0.reloadOplusKeyguard$1();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        keyguardEngineContainerController.mUserSwitching = false;
        keyguardEngineContainerController.showOrHideOplusKeyguard$1();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        keyguardEngineContainerController.mUserSwitching = true;
        keyguardEngineContainerController.needReloadOplusKeyguard();
    }
}
