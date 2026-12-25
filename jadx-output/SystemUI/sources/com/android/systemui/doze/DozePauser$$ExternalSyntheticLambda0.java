package com.android.systemui.doze;

import android.app.AlarmManager;
import com.android.systemui.doze.DozeMachine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozePauser$$ExternalSyntheticLambda0 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ DozePauser f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        this.f$0.mMachine.requestState(DozeMachine.State.DOZE_AOD_PAUSED);
    }
}
