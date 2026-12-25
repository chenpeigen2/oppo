package com.android.systemui.doze;

import android.app.AlarmManager;
import android.os.Handler;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.util.AlarmTimeout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozePauser implements DozeMachine.Part {
    public DozeMachine mMachine;
    public final AlarmTimeout mPauseTimeout;
    public final AlwaysOnDisplayPolicy mPolicy;

    public DozePauser(Handler handler, AlarmManager alarmManager, AlwaysOnDisplayPolicy alwaysOnDisplayPolicy) {
        DozePauser$$ExternalSyntheticLambda0 dozePauser$$ExternalSyntheticLambda0 = new DozePauser$$ExternalSyntheticLambda0();
        dozePauser$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPauseTimeout = new AlarmTimeout(alarmManager, dozePauser$$ExternalSyntheticLambda0, "DozePauser", handler);
        this.mPolicy = alwaysOnDisplayPolicy;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        int iOrdinal = state2.ordinal();
        AlarmTimeout alarmTimeout = this.mPauseTimeout;
        if (iOrdinal != 13) {
            alarmTimeout.cancel();
        } else {
            alarmTimeout.schedule(1, 2, this.mPolicy.proxScreenOffDelayMs);
        }
    }
}
