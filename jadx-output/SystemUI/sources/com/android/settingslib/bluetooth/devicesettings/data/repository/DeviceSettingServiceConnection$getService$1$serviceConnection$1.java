package com.android.settingslib.bluetooth.devicesettings.data.repository;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingServiceConnection$getService$1$serviceConnection$1 implements ServiceConnection {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ Function1 $transform;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Log.i(DeviceSettingServiceConnection.TAG, "Service connected for " + this.$intent);
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new DeviceSettingServiceConnection$getService$1$serviceConnection$1$onServiceConnected$1(producerScope, this.$transform, iBinder, null), 3);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.i(DeviceSettingServiceConnection.TAG, "Service disconnected for " + this.$intent);
        ProducerScope producerScope = this.$$this$callbackFlow;
        BuildersKt.launch$default(producerScope, null, null, new DeviceSettingServiceConnection$getService$1$serviceConnection$1$onServiceDisconnected$1(producerScope, null), 3);
    }
}
