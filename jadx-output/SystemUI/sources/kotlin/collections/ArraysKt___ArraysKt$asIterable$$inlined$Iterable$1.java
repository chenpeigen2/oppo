package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1 implements Iterable, KMappedMarker {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_asIterable$inlined;

    public /* synthetic */ ArraysKt___ArraysKt$asIterable$$inlined$Iterable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return ArrayIteratorKt.iterator((Object[]) this.$this_asIterable$inlined);
            case 1:
                return ArrayIteratorsKt.iterator((byte[]) this.$this_asIterable$inlined);
            case 2:
                return ArrayIteratorsKt.iterator((short[]) this.$this_asIterable$inlined);
            case 3:
                return ArrayIteratorsKt.iterator((int[]) this.$this_asIterable$inlined);
            case 4:
                return ArrayIteratorsKt.iterator((long[]) this.$this_asIterable$inlined);
            case 5:
                return ArrayIteratorsKt.iterator((float[]) this.$this_asIterable$inlined);
            case 6:
                return ArrayIteratorsKt.iterator((double[]) this.$this_asIterable$inlined);
            case 7:
                return ArrayIteratorsKt.iterator((boolean[]) this.$this_asIterable$inlined);
            default:
                return ArrayIteratorsKt.iterator((char[]) this.$this_asIterable$inlined);
        }
    }
}
