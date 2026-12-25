package com.android.systemui.kairos.internal;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.mechanics.impl.Computations$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransactionStore {
    private final ArrayList<Object> storage = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Key {
        public int index;

        public final boolean equals(Object obj) {
            return (obj instanceof Key) && this.index == ((Key) obj).index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.index, "Key(index=", ")");
        }
    }

    public final void clear() {
        this.storage.clear();
    }

    /* renamed from: get-66F5WcU, reason: not valid java name */
    public final Object m5834get66F5WcU(int i) {
        ArrayList<Object> arrayList = this.storage;
        if (i >= 0 && i < arrayList.size()) {
            return arrayList.get(i);
        }
        Computations$$ExternalSyntheticBUOutline0.m("no value for ", ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Key(index=", ")"), " in this transaction");
        return null;
    }

    /* renamed from: put-zJH3bJ4, reason: not valid java name */
    public final int m5835putzJH3bJ4(Object obj) {
        int size = this.storage.size();
        this.storage.add(obj);
        return size;
    }
}
