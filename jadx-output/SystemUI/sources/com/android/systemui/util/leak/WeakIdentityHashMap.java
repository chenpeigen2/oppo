package com.android.systemui.util.leak;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WeakIdentityHashMap {
    public HashMap mMap;
    public ReferenceQueue mRefQueue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CmpWeakReference extends WeakReference {
        public int mHashCode;

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            T t = get();
            return t != 0 && (obj instanceof CmpWeakReference) && ((CmpWeakReference) obj).get() == t;
        }

        public final int hashCode() {
            return this.mHashCode;
        }
    }
}
