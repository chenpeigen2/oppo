package com.oplusos.systemui.common.util;

import android.util.SparseArray;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SafeSparseArray extends SparseArray {
    private final Object lock = new Object();

    @Override // android.util.SparseArray
    public final void clear() {
        synchronized (this.lock) {
            super.clear();
        }
    }

    @Override // android.util.SparseArray
    public final Object get(int i) {
        Object obj;
        synchronized (this.lock) {
            obj = super.get(i);
        }
        return obj;
    }

    @Override // android.util.SparseArray
    public final void put(int i, Object obj) {
        synchronized (this.lock) {
            super.put(i, obj);
        }
    }
}
