package com.oplus.keyguard.util;

import com.oplus.content.OplusFeatureConfigManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class FeatureOption$isCompactWindowMode$2$$ExternalSyntheticOutline0 {
    public static Boolean m(String str) {
        return Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature(str));
    }
}
