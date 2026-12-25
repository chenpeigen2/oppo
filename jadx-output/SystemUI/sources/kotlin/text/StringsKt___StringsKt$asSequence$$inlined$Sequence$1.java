package kotlin.text;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StringsKt___StringsKt$asSequence$$inlined$Sequence$1 implements Sequence {
    public /* synthetic */ CharSequence $this_asSequence$inlined;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return StringsKt__StringsKt.iterator(this.$this_asSequence$inlined);
    }
}
