package okio;

import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import okio.Options;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TypedOptions extends AbstractList implements RandomAccess {
    public static final Companion Companion = new Companion();
    private final List<Object> list;
    private final Options options;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public final <T> TypedOptions of(Iterable<? extends T> iterable, Function1 function1) {
            List list = CollectionsKt___CollectionsKt.toList(iterable);
            Options.Companion companion = Options.Companion;
            int size = list.size();
            ByteString[] byteStringArr = new ByteString[size];
            for (int i = 0; i < size; i++) {
                byteStringArr[i] = function1.invoke(list.get(i));
            }
            return new TypedOptions(list, companion.of(byteStringArr));
        }
    }

    public TypedOptions(List<Object> list, Options options) {
        this.options = options;
        List<Object> list2 = CollectionsKt___CollectionsKt.toList(list);
        this.list = list2;
        if (list2.size() == options.getSize()) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        throw null;
    }

    public static final <T> TypedOptions of(Iterable<? extends T> iterable, Function1 function1) {
        return Companion.of(iterable, function1);
    }

    @Override // java.util.List
    public Object get(int i) {
        return this.list.get(i);
    }

    public final List<Object> getList$external__okio__android_common__okio_lib() {
        return this.list;
    }

    public final Options getOptions$external__okio__android_common__okio_lib() {
        return this.options;
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.list.size();
    }
}
