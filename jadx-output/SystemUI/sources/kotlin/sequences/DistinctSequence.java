package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DistinctSequence implements Sequence {
    private final Function1 keySelector;
    private final Sequence source;

    public DistinctSequence(Sequence sequence, Function1 function1) {
        this.source = sequence;
        this.keySelector = function1;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        return new DistinctIterator(this.source.iterator(), this.keySelector);
    }
}
