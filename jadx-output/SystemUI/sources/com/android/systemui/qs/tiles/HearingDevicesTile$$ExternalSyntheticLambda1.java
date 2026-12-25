package com.android.systemui.qs.tiles;

import com.android.systemui.accessibility.hearingaid.HearingDevicesChecker;
import com.android.systemui.flags.SystemPropertiesHelper;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HearingDevicesTile$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ HearingDevicesChecker f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SystemPropertiesHelper systemPropertiesHelper = this.f$0.mSystemPropertiesHelper;
        return Boolean.valueOf(systemPropertiesHelper.getBoolean("bluetooth.profile.asha.central.enabled", false) || systemPropertiesHelper.getBoolean("bluetooth.profile.hap.client.enabled", false));
    }
}
