package com.android.settingslib.bluetooth;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda4 implements BiConsumer {
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        CachedBluetoothDevice.Callback callback = (CachedBluetoothDevice.Callback) obj;
        Objects.requireNonNull(callback);
        CachedBluetoothDevice$$ExternalSyntheticLambda13 cachedBluetoothDevice$$ExternalSyntheticLambda13 = new CachedBluetoothDevice$$ExternalSyntheticLambda13(2);
        cachedBluetoothDevice$$ExternalSyntheticLambda13.f$0 = callback;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(cachedBluetoothDevice$$ExternalSyntheticLambda13);
    }
}
