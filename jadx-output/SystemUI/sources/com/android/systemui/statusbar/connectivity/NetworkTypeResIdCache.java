package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.content.res.Resources;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverrides;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NetworkTypeResIdCache {
    public int cachedResId;
    public boolean isOverridden;
    private Integer lastCarrierId;
    private SignalIcon$MobileIconGroup lastIconGroup;
    private final MobileIconCarrierIdOverrides overrides;

    public NetworkTypeResIdCache(MobileIconCarrierIdOverrides mobileIconCarrierIdOverrides) {
        this.overrides = mobileIconCarrierIdOverrides;
    }

    public final int get(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup, int i, Context context) throws Resources.NotFoundException {
        int overrideFor;
        Integer num = this.lastCarrierId;
        if (num == null || num.intValue() != i || !Intrinsics.areEqual(this.lastIconGroup, signalIcon$MobileIconGroup)) {
            this.lastCarrierId = Integer.valueOf(i);
            this.lastIconGroup = signalIcon$MobileIconGroup;
            String str = signalIcon$MobileIconGroup.name;
            if (((MobileIconCarrierIdOverridesImpl) this.overrides).carrierIdEntryExists(i)) {
                MobileIconCarrierIdOverrides mobileIconCarrierIdOverrides = this.overrides;
                str.getClass();
                overrideFor = ((MobileIconCarrierIdOverridesImpl) mobileIconCarrierIdOverrides).getOverrideFor(i, str, context.getResources());
            } else {
                overrideFor = 0;
            }
            if (overrideFor > 0) {
                this.cachedResId = overrideFor;
                this.isOverridden = true;
            } else {
                this.cachedResId = signalIcon$MobileIconGroup.dataType;
                this.isOverridden = false;
            }
        }
        return this.cachedResId;
    }

    public String toString() {
        return "networkTypeResIdCache={id=" + this.cachedResId + ", isOverridden=" + this.isOverridden + "}";
    }
}
