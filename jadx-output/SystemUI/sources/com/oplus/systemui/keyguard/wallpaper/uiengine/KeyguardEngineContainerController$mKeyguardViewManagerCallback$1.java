package com.oplus.systemui.keyguard.wallpaper.uiengine;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardEngineContainerController$mKeyguardViewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ KeyguardEngineContainerController this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        boolean z = false;
        boolean z2 = f > 0.0f;
        KeyguardEngineContainerController keyguardEngineContainerController = this.this$0;
        boolean z3 = keyguardEngineContainerController.mIsQsExpanded != z2;
        keyguardEngineContainerController.mIsQsExpanded = z2;
        if (z3 && ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() == 2 && !this.this$0.getMUpdateMonitor().mGoingToSleep) {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onQsExpansionChanged: expand = ", "KeyguardEngineContainer", z2);
            KeyguardEngineContainerController keyguardEngineContainerController2 = this.this$0;
            boolean z4 = keyguardEngineContainerController2.mIsQsExpanded;
            if (z4 || keyguardEngineContainerController2.mStatusBarState == 1) {
                if (!z4 && !keyguardEngineContainerController2.mBouncerShow) {
                    z = true;
                }
                KeyguardEngineContainerController.access$updateVisibilityState(keyguardEngineContainerController2, z);
            }
        }
    }
}
