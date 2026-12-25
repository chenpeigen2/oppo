package com.oplus.flashback.manager;

import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class ConfigurationManager$$ExternalSyntheticOutline0 {
    public static void m(String str, String str2, boolean z) {
        LogUtils.d(str2, str + z);
    }

    public static void m(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        LogUtils.e(str, sb.toString());
    }
}
