package com.oplus.systemui.aod.display;

import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.BaseDisplayUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$displayStateListener$1 implements BaseDisplayUtil.OplusDisplayStateListener {
    public /* synthetic */ SmoothTransitionController this$0;

    @Override // com.oplus.systemui.aod.display.BaseDisplayUtil.OplusDisplayStateListener
    public final void onDisplayChanged(int i) {
        SmoothTransitionController smoothTransitionController = this.this$0;
        if (smoothTransitionController.displayState != i) {
            SmoothTransitionController.access$updateCurrentAODType(smoothTransitionController);
            SmoothTransitionController smoothTransitionController2 = this.this$0;
            smoothTransitionController2.displayState = i;
            if (i == 1) {
                if (!smoothTransitionController2.getAodDisplayUtil().isInPanoramicOffWhileDreamingAnimProcess()) {
                    this.this$0.updatePanoramicAodUiState(false);
                }
                SmoothTransitionController.access$notifyPanoramicAodStateToVRR(this.this$0, false, true);
            } else {
                if (!AodData.getInstance(smoothTransitionController2.getMContext()).mAodIsInShow) {
                    this.this$0.updatePanoramicAodUiState(false);
                    return;
                }
                if (i == 3 || i == 4) {
                    SmoothTransitionController.access$notifyPanoramicAodStateToVRR(this.this$0, true, false);
                }
                this.this$0.updatePanoramicAodUiState(true);
            }
        }
    }
}
