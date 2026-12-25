package kotlin.sequences;

import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;
import java.util.TreeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SequencesKt___SequencesJvmKt extends SequencesKt__SequencesKt {
    public static final <R> Sequence filterIsInstance(Sequence sequence, Class<R> cls) {
        SequencesKt___SequencesJvmKt$$ExternalSyntheticLambda0 sequencesKt___SequencesJvmKt$$ExternalSyntheticLambda0 = new SequencesKt___SequencesJvmKt$$ExternalSyntheticLambda0();
        sequencesKt___SequencesJvmKt$$ExternalSyntheticLambda0.f$0 = cls;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.filter(sequence, sequencesKt___SequencesJvmKt$$ExternalSyntheticLambda0);
    }

    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(Sequence sequence, C c, Class<R> cls) {
        for (Object obj : sequence) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(Sequence sequence) {
        return (SortedSet) SequencesKt___SequencesKt.toCollection(sequence, new TreeSet());
    }

    public static final <T> SortedSet<T> toSortedSet(Sequence sequence, Comparator<? super T> comparator) {
        return (SortedSet) SequencesKt___SequencesKt.toCollection(sequence, new TreeSet(comparator));
    }
}
