package com.android.systemui.statusbar.pipeline.battery.domain.interactor;

import com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BatteryInteractor {
    public static final Companion Companion = new Companion();
    private final Flow batteryAttributionType;
    private final Flow batteryTimeRemainingEstimate;
    private final Flow isBatteryDefenderEnabled;
    private final StateFlow isBatteryPercentSettingEnabled;
    private final Flow isCharging;
    private final Flow isCritical;
    private final Flow isFull;
    private final Flow isPluggedIn;
    private final Flow isStateUnknown;
    private final Flow level;
    private final Flow powerSave;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean isBatteryFull(Integer num) {
            return num != null && num.intValue() >= 100;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor$isCharging$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!z2 && z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public BatteryInteractor(BatteryRepository batteryRepository) {
        Flow flowCombine = FlowKt.combine(batteryRepository.isStateUnknown(), batteryRepository.getLevel(), new BatteryInteractor$level$1(3, null));
        this.level = flowCombine;
        BatteryInteractor$special$$inlined$map$1 batteryInteractor$special$$inlined$map$1 = new BatteryInteractor$special$$inlined$map$1(0);
        batteryInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.isFull = batteryInteractor$special$$inlined$map$1;
        this.isPluggedIn = batteryRepository.isPluggedIn();
        Flow flowCombine2 = FlowKt.combine(batteryRepository.isPluggedIn(), batteryRepository.isIncompatibleCharging(), new AnonymousClass1(3, null));
        this.isCharging = flowCombine2;
        BatteryInteractor$special$$inlined$map$1 batteryInteractor$special$$inlined$map$12 = new BatteryInteractor$special$$inlined$map$1(1);
        batteryInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.isCritical = batteryInteractor$special$$inlined$map$12;
        Flow flowIsStateUnknown = batteryRepository.isStateUnknown();
        this.isStateUnknown = flowIsStateUnknown;
        Flow flowIsBatteryDefenderEnabled = batteryRepository.isBatteryDefenderEnabled();
        this.isBatteryDefenderEnabled = flowIsBatteryDefenderEnabled;
        Flow flowIsPowerSaveEnabled = batteryRepository.isPowerSaveEnabled();
        this.powerSave = flowIsPowerSaveEnabled;
        this.isBatteryPercentSettingEnabled = batteryRepository.isShowBatteryPercentSettingEnabled();
        this.batteryAttributionType = FlowKt.combine(flowCombine2, flowIsPowerSaveEnabled, flowIsBatteryDefenderEnabled, flowIsStateUnknown, new BatteryInteractor$batteryAttributionType$1(5, null));
        this.batteryTimeRemainingEstimate = batteryRepository.getBatteryTimeRemainingEstimate();
    }

    public final Flow getBatteryAttributionType() {
        return this.batteryAttributionType;
    }

    public final Flow getBatteryTimeRemainingEstimate() {
        return this.batteryTimeRemainingEstimate;
    }

    public final Flow getLevel() {
        return this.level;
    }

    public final Flow getPowerSave() {
        return this.powerSave;
    }

    public final Flow isBatteryDefenderEnabled() {
        return this.isBatteryDefenderEnabled;
    }

    public final StateFlow isBatteryPercentSettingEnabled() {
        return this.isBatteryPercentSettingEnabled;
    }

    public final Flow isCharging() {
        return this.isCharging;
    }

    public final Flow isCritical() {
        return this.isCritical;
    }

    public final Flow isFull() {
        return this.isFull;
    }

    public final Flow isPluggedIn() {
        return this.isPluggedIn;
    }

    public final Flow isStateUnknown() {
        return this.isStateUnknown;
    }
}
