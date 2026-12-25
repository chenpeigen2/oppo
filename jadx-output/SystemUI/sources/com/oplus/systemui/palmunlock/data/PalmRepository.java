package com.oplus.systemui.palmunlock.data;

import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface PalmRepository {
    SharedFlow getFaceErrorStateModel();

    StateFlow getGesturePressSleepTimeStamp();

    SharedFlow getHandUpSensorTrigger();

    StateFlow getLightSensorModel();

    StateFlow getPalmAcquireStateModel();

    StateFlow getPalmStateModel();

    StateFlow getPalmUnlockRunningStateModel();

    StateFlow getSysStateModel();
}
