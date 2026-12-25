package com.oplus.systemui.notification.mediapanel.aon;

import com.oplusos.systemui.aod.mediapanel.AodMediaController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonController$gotoExpandedAction$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodMediaAonController this$0;

    public /* synthetic */ AodMediaAonController$gotoExpandedAction$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AodMediaController aodMediaController;
        AodMediaController aodMediaController2;
        AodMediaController aodMediaController3;
        AodMediaController aodMediaController4;
        switch (this.$r8$classId) {
            case 0:
                if ((this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 1) {
                    this.this$0.aonFaceGazeController.stopAon(this.this$0.aonFaceGazeCallback, "AodMediaPanel_gotoExpanded");
                    AodMediaController aodMediaController5 = this.this$0.aodMediaController;
                    if (aodMediaController5 != null) {
                        aodMediaController5.setMediaPanelExpandedState(1, "AodMediaPanel_gotoExpanded");
                        break;
                    }
                }
                break;
            case 1:
                if ((this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 1 && (aodMediaController = this.this$0.aodMediaController) != null) {
                    aodMediaController.cancelCapsuleProgressAnim("AodMediaAonControllercapsuleProgressCancel");
                    break;
                }
                break;
            case 2:
                if ((this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 1 && (aodMediaController2 = this.this$0.aodMediaController) != null) {
                    aodMediaController2.startCapsuleProgressAnim(1200L, this.this$0.gotoExpandedAction, "AodMediaAonControllercapsuleProgressStart");
                    break;
                }
                break;
            case 3:
                if ((this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 1 && (aodMediaController3 = this.this$0.aodMediaController) != null) {
                    aodMediaController3.updateAodMediaMode(1, "lightsOnTimeoutAction");
                    aodMediaController3.updateAonModeOrState();
                    break;
                }
                break;
            case 4:
                if ((this.this$0.curModeAndState.get() & 12) == 12) {
                    this.this$0.aonSmartAodHEController.stopAon(this.this$0.aonSmartAodHECallback, "AodMediaPanel_openAodLightsOn");
                    AodMediaController aodMediaController6 = this.this$0.aodMediaController;
                    if (aodMediaController6 != null) {
                        aodMediaController6.updateAodMediaMode(2, "openAodLightsOnAction");
                    }
                    this.this$0.mainHandler.postDelayed(this.this$0.requestApplyModeOrStateAction, 1500L);
                    break;
                }
                break;
            case 5:
                if (this.this$0.isAonEnable() && (this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 3) {
                    this.this$0.stopAon("AodMediaPanel_rebootSmartHE", false);
                    if (this.this$0.isAonEnable() && (aodMediaController4 = this.this$0.aodMediaController) != null) {
                        AodMediaAonController aodMediaAonController = this.this$0;
                        aodMediaController4.requestWakeLockInMode();
                        aodMediaAonController.aonSmartAodHEController.startAon(aodMediaAonController.aonSmartAodHECallback, 100L, "AodMediaPanel_rebootSmartHE");
                        break;
                    }
                }
                break;
            case 6:
                AodMediaController aodMediaController7 = this.this$0.aodMediaController;
                if (aodMediaController7 != null) {
                    aodMediaController7.updateAonModeOrState();
                    break;
                }
                break;
            default:
                if ((this.this$0.curModeAndState.get() & 12) == 8 && (this.this$0.curModeAndState.get() & 3) == 3) {
                    this.this$0.aonSmartAodHEController.stopAon(this.this$0.aonSmartAodHECallback, "AodMediaPanel_smartHEExpandedTimeout");
                    AodMediaController aodMediaController8 = this.this$0.aodMediaController;
                    if (aodMediaController8 != null) {
                        aodMediaController8.setMediaPanelExpandedState(0, "AodMediaPanel_smartHEExpandedTimeout");
                        break;
                    }
                }
                break;
        }
    }
}
