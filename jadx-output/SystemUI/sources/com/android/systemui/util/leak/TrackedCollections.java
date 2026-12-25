package com.android.systemui.util.leak;

import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TrackedCollections {
    public final WeakIdentityHashMap mCollections;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CollectionState {
        public int halfwayCount;
        public int lastCount;
        public long startUptime;
    }

    public TrackedCollections() {
        WeakIdentityHashMap weakIdentityHashMap = new WeakIdentityHashMap();
        weakIdentityHashMap.mMap = new HashMap();
        weakIdentityHashMap.mRefQueue = new ReferenceQueue();
        VarHandle.storeStoreFence();
        this.mCollections = weakIdentityHashMap;
    }
}
