package com.android.systemui.statusbar.pipeline.battery.data.repository;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.shared.settings.data.repository.SystemSettingsRepository;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BatteryRepositoryImpl implements BatteryRepository {
    private static final String COL_DEFEND = "defend";
    private static final String COL_EXTREME_POWER_SAVE = "extremePowerSave";
    private static final String COL_INCOMPATIBLE_CHARGING = "incompatibleCharging";
    private static final String COL_LEVEL = "level";
    private static final String COL_PLUGGED_IN = "pluggedIn";
    private static final String COL_POWER_SAVE = "powerSave";
    private static final String COL_SHOW_PERCENT_SETTING = "showPercentSetting";
    private static final String COL_TIME_REMAINING_EST = "timeRemainingEstimate";
    private static final String COL_UNKNOWN = "unknown";
    public static final Companion Companion = new Companion();
    private final StateFlow batteryState;
    private final Flow batteryTimeRemainingEstimate;
    private final BatteryController controller;
    private final Flow estimate;
    private final StateFlow isBatteryDefenderEnabled;
    private final StateFlow isExtremePowerSaveEnabled;
    private final StateFlow isIncompatibleCharging;
    private final StateFlow isPluggedIn;
    private final StateFlow isPowerSaveEnabled;
    private final StateFlow isShowBatteryPercentSettingEnabled;
    private final StateFlow isStateUnknown;
    private final StateFlow level;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public BatteryRepositoryImpl(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BatteryController batteryController, SystemSettingsRepository systemSettingsRepository, TableLogBuffer tableLogBuffer) throws Resources.NotFoundException {
        this.controller = batteryController;
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.scan(FlowKt.callbackFlow(new BatteryRepositoryImpl$batteryState$1(this, null)), new BatteryCallbackState(127), new BatteryRepositoryImpl$batteryState$2(3, null)), coroutineDispatcher);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, companion.getLazily(), new BatteryCallbackState(127));
        this.batteryState = stateFlowStateIn;
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$1 = new BatteryRepositoryImpl$special$$inlined$map$1(0);
        batteryRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isPluggedIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$1), tableLogBuffer, "", COL_PLUGGED_IN, ((BatteryCallbackState) stateFlowStateIn.getValue()).isPluggedIn), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isPluggedIn));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$12 = new BatteryRepositoryImpl$special$$inlined$map$1(1);
        batteryRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isPowerSaveEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$12), tableLogBuffer, "", COL_POWER_SAVE, ((BatteryCallbackState) stateFlowStateIn.getValue()).isPowerSaveEnabled), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isPowerSaveEnabled));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$13 = new BatteryRepositoryImpl$special$$inlined$map$1(2);
        batteryRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isExtremePowerSaveEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$13), tableLogBuffer, "", COL_EXTREME_POWER_SAVE, ((BatteryCallbackState) stateFlowStateIn.getValue()).isExtremePowerSaveEnabled), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isExtremePowerSaveEnabled));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$14 = new BatteryRepositoryImpl$special$$inlined$map$1(3);
        batteryRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isBatteryDefenderEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$14), tableLogBuffer, "", COL_DEFEND, ((BatteryCallbackState) stateFlowStateIn.getValue()).isBatteryDefenderEnabled), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isBatteryDefenderEnabled));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$15 = new BatteryRepositoryImpl$special$$inlined$map$1(4);
        batteryRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isIncompatibleCharging = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$15), tableLogBuffer, "", COL_INCOMPATIBLE_CHARGING, ((BatteryCallbackState) stateFlowStateIn.getValue()).isIncompatibleCharging), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isIncompatibleCharging));
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$16 = new BatteryRepositoryImpl$special$$inlined$map$1(5);
        batteryRepositoryImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.level = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$16), tableLogBuffer, "", "level", ((BatteryCallbackState) stateFlowStateIn.getValue()).getLevel()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((BatteryCallbackState) stateFlowStateIn.getValue()).getLevel());
        BatteryRepositoryImpl$special$$inlined$map$1 batteryRepositoryImpl$special$$inlined$map$17 = new BatteryRepositoryImpl$special$$inlined$map$1(6);
        batteryRepositoryImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isStateUnknown = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(batteryRepositoryImpl$special$$inlined$map$17), tableLogBuffer, "", COL_UNKNOWN, ((BatteryCallbackState) stateFlowStateIn.getValue()).isStateUnknown), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(((BatteryCallbackState) stateFlowStateIn.getValue()).isStateUnknown));
        boolean z = context.getResources().getBoolean(R.bool.config_disableTaskSnapshots);
        this.isShowBatteryPercentSettingEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(systemSettingsRepository.boolSetting("status_bar_show_battery_percent", z), coroutineDispatcher)), tableLogBuffer, "", COL_SHOW_PERCENT_SETTING, z), coroutineScope, companion.getLazily(), Boolean.valueOf(z));
        Flow flow = FlowKt.flow(new BatteryRepositoryImpl$estimate$1(this, null));
        this.estimate = flow;
        this.batteryTimeRemainingEstimate = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(flow, coroutineDispatcher)), tableLogBuffer, "", COL_TIME_REMAINING_EST, (String) null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
    }

    public static final Object access$fetchEstimate(BatteryRepositoryImpl batteryRepositoryImpl, Continuation continuation) {
        batteryRepositoryImpl.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BatteryRepositoryImpl$fetchEstimate$2$callback$1 batteryRepositoryImpl$fetchEstimate$2$callback$1 = new BatteryRepositoryImpl$fetchEstimate$2$callback$1();
        batteryRepositoryImpl$fetchEstimate$2$callback$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        BatteryControllerImpl batteryControllerImpl = (BatteryControllerImpl) batteryRepositoryImpl.controller;
        synchronized (batteryControllerImpl.mFetchCallbacks) {
            batteryControllerImpl.mFetchCallbacks.add(batteryRepositoryImpl$fetchEstimate$2$callback$1);
        }
        if (!batteryControllerImpl.mFetchingEstimate) {
            batteryControllerImpl.mFetchingEstimate = true;
            Handler handler = batteryControllerImpl.mBgHandler;
            BatteryControllerImpl$$ExternalSyntheticLambda0 batteryControllerImpl$$ExternalSyntheticLambda0 = new BatteryControllerImpl$$ExternalSyntheticLambda0(0);
            batteryControllerImpl$$ExternalSyntheticLambda0.f$0 = batteryControllerImpl;
            VarHandle.storeStoreFence();
            handler.post(batteryControllerImpl$$ExternalSyntheticLambda0);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public Flow getBatteryTimeRemainingEstimate() {
        return this.batteryTimeRemainingEstimate;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isShowBatteryPercentSettingEnabled() {
        return this.isShowBatteryPercentSettingEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow getLevel() {
        return this.level;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isBatteryDefenderEnabled() {
        return this.isBatteryDefenderEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isExtremePowerSaveEnabled() {
        return this.isExtremePowerSaveEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isIncompatibleCharging() {
        return this.isIncompatibleCharging;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isPluggedIn() {
        return this.isPluggedIn;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isPowerSaveEnabled() {
        return this.isPowerSaveEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.battery.data.repository.BatteryRepository
    public StateFlow isStateUnknown() {
        return this.isStateUnknown;
    }
}
