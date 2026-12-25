package com.android.systemui.notetask.quickaffordance;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.hardware.BatteryState;
import android.hardware.input.InputSettings;
import com.android.systemui.stylus.StylusManager;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskQuickAffordanceConfigKt$createStylusEverUsedFlow$1$callback$1 implements StylusManager.StylusCallback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Context $context;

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
    public final void onStylusFirstUsed() {
        ChannelsKt.trySendBlocking(this.$$this$callbackFlow, Boolean.valueOf(InputSettings.isStylusEverUsed(this.$context)));
    }

    @Override // com.android.systemui.stylus.StylusManager.StylusCallback
    public /* bridge */ /* synthetic */ void onStylusUsiBatteryStateChanged(int i, long j, BatteryState batteryState) {
        super.onStylusUsiBatteryStateChanged(i, j, batteryState);
    }
}
