package com.oplus.systemui.statusbar.location;

import android.content.Context;
import android.provider.DeviceConfig;
import com.android.systemui.statusbar.location.OplusLocationControllerEx;
import com.android.systemui.util.DeviceConfigProxy;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusLocationControllerExImpl extends OplusLocationControllerEx {
    private final Context context;

    public OplusLocationControllerExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.statusbar.location.OplusLocationControllerEx
    public boolean getAllAccessesSetting(DeviceConfigProxy deviceConfigProxy) {
        FeatureOption.INSTANCE.getClass();
        boolean z = !FeatureOption.isExpRegion();
        deviceConfigProxy.getClass();
        return DeviceConfig.getBoolean("privacy", "location_indicators_small_enabled", z);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.location.OplusLocationControllerEx
    public final boolean hadActiveLocationRequests(boolean z, boolean z2) {
        FeatureOption.INSTANCE.getClass();
        return (!FeatureOption.isExpRegion() && z2) || z;
    }
}
