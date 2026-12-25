package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotifCollectionCache$dump$1$1 implements Function {
    public static final NotifCollectionCache$dump$1$1 INSTANCE = new NotifCollectionCache$dump$1$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((NotifCollectionCache.CacheEntry) obj).toString();
    }
}
