package com.android.systemui.doze;

import com.android.internal.util.Preconditions;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ Runnable f$1;
    public /* synthetic */ DozeMachine.State f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        Runnable runnable = this.f$1;
        DozeMachine.State state = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        Boolean bool = (Boolean) obj;
        DozeHost dozeHost = dozeTriggers.mDozeHost;
        DozeLog dozeLog = dozeTriggers.mDozeLog;
        if (bool != null && bool.booleanValue()) {
            dozeLog.tracePulseDropped("requestPulse - inPocket");
            dozeHost.setPulsePending(false);
            DozeTriggers.runIfNotNull(runnable);
            return;
        }
        boolean z2 = ((DozeServiceHost) dozeHost).mPulsePending;
        dozeHost.setPulsePending(false);
        if (z2 && ((BiometricUnlockController) ((DozeServiceHost) dozeHost).mBiometricUnlockControllerLazy.get()).getMode() != 1 && DozeTriggers.canPulse(z, state)) {
            DozeMachine dozeMachine = dozeTriggers.mMachine;
            Preconditions.checkState(dozeMachine.mQueuedRequests.isEmpty());
            dozeMachine.requestState(DozeMachine.State.DOZE_REQUEST_PULSE, i);
            return;
        }
        if (!z2) {
            dozeLog.tracePulseDropped("continuePulseRequest - pulse no longer pending, pulse was cancelled before it could start transitioning to pulsing state.");
        } else if (((BiometricUnlockController) ((DozeServiceHost) dozeHost).mBiometricUnlockControllerLazy.get()).getMode() == 1) {
            dozeLog.tracePulseDropped("continuePulseRequest - pulsingBlocked");
        } else if (!DozeTriggers.canPulse(z, state)) {
            dozeLog.mLogger.logPulseDropped("continuePulseRequest - doze state cannot pulse", state);
        }
        DozeTriggers.runIfNotNull(runnable);
    }
}
