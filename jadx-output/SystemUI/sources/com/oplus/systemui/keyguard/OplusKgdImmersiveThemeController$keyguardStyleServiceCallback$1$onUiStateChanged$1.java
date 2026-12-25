package com.oplus.systemui.keyguard;

import com.oplus.systemui.aod.display.SmoothTransitionController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdImmersiveThemeController$keyguardStyleServiceCallback$1$onUiStateChanged$1 implements Runnable {
    public /* synthetic */ SmoothTransitionController.SmoothTransitionUiState $uiState;
    public /* synthetic */ OplusKgdImmersiveThemeController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (SmoothTransitionController.Companion.isPanoramicAodEnable(this.this$0.context)) {
            this.this$0.isPanoramicAodState = this.$uiState == SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD;
        }
    }
}
