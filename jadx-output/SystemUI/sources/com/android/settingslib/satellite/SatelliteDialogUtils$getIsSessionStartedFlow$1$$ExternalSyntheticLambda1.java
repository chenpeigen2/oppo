package com.android.settingslib.satellite;

import android.telephony.satellite.SatelliteManager;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ SatelliteManager f$0;
    public /* synthetic */ SatelliteDialogUtils$getIsSessionStartedFlow$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.f$0.unregisterForModemStateChanged(this.f$1);
        } catch (IllegalStateException e) {
            Log.w(SatelliteDialogUtils.TAG, "IllegalStateException: " + e);
        }
        return Unit.INSTANCE;
    }
}
