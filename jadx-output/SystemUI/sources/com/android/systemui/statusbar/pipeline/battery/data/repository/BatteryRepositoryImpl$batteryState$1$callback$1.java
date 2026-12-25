package com.android.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryRepositoryImpl$batteryState$1$callback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3 batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3 = new BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3();
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3.f$0 = i;
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3.f$1 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryUnknownStateChanged(boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0(2);
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onIsBatteryDefenderChanged(boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0(3);
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onIsIncompatibleChargingChanged(boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0(0);
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0 = new BatteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0(1);
        batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        producerScope.mo11133trySendJP2dKIU(batteryRepositoryImpl$batteryState$1$callback$1$$ExternalSyntheticLambda0);
    }
}
