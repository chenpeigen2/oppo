package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CollectionsKt__IteratorsJVMKt extends CollectionsKt__IterablesKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.CollectionsKt__IteratorsJVMKt$iterator$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Iterator, KMappedMarker {
        public /* synthetic */ Enumeration $this_iterator;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.$this_iterator.hasMoreElements();
        }

        @Override // java.util.Iterator
        public final Object next() {
            return this.$this_iterator.nextElement();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final <T> Iterator<T> iterator(Enumeration<T> enumeration) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_iterator = enumeration;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
