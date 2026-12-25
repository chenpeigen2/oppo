package com.android.wm.shell.hierarchy.updates;

import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HierarchyChangeFlags extends BitSet {
    public HierarchyChangeFlags(int... iArr) {
        for (int i : iArr) {
            set(i);
        }
    }

    public final <T> void compareAndSet(T t, T t2, int i) {
        if (Intrinsics.areEqual(t, t2)) {
            return;
        }
        set(i);
    }

    public final boolean isOnlyChildrenChange() {
        return cardinality() == 1 && get(3);
    }
}
