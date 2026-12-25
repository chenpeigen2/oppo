package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class CollectionsKt__IteratorsKt extends CollectionsKt__IteratorsJVMKt {
    public static final <T> void forEach(Iterator<? extends T> it, Function1 function1) {
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public static final <T> Iterator<IndexedValue> withIndex(Iterator<? extends T> it) {
        return new IndexingIterator(it);
    }
}
