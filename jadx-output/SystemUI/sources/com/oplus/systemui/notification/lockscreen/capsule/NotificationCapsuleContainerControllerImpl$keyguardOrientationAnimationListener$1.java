package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationCapsuleContainerControllerImpl$keyguardOrientationAnimationListener$1 implements OplusKeyguardOrientationManager.OrientationAnimationListener {
    public /* synthetic */ NotificationCapsuleContainerControllerImpl this$0;

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationCancel() {
        this.this$0.orientationAlpha.setValue(Float.valueOf(1.0f));
        NotificationCapsuleContainerControllerImpl.Companion.access$traceAlphaChange(NotificationCapsuleContainerControllerImpl.Companion, "orientAnimationAlpha:cancel", 1.0f);
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationEnd() {
        this.this$0.orientationAlpha.setValue(Float.valueOf(1.0f));
        NotificationCapsuleContainerControllerImpl.Companion.access$traceAlphaChange(NotificationCapsuleContainerControllerImpl.Companion, "orientAnimationAlpha:end", 1.0f);
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onAppearAnimationProgress(float f) {
        this.this$0.orientationAlpha.setValue(Float.valueOf(f));
        NotificationCapsuleContainerControllerImpl.Companion.access$traceAlphaChange(NotificationCapsuleContainerControllerImpl.Companion, "orientAnimationAlpha:progress", f);
    }

    @Override // com.oplus.systemui.common.manager.OplusKeyguardOrientationManager.OrientationAnimationListener
    public final void onOrientationChangedStart(int i) {
        this.this$0.orientationAlpha.setValue(Float.valueOf(0.0f));
        NotificationCapsuleContainerControllerImpl.Companion.access$traceAlphaChange(NotificationCapsuleContainerControllerImpl.Companion, "orientAnimationAlpha:start:", 0.0f);
    }
}
