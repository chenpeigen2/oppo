package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DozeTouchInteractor {
    private final Flow deviceEntryIconLongPressEnabledInAod;
    private final Flow inAodDeferment;
    private final StateFlow isUnlocked;
    private final Flow shouldInterceptTouches;
    private final Flow toDozeTransitionModel;

    public DozeTouchInteractor(KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, DeviceEntryInteractor deviceEntryInteractor) {
        StateFlow dozeTransitionModel = keyguardInteractor.getDozeTransitionModel();
        DozeTouchInteractor$special$$inlined$map$1 dozeTouchInteractor$special$$inlined$map$1 = new DozeTouchInteractor$special$$inlined$map$1();
        dozeTouchInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = dozeTransitionModel;
        VarHandle.storeStoreFence();
        this.toDozeTransitionModel = dozeTouchInteractor$special$$inlined$map$1;
        this.isUnlocked = keyguardInteractor.getHasTrust();
        Flow flowTransformLatest = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled(), new DozeTouchInteractor$special$$inlined$flatMapLatest$1(null, this, deviceEntryUdfpsInteractor));
        this.deviceEntryIconLongPressEnabledInAod = flowTransformLatest;
        Flow flowCombine = FlowKt.combine(dozeTouchInteractor$special$$inlined$map$1, powerInteractor.getDozeScreenState(), new DozeTouchInteractor$inAodDeferment$1(3, null));
        this.inAodDeferment = flowCombine;
        this.shouldInterceptTouches = FlowKt.combine(flowCombine, dozeTouchInteractor$special$$inlined$map$1, flowTransformLatest, new DozeTouchInteractor$shouldInterceptTouches$1(4, null));
    }

    public final Flow getShouldInterceptTouches() {
        return this.shouldInterceptTouches;
    }
}
