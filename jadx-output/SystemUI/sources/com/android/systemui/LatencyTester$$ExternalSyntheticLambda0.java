package com.android.systemui;

import android.provider.DeviceConfig;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LatencyTester$$ExternalSyntheticLambda0 implements DeviceConfig.OnPropertiesChangedListener {
    public /* synthetic */ LatencyTester f$0;

    public final void onPropertiesChanged(DeviceConfig.Properties properties) {
        LatencyTester latencyTester = this.f$0;
        boolean z = LatencyTester.DEFAULT_ENABLED;
        latencyTester.updateEnabled();
    }
}
