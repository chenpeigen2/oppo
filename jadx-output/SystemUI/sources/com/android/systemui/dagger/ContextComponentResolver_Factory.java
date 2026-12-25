package com.android.systemui.dagger;

import dagger.internal.Factory;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ContextComponentResolver_Factory implements Factory {
    public static ContextComponentResolver newInstance(Map map, Map map2, Map map3, Map map4) {
        return new ContextComponentResolver(map, map2, map3, map4);
    }
}
