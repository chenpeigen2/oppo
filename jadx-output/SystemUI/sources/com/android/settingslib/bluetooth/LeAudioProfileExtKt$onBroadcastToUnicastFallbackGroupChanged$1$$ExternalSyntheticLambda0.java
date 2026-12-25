package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeAudio;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class LeAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LeAudioProfile f$0;
    public /* synthetic */ LeAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LeAudioProfile leAudioProfile = this.f$0;
        LeAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1 leAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1 = this.f$1;
        leAudioProfile.mCachedCallbackExecutorMap.remove(leAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1);
        BluetoothLeAudio bluetoothLeAudio = leAudioProfile.mService;
        if (bluetoothLeAudio == null) {
            Log.w("LeAudioProfile", "Proxy not attached to service. Cannot unregister callback.");
        } else {
            bluetoothLeAudio.unregisterCallback(leAudioProfileExtKt$onBroadcastToUnicastFallbackGroupChanged$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
