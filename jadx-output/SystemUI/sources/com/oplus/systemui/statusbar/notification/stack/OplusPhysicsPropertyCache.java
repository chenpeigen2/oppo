package com.oplus.systemui.statusbar.notification.stack;

import android.util.Property;
import android.view.View;
import androidx.collection.LruCache;
import com.android.systemui.statusbar.notification.OplusPhysicsProperty;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsPropertyCache {
    public static final OplusPhysicsPropertyCache INSTANCE = new OplusPhysicsPropertyCache();
    private static final Lazy lruCache$delegate = LazyKt__LazyJVMKt.lazy(new OplusPhysicsPropertyCache$$ExternalSyntheticLambda0());

    private final LruCache getLruCache() {
        return (LruCache) lruCache$delegate.getValue();
    }

    public final void clear() {
        getLruCache().trimToSize(-1);
    }

    public final OplusPhysicsProperty getOrCreate(int i, Property<View, Float> property, float f) {
        int iHashCode = (Float.hashCode(f) * 31) + Integer.hashCode(i);
        OplusPhysicsProperty oplusPhysicsProperty = (OplusPhysicsProperty) getLruCache().get(Integer.valueOf(iHashCode));
        if (oplusPhysicsProperty != null) {
            return oplusPhysicsProperty;
        }
        OplusPhysicsProperty oplusPhysicsProperty2 = new OplusPhysicsProperty(i, property, f);
        INSTANCE.getLruCache().put(Integer.valueOf(iHashCode), oplusPhysicsProperty2);
        return oplusPhysicsProperty2;
    }
}
