package com.android.settingslib.media;

import android.util.Log;
import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.media.SuggestedDeviceConnectionManager;
import java.util.List;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.NotCompleted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestedDeviceConnectionManager$awaitForDevice$3$1$1 implements LocalMediaManager.DeviceCallback {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ String $suggestedRouteId;
    public /* synthetic */ SuggestedDeviceConnectionManager this$0;

    @Override // com.android.settingslib.media.LocalMediaManager.DeviceCallback
    public final void onDeviceListUpdate(List list) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
        String str = this.$suggestedRouteId;
        SuggestedDeviceConnectionManager.Companion companion = SuggestedDeviceConnectionManager.Companion;
        suggestedDeviceConnectionManager.getClass();
        MediaDevice deviceByRouteId = SuggestedDeviceConnectionManager.getDeviceByRouteId(str, list);
        if (deviceByRouteId != null) {
            Log.i("SuggestedDeviceConnectionManager", "Scan found matched device. routeId = " + str);
            if (cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof NotCompleted) {
                cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(deviceByRouteId));
            }
        }
    }
}
