package com.oplus.systemui.aod.display;

import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$updateInitialUiState$1 implements Runnable {
    public /* synthetic */ Object $client;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmoothTransitionController this$0;

    public /* synthetic */ SmoothTransitionController$updateInitialUiState$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OplusPowerBlockController powerBlockController;
        switch (this.$r8$classId) {
            case 0:
                ((SmoothTransitionClient) this.$client).onUiStateChanged(this.this$0.currentUiState.ordinal(), false);
                ((SmoothTransitionClient) this.$client).onAODUiStateChanged(this.this$0.panoramicAodUiState);
                ((SmoothTransitionClient) this.$client).updateAODType(this.this$0.aodTypeForClient.ordinal());
                if (this.this$0.currentUiState == SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD) {
                    ((SmoothTransitionClient) this.$client).requestUiDeBurnin(this.this$0.currentDeburninPostionY, 50);
                    break;
                }
                break;
            default:
                if (this.this$0.deferredWorkshopKeyguard && (powerBlockController = this.this$0.getPowerBlockController()) != null && !powerBlockController.mFpAuthInScreenOff) {
                    this.this$0.deferredWorkshopKeyguard = false;
                    if (this.this$0.currentUiState == SmoothTransitionController.SmoothTransitionUiState.WORKSHOP_AOD) {
                        SmoothTransitionController.Companion.getClass();
                        if (SmoothTransitionController.isScreenON && !SmoothTransitionController.isGoingToSleep) {
                            SmoothTransitionController.SmoothTransitionUiState powerOnUiState = this.this$0.getPowerOnUiState();
                            LogUtil.i$default(LogUtil.TAG_AOD, "SmoothTransitionController", "finish deferred workshop fingerprint state:" + powerOnUiState + ", reason:" + ((String) this.$client), null, 8);
                            this.this$0.updateCurrentUistateWorkThread(powerOnUiState, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
