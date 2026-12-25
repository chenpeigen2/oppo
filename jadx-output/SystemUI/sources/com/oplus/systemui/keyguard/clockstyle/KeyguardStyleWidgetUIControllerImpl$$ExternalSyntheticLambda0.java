package com.oplus.systemui.keyguard.clockstyle;

import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class KeyguardStyleWidgetUIControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardStyleWidgetUIControllerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        final KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = this.f$0;
        return new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl$smoothTransitionCallback$2$1
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                int iOrdinal = smoothTransitionUiState.ordinal();
                if (iOrdinal == 2 || iOrdinal == 5) {
                    keyguardStyleWidgetUIControllerImpl.setKeyguardStyleWidgetAlpha(1.0f);
                    return;
                }
                KgdLogUtil.w("KeyguardStyleWidgetUIControllerImpl", "not support state=" + smoothTransitionUiState);
            }
        };
    }
}
