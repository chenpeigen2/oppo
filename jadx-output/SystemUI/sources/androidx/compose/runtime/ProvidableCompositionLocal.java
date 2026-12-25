package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ProvidableCompositionLocal<T> extends CompositionLocal {
    public static final int $stable = 0;

    public ProvidableCompositionLocal(Function0 function0) {
        super(function0);
    }

    private final ValueHolder valueHolderOf(ProvidedValue providedValue) {
        if (!providedValue.isDynamic) {
            return providedValue.getCompute$runtime() != null ? new ComputedValueHolder(providedValue.getCompute$runtime()) : providedValue.getState$runtime() != null ? new DynamicValueHolder(providedValue.getState$runtime()) : new StaticValueHolder(providedValue.getEffectiveValue$runtime());
        }
        MutableState state$runtime = providedValue.getState$runtime();
        if (state$runtime == null) {
            Object value = providedValue.getValue();
            SnapshotMutationPolicy mutationPolicy$runtime = providedValue.getMutationPolicy$runtime();
            if (mutationPolicy$runtime == null) {
                mutationPolicy$runtime = SnapshotStateKt.structuralEqualityPolicy();
            }
            state$runtime = SnapshotStateKt.mutableStateOf(value, mutationPolicy$runtime);
        }
        return new DynamicValueHolder(state$runtime);
    }

    public abstract ProvidedValue defaultProvidedValue$runtime(T t);

    public final ProvidedValue provides(T t) {
        return defaultProvidedValue$runtime(t);
    }

    public final ProvidedValue providesComputed(Function1 function1) {
        return new ProvidedValue(this, null, false, null, null, function1, false);
    }

    public final ProvidedValue providesDefault(T t) {
        return defaultProvidedValue$runtime(t).ifNotAlreadyProvided$runtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[PHI: r5
  0x003a: PHI (r5v2 androidx.compose.runtime.DynamicValueHolder) = (r5v5 androidx.compose.runtime.DynamicValueHolder), (r5v6 androidx.compose.runtime.DynamicValueHolder) binds: [B:21:0x004a, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.runtime.CompositionLocal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.runtime.ValueHolder updatedStateOf$runtime(androidx.compose.runtime.ProvidedValue r4, androidx.compose.runtime.ValueHolder r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof androidx.compose.runtime.DynamicValueHolder
            r1 = 0
            if (r0 == 0) goto L18
            boolean r0 = r4.isDynamic
            if (r0 == 0) goto L4d
            r1 = r5
            androidx.compose.runtime.DynamicValueHolder r1 = (androidx.compose.runtime.DynamicValueHolder) r1
            androidx.compose.runtime.MutableState r5 = r1.getState()
            java.lang.Object r0 = r4.getEffectiveValue$runtime()
            r5.setValue(r0)
            goto L4d
        L18:
            boolean r0 = r5 instanceof androidx.compose.runtime.StaticValueHolder
            if (r0 == 0) goto L3c
            boolean r0 = r4.explicitNull
            if (r0 != 0) goto L26
            java.lang.Object r0 = r4.getValue()
            if (r0 == 0) goto L4d
        L26:
            boolean r0 = r4.isDynamic
            if (r0 != 0) goto L4d
            java.lang.Object r0 = r4.getEffectiveValue$runtime()
            androidx.compose.runtime.StaticValueHolder r5 = (androidx.compose.runtime.StaticValueHolder) r5
            java.lang.Object r2 = r5.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L4d
        L3a:
            r1 = r5
            goto L4d
        L3c:
            boolean r0 = r5 instanceof androidx.compose.runtime.ComputedValueHolder
            if (r0 == 0) goto L4d
            kotlin.jvm.functions.Function1 r0 = r4.getCompute$runtime()
            androidx.compose.runtime.ComputedValueHolder r5 = (androidx.compose.runtime.ComputedValueHolder) r5
            kotlin.jvm.functions.Function1 r2 = r5.getCompute()
            if (r0 != r2) goto L4d
            goto L3a
        L4d:
            if (r1 != 0) goto L54
            androidx.compose.runtime.ValueHolder r3 = r3.valueHolderOf(r4)
            return r3
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.ProvidableCompositionLocal.updatedStateOf$runtime(androidx.compose.runtime.ProvidedValue, androidx.compose.runtime.ValueHolder):androidx.compose.runtime.ValueHolder");
    }
}
