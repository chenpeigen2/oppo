package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDeviceMetadataInteractor$callbackUpdateForCachedBluetoothDevice$1$attributesChangedCallback$1 implements CachedBluetoothDevice.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ CachedBluetoothDevice $cachedBluetoothDevice;
    public /* synthetic */ BluetoothDeviceMetadataInteractor this$0;

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, Unit.INSTANCE, "BluetoothDeviceMetadataInteractor", "onAttributesChanged");
        this.this$0.logger.logAttributesChanged(this.$cachedBluetoothDevice.getAddress());
    }
}
