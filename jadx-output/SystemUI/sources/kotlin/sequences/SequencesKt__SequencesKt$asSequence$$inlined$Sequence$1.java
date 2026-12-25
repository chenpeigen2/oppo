package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 implements Sequence {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_asSequence$inlined;

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.$r8$classId) {
            case 0:
                return (Iterator) this.$this_asSequence$inlined;
            default:
                Object obj = this.$this_asSequence$inlined;
                SequencesKt__SequencesKt$sequenceOf$1$1 sequencesKt__SequencesKt$sequenceOf$1$1 = new SequencesKt__SequencesKt$sequenceOf$1$1();
                sequencesKt__SequencesKt$sequenceOf$1$1.$element = obj;
                sequencesKt__SequencesKt$sequenceOf$1$1._hasNext = true;
                VarHandle.storeStoreFence();
                return sequencesKt__SequencesKt$sequenceOf$1$1;
        }
    }
}
