package com.android.systemui.statusbar.pipeline.mobile.util;

import android.telephony.TelephonyDisplayInfo;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MobileMappingsProxy {
    SignalIcon$MobileIconGroup getDefaultIcons(MobileMappings.Config config);

    String getIconKey(TelephonyDisplayInfo telephonyDisplayInfo);

    Map<String, SignalIcon$MobileIconGroup> mapIconSets(MobileMappings.Config config);

    String toIconKey(int i);

    String toIconKeyOverride(int i);
}
