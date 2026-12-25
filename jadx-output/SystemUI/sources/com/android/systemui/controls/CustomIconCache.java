package com.android.systemui.controls;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CustomIconCache {
    private final Map<String, Icon> cache = new LinkedHashMap();
    private ComponentName currentComponent;

    public final Icon retrieve(ComponentName componentName, String str) {
        Icon icon;
        if (!Intrinsics.areEqual(componentName, this.currentComponent)) {
            return null;
        }
        synchronized (this.cache) {
            icon = this.cache.get(str);
        }
        return icon;
    }

    public final void store(ComponentName componentName, String str, Icon icon) {
        if (!Intrinsics.areEqual(componentName, this.currentComponent)) {
            synchronized (this.cache) {
                this.cache.clear();
            }
            this.currentComponent = componentName;
        }
        synchronized (this.cache) {
            Map<String, Icon> map = this.cache;
            try {
                if (icon != null) {
                    map.put(str, icon);
                } else {
                    map.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
