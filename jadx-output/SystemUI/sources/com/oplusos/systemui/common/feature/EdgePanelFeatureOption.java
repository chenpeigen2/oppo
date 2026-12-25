package com.oplusos.systemui.common.feature;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EdgePanelFeatureOption {
    public static final ArrayList APP_FEATURE_CACHE_LIST = new ArrayList(Arrays.asList("com.oplus.smartsidebar.default.off", "com.oplus.smartsidebar_disable", "com.oplus.smartsidebar.light_os"));

    public static ArrayList<String> getAppFeatureCacheList() {
        return APP_FEATURE_CACHE_LIST;
    }
}
