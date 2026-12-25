package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ProvidedValue {
    public boolean canOverride = true;
    private final CompositionLocal compositionLocal;
    private final Function1 compute;
    public final boolean explicitNull;
    public final boolean isDynamic;
    private final SnapshotMutationPolicy mutationPolicy;
    private final Object providedValue;
    private final MutableState state;

    public ProvidedValue(CompositionLocal compositionLocal, Object obj, boolean z, SnapshotMutationPolicy snapshotMutationPolicy, MutableState mutableState, Function1 function1, boolean z2) {
        this.compositionLocal = compositionLocal;
        this.explicitNull = z;
        this.mutationPolicy = snapshotMutationPolicy;
        this.state = mutableState;
        this.compute = function1;
        this.isDynamic = z2;
        this.providedValue = obj;
    }

    public static /* synthetic */ void getEffectiveValue$runtime$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    public final boolean getCanOverride() {
        return this.canOverride;
    }

    public final CompositionLocal getCompositionLocal() {
        return this.compositionLocal;
    }

    public final Function1 getCompute$runtime() {
        return this.compute;
    }

    public final Object getEffectiveValue$runtime() {
        if (this.explicitNull) {
            return null;
        }
        MutableState mutableState = this.state;
        if (mutableState != null) {
            return mutableState.getValue();
        }
        Object obj = this.providedValue;
        if (obj != null) {
            return obj;
        }
        ComposerKt.composeRuntimeError("Unexpected form of a provided value");
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }

    public final SnapshotMutationPolicy getMutationPolicy$runtime() {
        return this.mutationPolicy;
    }

    public final MutableState getState$runtime() {
        return this.state;
    }

    public final Object getValue() {
        return this.providedValue;
    }

    public final ProvidedValue ifNotAlreadyProvided$runtime() {
        this.canOverride = false;
        return this;
    }
}
