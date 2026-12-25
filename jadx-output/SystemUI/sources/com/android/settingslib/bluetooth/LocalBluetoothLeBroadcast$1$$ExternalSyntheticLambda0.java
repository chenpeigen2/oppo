package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcast;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcast$1$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ LocalBluetoothLeBroadcast.AnonymousClass1 f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.f$0.this$0;
        localBluetoothLeBroadcast.registerServiceCallBack((Executor) obj2, (BluetoothLeBroadcast.Callback) obj);
    }
}
