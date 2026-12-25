package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CompositionLocal {
    public static final int $stable = 0;
    private final ValueHolder defaultValueHolder;

    public CompositionLocal(Function0 function0) {
        this.defaultValueHolder = new LazyValueHolder(function0);
    }

    public static /* synthetic */ void getCurrent$annotations(Composer composer, int i) {
    }

    public final Object getCurrent(Composer composer, int i) {
        return composer.consume(this);
    }

    public ValueHolder getDefaultValueHolder$runtime() {
        return this.defaultValueHolder;
    }

    public abstract ValueHolder updatedStateOf$runtime(ProvidedValue providedValue, ValueHolder valueHolder);
}
