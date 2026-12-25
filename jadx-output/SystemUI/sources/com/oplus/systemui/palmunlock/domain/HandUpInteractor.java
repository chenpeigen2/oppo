package com.oplus.systemui.palmunlock.domain;

import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface HandUpInteractor {
    StateFlow getGestureSleepTimeStamp();

    StateFlow getHandUpGestureEnableModel();

    SharedFlow getHandUpSensorTrigger();

    StateFlow getLightSensorModel();

    StateFlow getPalmUnlockEnableModel();

    StateFlow getPalmUnlockRunningStateModel();

    StateFlow getScreenTurnedOnModel();

    StateFlow isPalmAcquired();
}
