package com.oplus.systemui.statusbar.notification.helper;

import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class HelperExtManager {
    public final Map mHelpers = new HashMap();
    public final Map mExts = new HashMap();

    public Map<Class<?>, Object> getExts() {
        return this.mExts;
    }

    public Map<Class<?>, Object> getHelpers() {
        return this.mHelpers;
    }
}
