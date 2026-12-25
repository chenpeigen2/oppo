package com.android.settingslib.media;

import android.util.Log;
import com.android.settingslib.media.LocalMediaManager;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ String $deviceId;
    public /* synthetic */ SuggestedDeviceConnectionManager this$0;

    public final void checkConnectionStatus() {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        String str = this.$deviceId;
        MediaDevice currentConnectedDevice = this.this$0.localMediaManager.getCurrentConnectedDevice();
        if (Intrinsics.areEqual(currentConnectedDevice != null ? currentConnectedDevice.getId() : null, str)) {
            Log.i("SuggestedDeviceConnectionManager", "Successfully connected to device. id = " + str);
            if (cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted) {
                cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Boolean.TRUE));
            }
        }
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        checkConnectionStatus();
    }

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onSelectedDeviceStateChanged(MediaDevice mediaDevice, int i) {
        checkConnectionStatus();
    }
}
