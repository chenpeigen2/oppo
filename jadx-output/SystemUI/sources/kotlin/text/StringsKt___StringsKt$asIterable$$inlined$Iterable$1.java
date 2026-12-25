package kotlin.text;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StringsKt___StringsKt$asIterable$$inlined$Iterable$1 implements Iterable, KMappedMarker {
    public /* synthetic */ CharSequence $this_asIterable$inlined;

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return StringsKt__StringsKt.iterator(this.$this_asIterable$inlined);
    }
}
