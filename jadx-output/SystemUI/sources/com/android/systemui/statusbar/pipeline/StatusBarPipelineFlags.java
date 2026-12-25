package com.android.systemui.statusbar.pipeline;

import android.content.Context;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarPipelineFlags {
    private final FeatureFlags featureFlags;
    private final String mobileSlot;
    private final String stackedMobileSlot;
    private final String wifiSlot;

    public StatusBarPipelineFlags(Context context, FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
        this.mobileSlot = context.getString(17042152);
        this.wifiSlot = context.getString(17042170);
        this.stackedMobileSlot = context.getString(17042164);
    }

    public final boolean isIconControlledByFlags(String str) {
        return Intrinsics.areEqual(str, this.wifiSlot) || Intrinsics.areEqual(str, this.mobileSlot) || Intrinsics.areEqual(str, this.stackedMobileSlot);
    }

    public final boolean useNewShadeCarrierGroupMobileIcons() {
        return this.featureFlags.isEnabled(Flags.INSTANCE.getNEW_SHADE_CARRIER_GROUP_MOBILE_ICONS());
    }
}
