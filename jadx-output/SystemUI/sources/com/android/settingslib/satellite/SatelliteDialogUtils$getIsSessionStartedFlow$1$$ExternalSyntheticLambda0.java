package com.android.settingslib.satellite;

import android.telephony.satellite.SatelliteModemStateCallback;
import android.util.Log;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 implements SatelliteModemStateCallback {
    public /* synthetic */ ProducerScope f$0;

    public final void onSatelliteModemStateChanged(int i) {
        ProducerScope producerScope = this.f$0;
        SatelliteDialogUtils.INSTANCE.getClass();
        boolean z = (i == -1 || i == 4 || i == 5) ? false : true;
        Log.i(SatelliteDialogUtils.TAG, "Satellite modem state changed: state=" + i + ", isSessionStarted=" + z);
        producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(z));
    }
}
