package com.android.systemui.statusbar.pipeline.mobile.util;

import android.telephony.TelephonyDisplayInfo;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MobileMappingsProxyImpl implements MobileMappingsProxy {
    @Override // com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy
    public SignalIcon$MobileIconGroup getDefaultIcons(MobileMappings.Config config) {
        return !config.showAtLeast3G ? TelephonyIcons.G : TelephonyIcons.THREE_G;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy
    public String getIconKey(TelephonyDisplayInfo telephonyDisplayInfo) {
        return MobileMappings.getIconKey(telephonyDisplayInfo);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy
    public Map<String, SignalIcon$MobileIconGroup> mapIconSets(MobileMappings.Config config) {
        return MobileMappings.mapIconSets(config);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy
    public String toIconKey(int i) {
        return Integer.toString(i);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy
    public String toIconKeyOverride(int i) {
        return MobileMappings.toDisplayIconKey(i);
    }
}
