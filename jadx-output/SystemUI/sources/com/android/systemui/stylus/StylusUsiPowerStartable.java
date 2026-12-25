package com.android.systemui.stylus;

import android.bluetooth.BluetoothDevice;
import android.hardware.BatteryState;
import android.hardware.input.InputManager;
import android.view.InputDevice;
import com.android.systemui.CoreStartable;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.stylus.StylusManager;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StylusUsiPowerStartable implements CoreStartable, StylusManager.StylusCallback {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final FeatureFlags featureFlags;
    private final InputManager inputManager;
    private final StylusManager stylusManager;
    private final StylusUsiPowerUI stylusUsiPowerUi;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(StylusUsiPowerStartable.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        TAG = simpleName;
    }

    public StylusUsiPowerStartable(StylusManager stylusManager, InputManager inputManager, StylusUsiPowerUI stylusUsiPowerUI, FeatureFlags featureFlags) {
        this.stylusManager = stylusManager;
        this.inputManager = inputManager;
        this.stylusUsiPowerUi = stylusUsiPowerUI;
        this.featureFlags = featureFlags;
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public final void onStylusAdded(int i) {
        InputDevice inputDevice = this.inputManager.getInputDevice(i);
        if (inputDevice == null || inputDevice.isExternal()) {
            return;
        }
        this.stylusUsiPowerUi.updateSuppression(false);
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public /* bridge */ /* synthetic */ void onStylusBluetoothChargingStateChanged(int i, BluetoothDevice bluetoothDevice, boolean z) {
        super.onStylusBluetoothChargingStateChanged(i, bluetoothDevice, z);
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public /* bridge */ /* synthetic */ void onStylusBluetoothConnected(int i, String str) {
        super.onStylusBluetoothConnected(i, str);
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public /* bridge */ /* synthetic */ void onStylusBluetoothDisconnected(int i, String str) {
        super.onStylusBluetoothDisconnected(i, str);
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public void onStylusUsiBatteryStateChanged(int i, long j, BatteryState batteryState) {
        if (!batteryState.isPresent() || batteryState.getCapacity() <= 0.0f) {
            return;
        }
        this.stylusUsiPowerUi.updateBatteryState(i, batteryState);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.featureFlags.isEnabled(Flags.ENABLE_USI_BATTERY_NOTIFICATIONS)) {
            Sequence sequenceAsSequence = ArraysKt___ArraysKt.asSequence(this.inputManager.getInputDeviceIds());
            StylusUsiPowerStartable$$ExternalSyntheticLambda0 stylusUsiPowerStartable$$ExternalSyntheticLambda0 = new StylusUsiPowerStartable$$ExternalSyntheticLambda0();
            stylusUsiPowerStartable$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            for (InputDevice inputDevice : SequencesKt___SequencesKt.mapNotNull(sequenceAsSequence, stylusUsiPowerStartable$$ExternalSyntheticLambda0)) {
                if (inputDevice.supportsSource(16386) && !inputDevice.isExternal()) {
                    this.stylusUsiPowerUi.init();
                    this.stylusManager.registerCallback(this);
                    this.stylusManager.startListener();
                    return;
                }
            }
        }
    }
}
