package com.oplus.systemui.keyguard.ui.interactor;

import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKgdMaskInteractor$wakeUpObserver$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ OplusKgdMaskInteractor this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusKgdMaskInteractor oplusKgdMaskInteractor = this.this$0;
        if ((oplusKgdMaskInteractor.maskState == OplusKgdMaskInteractor.MaskState.PANORAMIC || oplusKgdMaskInteractor.maskState == OplusKgdMaskInteractor.MaskState.WORKSHOP_AOD) && SmoothTransitionController.Companion.getInstance(oplusKgdMaskInteractor.context).getUiState() == SmoothTransitionController.SmoothTransitionUiState.KEYGUARD) {
            oplusKgdMaskInteractor.updateMaskState(OplusKgdMaskInteractor.MaskState.KEYGUARD, "onFinishedWakingUp", true);
        }
    }
}
