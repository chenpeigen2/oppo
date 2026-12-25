package kotlin.collections;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SlidingWindowKt$windowedSequence$$inlined$Sequence$1 implements Sequence {
    public /* synthetic */ boolean $partialWindows$inlined;
    public /* synthetic */ boolean $reuseBuffer$inlined;
    public /* synthetic */ int $size$inlined;
    public /* synthetic */ int $step$inlined;
    public /* synthetic */ Sequence $this_windowedSequence$inlined;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return SlidingWindowKt.windowedIterator(this.$this_windowedSequence$inlined.iterator(), this.$size$inlined, this.$step$inlined, this.$partialWindows$inlined, this.$reuseBuffer$inlined);
    }
}
