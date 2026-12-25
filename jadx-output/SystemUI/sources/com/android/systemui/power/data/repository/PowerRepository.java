package com.android.systemui.power.data.repository;

import com.android.systemui.power.data.model.PowerButtonLaunchEvent;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface PowerRepository {
    static /* synthetic */ void updateWakefulness$default(PowerRepository powerRepository, WakefulnessState wakefulnessState, WakeSleepReason wakeSleepReason, WakeSleepReason wakeSleepReason2, boolean z, int i) {
        if ((i & 1) != 0) {
            wakefulnessState = ((WakefulnessModel) powerRepository.getWakefulness().getValue()).getInternalWakefulnessState();
        }
        WakefulnessState wakefulnessState2 = wakefulnessState;
        if ((i & 2) != 0) {
            wakeSleepReason = ((WakefulnessModel) powerRepository.getWakefulness().getValue()).getLastWakeReason();
        }
        WakeSleepReason wakeSleepReason3 = wakeSleepReason;
        if ((i & 4) != 0) {
            wakeSleepReason2 = ((WakefulnessModel) powerRepository.getWakefulness().getValue()).getLastSleepReason();
        }
        WakeSleepReason wakeSleepReason4 = wakeSleepReason2;
        if ((i & 8) != 0) {
            z = ((WakefulnessModel) powerRepository.getWakefulness().getValue()).getPowerButtonLaunchGestureTriggered();
        }
        powerRepository.updateWakefulness(wakefulnessState2, wakeSleepReason3, wakeSleepReason4, z, false);
    }

    MutableStateFlow getDozeScreenState();

    Flow getPowerButtonLaunchEvents();

    StateFlow getScreenPowerState();

    StateFlow getWakefulness();

    SharedFlow getWakefulnessEvents();

    StateFlow isInteractive();

    void onPowerButtonLaunchEvent(PowerButtonLaunchEvent powerButtonLaunchEvent);

    void setScreenPowerState(ScreenPowerState screenPowerState);

    void updateWakefulness(WakefulnessState wakefulnessState, WakeSleepReason wakeSleepReason, WakeSleepReason wakeSleepReason2, boolean z, boolean z2);

    void wakeUp(String str, int i);
}
