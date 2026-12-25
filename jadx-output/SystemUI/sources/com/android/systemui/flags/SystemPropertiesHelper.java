package com.android.systemui.flags;

import android.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SystemPropertiesHelper {
    public void erase(String str) {
        set(str, "");
    }

    public String get(String str) {
        return SystemProperties.get(str);
    }

    public boolean getBoolean(String str, boolean z) {
        return SystemProperties.getBoolean(str, z);
    }

    public void set(String str, int i) {
        set(str, String.valueOf(i));
    }

    public void setBoolean(String str, boolean z) {
        SystemProperties.set(str, z ? "1" : "0");
    }

    public String get(String str, String str2) {
        return SystemProperties.get(str, str2);
    }

    public void set(String str, String str2) {
        SystemProperties.set(str, str2);
    }
}
