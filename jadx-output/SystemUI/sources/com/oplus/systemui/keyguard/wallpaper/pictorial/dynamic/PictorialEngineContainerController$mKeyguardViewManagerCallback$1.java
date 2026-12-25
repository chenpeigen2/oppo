package com.oplus.systemui.keyguard.wallpaper.pictorial.dynamic;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PictorialEngineContainerController$mKeyguardViewManagerCallback$1 implements StatusBarKeyguardViewManager.KeyguardViewManagerCallback {
    public /* synthetic */ PictorialEngineContainerController this$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager.KeyguardViewManagerCallback
    public final void onQSExpansionChanged(float f) {
        boolean z = false;
        boolean z2 = f > 0.0f;
        if (this.this$0.mIsQsExpanded == z2 || ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).getScreenState() != 2 || this.this$0.getMUpdateMonitor().mGoingToSleep) {
            return;
        }
        this.this$0.mIsQsExpanded = z2;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onQsExpansionChanged: expand = ", "PictorialEngineContainerController", z2);
        PictorialEngineContainerController pictorialEngineContainerController = this.this$0;
        boolean z3 = pictorialEngineContainerController.mIsQsExpanded;
        if (z3 || pictorialEngineContainerController.mStatusBarState == 1) {
            pictorialEngineContainerController.setVisibility((z3 || pictorialEngineContainerController.mBouncerShow) ? 8 : 0);
            this.this$0.showOrHideOplusKeyguard();
            PictorialEngineContainerController pictorialEngineContainerController2 = this.this$0;
            if (!pictorialEngineContainerController2.mIsQsExpanded && !pictorialEngineContainerController2.mBouncerShow) {
                z = true;
            }
            pictorialEngineContainerController2.onVisibilityChange(z);
        }
    }
}
