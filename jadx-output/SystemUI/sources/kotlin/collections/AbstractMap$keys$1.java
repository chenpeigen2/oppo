package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AbstractMap$keys$1 extends AbstractSet {
    public /* synthetic */ AbstractMap this$0;

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractCollection
    public int getSize() {
        return this.this$0.getSize();
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        Iterator<Map.Entry<Object, Object>> it = this.this$0.getEntries().iterator();
        AbstractMap$keys$1$iterator$1 abstractMap$keys$1$iterator$1 = new AbstractMap$keys$1$iterator$1(0);
        abstractMap$keys$1$iterator$1.$entryIterator = it;
        VarHandle.storeStoreFence();
        return abstractMap$keys$1$iterator$1;
    }
}
