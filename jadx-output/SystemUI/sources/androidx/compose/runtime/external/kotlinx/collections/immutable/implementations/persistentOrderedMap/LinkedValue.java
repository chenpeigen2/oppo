package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.EndOfChain;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LinkedValue {
    private final Object next;
    private final Object previous;
    public final Object value;

    public LinkedValue(Object obj, Object obj2, Object obj3) {
        this.value = obj;
        this.previous = obj2;
        this.next = obj3;
    }

    public final boolean getHasNext() {
        return this.next != EndOfChain.INSTANCE;
    }

    public final boolean getHasPrevious() {
        return this.previous != EndOfChain.INSTANCE;
    }

    public final Object getNext() {
        return this.next;
    }

    public final Object getPrevious() {
        return this.previous;
    }

    public final Object getValue() {
        return this.value;
    }

    public final LinkedValue withNext(Object obj) {
        return new LinkedValue(this.value, this.previous, obj);
    }

    public final LinkedValue withPrevious(Object obj) {
        return new LinkedValue(this.value, obj, this.next);
    }

    public final LinkedValue withValue(Object obj) {
        return new LinkedValue(obj, this.previous, this.next);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinkedValue(Object obj) {
        EndOfChain endOfChain = EndOfChain.INSTANCE;
        this(obj, endOfChain, endOfChain);
    }

    public LinkedValue(Object obj, Object obj2) {
        this(obj, obj2, EndOfChain.INSTANCE);
    }
}
