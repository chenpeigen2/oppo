package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcastAssistant$1$$ExternalSyntheticLambda0 implements BiConsumer {
    public /* synthetic */ LocalBluetoothLeBroadcastAssistant.AnonymousClass1 f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = this.f$0.this$0;
        localBluetoothLeBroadcastAssistant.registerServiceCallBack((Executor) obj2, (BluetoothLeBroadcastAssistant.Callback) obj);
    }
}
