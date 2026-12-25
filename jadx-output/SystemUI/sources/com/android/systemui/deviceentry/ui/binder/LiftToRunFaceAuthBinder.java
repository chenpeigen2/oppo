package com.android.systemui.deviceentry.ui.binder;

import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.TriggerEvent;
import android.hardware.TriggerEventListener;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.CoreStartable;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.sensors.AsyncSensorManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LiftToRunFaceAuthBinder implements CoreStartable {
    private final AsyncSensorManager asyncSensorManager;
    private final Flow bouncerShowing;
    private final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    private final MutableStateFlow isListening;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Flow listenForPickupSensor;
    private final TriggerEventListener listener;
    private final Flow onAwakeKeyguard;
    private final PackageManager packageManager;
    private Sensor pickupSensor;
    private final CoroutineScope scope;
    private final Flow stoppedListening;

    public LiftToRunFaceAuthBinder(CoroutineScope coroutineScope, PackageManager packageManager, AsyncSensorManager asyncSensorManager, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardInteractor keyguardInteractor, AlternateBouncerInteractor alternateBouncerInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.packageManager = packageManager;
        this.asyncSensorManager = asyncSensorManager;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.isListening = MutableStateFlow;
        LiftToRunFaceAuthBinder$special$$inlined$map$1 liftToRunFaceAuthBinder$special$$inlined$map$1 = new LiftToRunFaceAuthBinder$special$$inlined$map$1(1);
        liftToRunFaceAuthBinder$special$$inlined$map$1.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        LiftToRunFaceAuthBinder$special$$inlined$map$1 liftToRunFaceAuthBinder$special$$inlined$map$12 = new LiftToRunFaceAuthBinder$special$$inlined$map$1(0);
        liftToRunFaceAuthBinder$special$$inlined$map$12.$this_unsafeTransform$inlined = liftToRunFaceAuthBinder$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.stoppedListening = liftToRunFaceAuthBinder$special$$inlined$map$12;
        Flow flowCombine = FlowKt.combine(powerInteractor.isInteractive(), keyguardInteractor.isKeyguardVisible(), new LiftToRunFaceAuthBinder$onAwakeKeyguard$1(3, null));
        this.onAwakeKeyguard = flowCombine;
        Flow flowCombine2 = FlowKt.combine(keyguardInteractor.primaryBouncerShowing, alternateBouncerInteractor.isVisible(), new LiftToRunFaceAuthBinder$bouncerShowing$1(3, null));
        this.bouncerShowing = flowCombine2;
        this.listenForPickupSensor = FlowKt.combine(liftToRunFaceAuthBinder$special$$inlined$map$12, flowCombine2, flowCombine, new LiftToRunFaceAuthBinder$listenForPickupSensor$1(this, null));
        this.listener = new TriggerEventListener() { // from class: com.android.systemui.deviceentry.ui.binder.LiftToRunFaceAuthBinder$listener$1
            @Override // android.hardware.TriggerEventListener
            public final void onTrigger(TriggerEvent triggerEvent) {
                Assert.isMainThread();
                this.this$0.deviceEntryFaceAuthInteractor.onDeviceLifted();
                this.this$0.keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE, "KeyguardLiftController");
                this.this$0.isListening.setValue(Boolean.FALSE);
            }
        };
    }

    public static final void access$updateListeningState(LiftToRunFaceAuthBinder liftToRunFaceAuthBinder, boolean z) {
        if (liftToRunFaceAuthBinder.pickupSensor == null || z == ((Boolean) liftToRunFaceAuthBinder.isListening.getValue()).booleanValue()) {
            return;
        }
        liftToRunFaceAuthBinder.isListening.setValue(Boolean.valueOf(z));
        AsyncSensorManager asyncSensorManager = liftToRunFaceAuthBinder.asyncSensorManager;
        TriggerEventListener triggerEventListener = liftToRunFaceAuthBinder.listener;
        if (z) {
            asyncSensorManager.requestTriggerSensor(triggerEventListener, liftToRunFaceAuthBinder.pickupSensor);
        } else {
            asyncSensorManager.cancelTriggerSensor(triggerEventListener, liftToRunFaceAuthBinder.pickupSensor);
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LiftToRunFaceAuthBinder:");
        printWriter.println("  pickupSensor: " + this.pickupSensor);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  isListening: ", this.isListening.getValue(), printWriter);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.packageManager.hasSystemFeature("android.hardware.biometrics.face")) {
            this.pickupSensor = this.asyncSensorManager.getDefaultSensor(25);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new LiftToRunFaceAuthBinder$init$1(this, null), 7);
        }
    }
}
