package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1$callback$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return "onSatelliteSupportedStateChanged: ".concat(this.f$0.booleanValue() ? "supported" : "not supported");
    }
}
