package com.android.systemui.dreams;

import android.hardware.Sensor;
import android.hardware.display.AmbientDisplayConfiguration;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WakeGestureMonitor {
    private final AmbientDisplayConfiguration ambientDisplayConfiguration;
    private final AsyncSensorManager asyncSensorManager;
    private final Flow pickupGestureEnabled;
    private final Lazy pickupSensor$delegate;
    private final SecureSettings secureSettings;
    private final Flow wakeUpDetected;

    public WakeGestureMonitor(AmbientDisplayConfiguration ambientDisplayConfiguration, AsyncSensorManager asyncSensorManager, CoroutineContext coroutineContext, SecureSettings secureSettings, SelectedUserInteractor selectedUserInteractor) {
        this.ambientDisplayConfiguration = ambientDisplayConfiguration;
        this.asyncSensorManager = asyncSensorManager;
        this.secureSettings = secureSettings;
        WakeGestureMonitor$$ExternalSyntheticLambda0 wakeGestureMonitor$$ExternalSyntheticLambda0 = new WakeGestureMonitor$$ExternalSyntheticLambda0();
        wakeGestureMonitor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.pickupSensor$delegate = LazyKt__LazyJVMKt.lazy(wakeGestureMonitor$$ExternalSyntheticLambda0);
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(selectedUserInteractor.getSelectedUser(), new WakeGestureMonitor$pickupGestureEnabled$1(this, null));
        this.pickupGestureEnabled = flowFlatMapLatestConflated;
        this.wakeUpDetected = FlowKt.flowOn(LatestConflatedKt.flatMapLatestConflated(flowFlatMapLatestConflated, new WakeGestureMonitor$wakeUpDetected$1(this, null)), coroutineContext);
    }

    public static final WakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1 access$isPickupEnabledForUser(WakeGestureMonitor wakeGestureMonitor, int i) {
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(wakeGestureMonitor.secureSettings, i, "doze_pulse_on_pick_up"), new WakeGestureMonitor$isPickupEnabledForUser$$inlined$emitOnStart$1(2, null));
        WakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1 wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1 = new WakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1();
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.this$0 = wakeGestureMonitor;
        wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1.$userId$inlined = i;
        VarHandle.storeStoreFence();
        return wakeGestureMonitor$isPickupEnabledForUser$$inlined$map$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Sensor getPickupSensor() {
        return (Sensor) this.pickupSensor$delegate.getValue();
    }

    public final Flow getWakeUpDetected() {
        return this.wakeUpDetected;
    }
}
