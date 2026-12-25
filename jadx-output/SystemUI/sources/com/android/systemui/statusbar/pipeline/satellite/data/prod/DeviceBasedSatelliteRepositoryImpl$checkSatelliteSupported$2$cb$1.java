package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.os.OutcomeReceiver;
import android.telephony.satellite.SatelliteManager;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceBasedSatelliteRepositoryImpl$checkSatelliteSupported$2$cb$1 implements OutcomeReceiver {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ SatelliteManager $this_checkSatelliteSupported;
    public /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

    @Override // android.os.OutcomeReceiver
    public final void onError(Throwable th) {
        DeviceBasedSatelliteRepositoryImpl.Companion.access$e(DeviceBasedSatelliteRepositoryImpl.Companion, this.this$0.logBuffer, "Exception when checking for satellite support. Assuming it is not supported for this device.", (SatelliteManager.SatelliteException) th);
        this.$continuation.resumeWith(Result.m10817constructorimpl(SatelliteSupport.NotSupported.INSTANCE));
    }

    @Override // android.os.OutcomeReceiver
    public final void onResult(Object obj) {
        this.$continuation.resumeWith(Result.m10817constructorimpl(((Boolean) obj).booleanValue() ? new SatelliteSupport.Supported(this.$this_checkSatelliteSupported) : SatelliteSupport.NotSupported.INSTANCE));
    }
}
