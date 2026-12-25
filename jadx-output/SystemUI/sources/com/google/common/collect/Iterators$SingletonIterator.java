package com.google.common.collect;

import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Iterators$SingletonIterator extends UnmodifiableIterator {
    public boolean done;
    public Object value;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.done;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.done) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        this.done = true;
        return this.value;
    }
}
