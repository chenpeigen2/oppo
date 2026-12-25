package kotlin.jvm.internal;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ArrayIteratorKt {
    public static final <T> Iterator<T> iterator(T[] tArr) {
        return new ArrayIterator(tArr);
    }
}
