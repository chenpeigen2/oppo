package kotlin.jvm.optionals;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class OptionalsKt {
    public static final <T> Sequence asSequence(Optional<? extends T> optional) {
        return optional.isPresent() ? SequencesKt__SequencesKt.sequenceOf(optional.get()) : SequencesKt__SequencesKt.emptySequence();
    }

    public static final <T> T getOrDefault(Optional<? extends T> optional, T t) {
        return optional.isPresent() ? optional.get() : t;
    }

    public static final <T> T getOrElse(Optional<? extends T> optional, Function0 function0) {
        return optional.isPresent() ? optional.get() : (T) function0.invoke();
    }

    public static final <T> T getOrNull(Optional<T> optional) {
        return optional.orElse(null);
    }

    public static final <T, C extends Collection<? super T>> C toCollection(Optional<T> optional, C c) {
        if (optional.isPresent()) {
            c.add(optional.get());
        }
        return c;
    }

    public static final <T> List<T> toList(Optional<? extends T> optional) {
        return optional.isPresent() ? CollectionsKt__CollectionsJVMKt.listOf(optional.get()) : CollectionsKt__CollectionsKt.emptyList();
    }

    public static final <T> Set<T> toSet(Optional<? extends T> optional) {
        return optional.isPresent() ? SetsKt__SetsJVMKt.setOf(optional.get()) : SetsKt__SetsKt.emptySet();
    }
}
