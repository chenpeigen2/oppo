package com.oplus.systemui.notification.mediapanel.aon;

import android.os.Looper;
import androidx.car.app.model.Action;
import com.oplus.systemui.aon.IAonController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaAonController$aonFaceGazeCallback$1 implements IAonController.EventCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodMediaAonController this$0;

    public /* synthetic */ AodMediaAonController$aonFaceGazeCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onAONEvent(int i) {
        switch (this.$r8$classId) {
            case 0:
                AodMediaAonController aodMediaAonController = this.this$0;
                if (aodMediaAonController.oldFaceGazeEvent.get() != i) {
                    aodMediaAonController.oldFaceGazeEvent.set(i);
                    switch (i) {
                        case 65537:
                            if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.lightsOnTimeoutAction)) {
                                aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.lightsOnTimeoutAction);
                            }
                            if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressCancel)) {
                                aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.capsuleProgressCancel);
                            }
                            if ((aodMediaAonController.curModeAndState.get() & 12) == 8 && (aodMediaAonController.curModeAndState.get() & 3) == 1 && !aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressStart)) {
                                aodMediaAonController.mainHandler.post(aodMediaAonController.capsuleProgressStart);
                                break;
                            }
                            break;
                        case Action.TYPE_APP_ICON /* 65538 */:
                            if ((aodMediaAonController.curModeAndState.get() & 12) == 8 && (aodMediaAonController.curModeAndState.get() & 3) == 1) {
                                if (!aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressCancel)) {
                                    aodMediaAonController.mainHandler.postDelayed(aodMediaAonController.capsuleProgressCancel, 240L);
                                }
                                if (!aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.lightsOnTimeoutAction)) {
                                    aodMediaAonController.mainHandler.postDelayed(aodMediaAonController.lightsOnTimeoutAction, 5000L);
                                    break;
                                }
                            }
                            break;
                    }
                }
                break;
            default:
                AodMediaAonController aodMediaAonController2 = this.this$0;
                if (aodMediaAonController2.oldSmartAodHEEvent.get() != i) {
                    aodMediaAonController2.oldSmartAodHEEvent.set(i);
                    if (i == 393224) {
                        if ((aodMediaAonController2.curModeAndState.get() & 12) != 12) {
                            if ((aodMediaAonController2.curModeAndState.get() & 12) == 8 && (aodMediaAonController2.curModeAndState.get() & 3) == 3) {
                                if (aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.smartHEExpandedTimeoutAction)) {
                                    aodMediaAonController2.mainHandler.removeCallbacks(aodMediaAonController2.smartHEExpandedTimeoutAction);
                                }
                                aodMediaAonController2.mainHandler.postDelayed(aodMediaAonController2.smartHEExpandedTimeoutAction, aodMediaAonController2.aonHEExpandedTimeoutDuration);
                                if (!aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.rebootAonSmartHEAction)) {
                                    aodMediaAonController2.mainHandler.post(aodMediaAonController2.rebootAonSmartHEAction);
                                    break;
                                }
                            }
                        } else if (!aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.openAodLightsOnAction)) {
                            aodMediaAonController2.mainHandler.post(aodMediaAonController2.openAodLightsOnAction);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onClearDelay() {
        switch (this.$r8$classId) {
            case 0:
                onTryStop();
                break;
            default:
                onTryStop();
                break;
        }
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onStarting() {
        switch (this.$r8$classId) {
            case 0:
                AodMediaAonController aodMediaAonController = this.this$0;
                aodMediaAonController.oldFaceGazeEvent.set(0);
                aodMediaAonController.faceGazeStartTime.set(System.currentTimeMillis());
                break;
            default:
                AodMediaAonController aodMediaAonController2 = this.this$0;
                aodMediaAonController2.oldSmartAodHEEvent.set(0);
                aodMediaAonController2.smartAodHEStartTime.set(System.currentTimeMillis());
                break;
        }
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onStop() {
        switch (this.$r8$classId) {
            case 0:
                AodMediaAonController aodMediaAonController = this.this$0;
                aodMediaAonController.faceGazeStopTime.set(System.currentTimeMillis());
                long j = aodMediaAonController.faceGazeStopTime.get() - aodMediaAonController.faceGazeStartTime.get();
                if (j > 0) {
                    aodMediaAonController.faceGazeTotalDuration.set(aodMediaAonController.faceGazeTotalDuration.get() + j);
                    break;
                }
                break;
            default:
                long jCurrentTimeMillis = System.currentTimeMillis();
                AodMediaAonController aodMediaAonController2 = this.this$0;
                long j2 = jCurrentTimeMillis - aodMediaAonController2.smartAodHEStartTime.get();
                if (j2 > 0) {
                    aodMediaAonController2.smartAodHETotalDuration.set(aodMediaAonController2.smartAodHETotalDuration.get() + j2);
                    break;
                }
                break;
        }
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onTryStart() {
        switch (this.$r8$classId) {
            case 0:
                AodMediaAonController aodMediaAonController = this.this$0;
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.lightsOnTimeoutAction)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.lightsOnTimeoutAction);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.gotoExpandedAction)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.gotoExpandedAction);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressStart)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.capsuleProgressStart);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressCancel)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.capsuleProgressCancel);
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        aodMediaAonController.capsuleProgressCancel.run();
                    } else {
                        aodMediaAonController.mainHandler.post(aodMediaAonController.capsuleProgressCancel);
                    }
                }
                if ((aodMediaAonController.curModeAndState.get() & 12) == 8 && (aodMediaAonController.curModeAndState.get() & 3) == 1) {
                    aodMediaAonController.mainHandler.postDelayed(aodMediaAonController.lightsOnTimeoutAction, 5000L);
                    break;
                }
                break;
            default:
                AodMediaAonController aodMediaAonController2 = this.this$0;
                if (aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.openAodLightsOnAction)) {
                    aodMediaAonController2.mainHandler.removeCallbacks(aodMediaAonController2.openAodLightsOnAction);
                }
                if (aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.rebootAonSmartHEAction)) {
                    aodMediaAonController2.mainHandler.removeCallbacks(aodMediaAonController2.rebootAonSmartHEAction);
                    break;
                }
                break;
        }
    }

    @Override // com.oplus.systemui.aon.IAonController.EventCallback
    public final void onTryStop() {
        switch (this.$r8$classId) {
            case 0:
                AodMediaAonController aodMediaAonController = this.this$0;
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.lightsOnTimeoutAction)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.lightsOnTimeoutAction);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.gotoExpandedAction)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.gotoExpandedAction);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressStart)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.capsuleProgressStart);
                }
                if (aodMediaAonController.mainHandler.hasCallbacks(aodMediaAonController.capsuleProgressCancel)) {
                    aodMediaAonController.mainHandler.removeCallbacks(aodMediaAonController.capsuleProgressCancel);
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        aodMediaAonController.capsuleProgressCancel.run();
                    } else {
                        aodMediaAonController.mainHandler.post(aodMediaAonController.capsuleProgressCancel);
                    }
                }
                aodMediaAonController.oldFaceGazeEvent.set(0);
                break;
            default:
                AodMediaAonController aodMediaAonController2 = this.this$0;
                if (aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.openAodLightsOnAction)) {
                    aodMediaAonController2.mainHandler.removeCallbacks(aodMediaAonController2.openAodLightsOnAction);
                }
                if (aodMediaAonController2.mainHandler.hasCallbacks(aodMediaAonController2.rebootAonSmartHEAction)) {
                    aodMediaAonController2.mainHandler.removeCallbacks(aodMediaAonController2.rebootAonSmartHEAction);
                }
                aodMediaAonController2.oldSmartAodHEEvent.set(0);
                break;
        }
    }
}
