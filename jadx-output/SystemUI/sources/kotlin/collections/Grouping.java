package kotlin.collections;

import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Grouping {
    Object keyOf(Object obj);

    Iterator<Object> sourceIterator();
}
