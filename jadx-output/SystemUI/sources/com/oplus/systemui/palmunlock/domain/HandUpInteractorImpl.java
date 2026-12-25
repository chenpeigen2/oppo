package com.oplus.systemui.palmunlock.domain;

import com.oplus.systemui.palmunlock.data.PalmRepository;
import com.oplus.systemui.palmunlock.utils.CoroutineScopeProvider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HandUpInteractorImpl implements HandUpInteractor {
    public static final Companion Companion = new Companion();
    private final StateFlow gestureSleepTimeStamp;
    private final StateFlow handUpGestureEnableModel;
    private final SharedFlow handUpSensorTrigger;
    private final StateFlow isPalmAcquired;
    private final StateFlow lightSensorModel;
    private final StateFlow palmUnlockEnableModel;
    private final StateFlow palmUnlockRunningStateModel;
    private final StateFlow screenTurnedOnModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HandUpInteractorImpl(PalmRepository palmRepository) {
        StateFlow palmStateModel = palmRepository.getPalmStateModel();
        HandUpInteractorImpl$special$$inlined$map$1 handUpInteractorImpl$special$$inlined$map$1 = new HandUpInteractorImpl$special$$inlined$map$1(0);
        handUpInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = palmStateModel;
        VarHandle.storeStoreFence();
        CoroutineScopeProvider coroutineScopeProvider = CoroutineScopeProvider.INSTANCE;
        CoroutineScope ioScope = coroutineScopeProvider.getIoScope();
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.palmUnlockEnableModel = FlowKt.stateIn(handUpInteractorImpl$special$$inlined$map$1, ioScope, sharingStartedWhileSubscribed$default, bool);
        StateFlow sysStateModel = palmRepository.getSysStateModel();
        HandUpInteractorImpl$special$$inlined$map$1 handUpInteractorImpl$special$$inlined$map$12 = new HandUpInteractorImpl$special$$inlined$map$1(1);
        handUpInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = sysStateModel;
        VarHandle.storeStoreFence();
        this.screenTurnedOnModel = FlowKt.stateIn(handUpInteractorImpl$special$$inlined$map$12, coroutineScopeProvider.getIoScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.TRUE);
        this.gestureSleepTimeStamp = palmRepository.getGesturePressSleepTimeStamp();
        StateFlow sysStateModel2 = palmRepository.getSysStateModel();
        HandUpInteractorImpl$special$$inlined$map$1 handUpInteractorImpl$special$$inlined$map$13 = new HandUpInteractorImpl$special$$inlined$map$1(2);
        handUpInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = sysStateModel2;
        VarHandle.storeStoreFence();
        this.handUpGestureEnableModel = FlowKt.stateIn(handUpInteractorImpl$special$$inlined$map$13, coroutineScopeProvider.getIoScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.lightSensorModel = palmRepository.getLightSensorModel();
        this.handUpSensorTrigger = palmRepository.getHandUpSensorTrigger();
        StateFlow palmAcquireStateModel = palmRepository.getPalmAcquireStateModel();
        HandUpInteractorImpl$special$$inlined$map$1 handUpInteractorImpl$special$$inlined$map$14 = new HandUpInteractorImpl$special$$inlined$map$1(3);
        handUpInteractorImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = palmAcquireStateModel;
        VarHandle.storeStoreFence();
        this.isPalmAcquired = FlowKt.stateIn(handUpInteractorImpl$special$$inlined$map$14, coroutineScopeProvider.getIoScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 1), bool);
        this.palmUnlockRunningStateModel = palmRepository.getPalmUnlockRunningStateModel();
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getGestureSleepTimeStamp() {
        return this.gestureSleepTimeStamp;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getHandUpGestureEnableModel() {
        return this.handUpGestureEnableModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public SharedFlow getHandUpSensorTrigger() {
        return this.handUpSensorTrigger;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getLightSensorModel() {
        return this.lightSensorModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getPalmUnlockEnableModel() {
        return this.palmUnlockEnableModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getPalmUnlockRunningStateModel() {
        return this.palmUnlockRunningStateModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow getScreenTurnedOnModel() {
        return this.screenTurnedOnModel;
    }

    @Override // com.oplus.systemui.palmunlock.domain.HandUpInteractor
    public StateFlow isPalmAcquired() {
        return this.isPalmAcquired;
    }
}
