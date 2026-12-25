package com.android.systemui.common.buffer;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RingBuffer implements Iterable, KMappedMarker {
    private final List<Object> buffer;
    private final Function0 factory;
    public final int maxSize;
    public long omega;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.buffer.RingBuffer$iterator$1, reason: invalid class name */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public int position;
        public /* synthetic */ RingBuffer this$0;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.position < this.this$0.getSize();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.position >= this.this$0.getSize()) {
                Regex$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Object obj = this.this$0.get(this.position);
            this.position++;
            return obj;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public RingBuffer(int i, Function0 function0) {
        this.maxSize = i;
        this.factory = function0;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(null);
        }
        this.buffer = arrayList;
    }

    public final Object advance() {
        long j = this.omega;
        int i = (int) (j % this.maxSize);
        this.omega = j + 1;
        Object obj = this.buffer.get(i);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.factory.invoke();
        this.buffer.set(i, objInvoke);
        return objInvoke;
    }

    public final void clear() {
        this.omega = 0L;
        Collections.fill(this.buffer, null);
    }

    public final Object get(int i) {
        if (i < 0 || i >= getSize()) {
            EmptyList$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Index ", " is out of bounds"));
            return null;
        }
        Object obj = this.buffer.get((int) ((Math.max(this.omega, this.maxSize) + i) % this.maxSize));
        obj.getClass();
        return obj;
    }

    public final int getSize() {
        long j = this.omega;
        int i = this.maxSize;
        return j < ((long) i) ? (int) j : i;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
