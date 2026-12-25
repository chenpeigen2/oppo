package com.oplus.systemui.keyguard.clockstyle;

import com.android.systemui.scrim.ScrimView;
import com.android.systemui.statusbar.phone.ScrimController;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardStyleClockControllerImpl$scrimBlurEnabledListener$1 implements ViewBlurProxy.BlurEnabledListener {
    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

    @Override // com.oplusos.systemui.common.blurability.ViewBlurProxy.BlurEnabledListener
    public final void onBlurEnabledChanged(ViewBlurProxy viewBlurProxy, boolean z) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
        if (z && (viewBlurProxy.getView() instanceof ScrimView) && Intrinsics.areEqual(viewBlurProxy.getBlurType(), ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE)) {
            ScrimController scrimController = (ScrimController) keyguardStyleClockControllerImpl.scrimController.get();
            if (viewBlurProxy.getView() == scrimController.getScrimBehind() || viewBlurProxy.getView() == scrimController.getScrimInFront() || viewBlurProxy.getView() == scrimController.getNotificationsScrim()) {
                keyguardStyleClockControllerImpl.oneShotWallpaperLayerCapture.stopCapture("shadeBlurEnabled");
            }
        }
    }
}
