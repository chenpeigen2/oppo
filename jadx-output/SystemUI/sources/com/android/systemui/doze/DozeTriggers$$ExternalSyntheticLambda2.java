package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeTriggers;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DozeTriggers f$0;

    public /* synthetic */ DozeTriggers$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        DozeTriggers dozeTriggers = this.f$0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                DozeLog dozeLog = dozeTriggers.mDozeLog;
                if (!dozeTriggers.mMachine.mQueuedRequests.isEmpty()) {
                    dozeLog.mLogger.log("onProximityFar called during transition. Ignoring sensor response.");
                    break;
                } else {
                    boolean z = !zBooleanValue;
                    DozeMachine.State state = dozeTriggers.mMachine.getState();
                    boolean z2 = state == DozeMachine.State.DOZE_AOD_PAUSED;
                    DozeMachine.State state2 = DozeMachine.State.DOZE_AOD_PAUSING;
                    boolean z3 = state == state2;
                    DozeMachine.State state3 = DozeMachine.State.DOZE_AOD;
                    boolean z4 = state == state3;
                    if (state == DozeMachine.State.DOZE_PULSING || state == DozeMachine.State.DOZE_PULSING_BRIGHT || state == DozeMachine.State.DOZE_PULSING_WITHOUT_UI || state == DozeMachine.State.DOZE_PULSING_AUTH_UI) {
                        dozeLog.mLogger.logSetIgnoreTouchWhilePulsing(z);
                        DozeServiceHost dozeServiceHost = (DozeServiceHost) dozeTriggers.mDozeHost;
                        if (z != dozeServiceHost.mIgnoreTouchWhilePulsing) {
                            dozeServiceHost.mDozeLog.mLogger.logPulseTouchDisabledByProx(z);
                        }
                        dozeServiceHost.mIgnoreTouchWhilePulsing = z;
                        if (dozeServiceHost.mStatusBarStateController.isDozing() && !zBooleanValue) {
                            dozeServiceHost.mNotificationShadeWindowViewController.cancelCurrentTouch();
                        }
                    }
                    if (!zBooleanValue || (!z2 && !z3)) {
                        if (!zBooleanValue && z4) {
                            dozeLog.mLogger.log("Prox NEAR, starting pausing AOD countdown");
                            dozeTriggers.mMachine.requestState(state2);
                            break;
                        }
                    } else {
                        dozeLog.mLogger.log("Prox FAR, unpausing AOD");
                        dozeTriggers.mMachine.requestState(state3);
                        break;
                    }
                }
                break;
            case 1:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.getKeyguardSessionId());
                break;
            case 2:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.getKeyguardSessionId());
                break;
            default:
                dozeTriggers.mUiEventLogger.log((DozeTriggers.DozingUpdateUiEvent) obj, dozeTriggers.getKeyguardSessionId());
                break;
        }
    }
}
