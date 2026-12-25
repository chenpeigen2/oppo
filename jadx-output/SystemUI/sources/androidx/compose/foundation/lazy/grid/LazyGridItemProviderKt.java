package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyGridItemProviderKt {
    public static final Function0 rememberLazyGridItemProviderLambda(LazyGridState lazyGridState, Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1898306282, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridItemProviderLambda (LazyGridItemProvider.kt:40)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, (i >> 3) & 14);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyGridState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy = SnapshotStateKt.referentialEqualityPolicy();
            LazyGridItemProviderKt$$ExternalSyntheticLambda0 lazyGridItemProviderKt$$ExternalSyntheticLambda0 = new LazyGridItemProviderKt$$ExternalSyntheticLambda0();
            lazyGridItemProviderKt$$ExternalSyntheticLambda0.f$0 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            State stateDerivedStateOf = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy, lazyGridItemProviderKt$$ExternalSyntheticLambda0);
            SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy2 = SnapshotStateKt.referentialEqualityPolicy();
            LazyGridItemProviderKt$$ExternalSyntheticLambda1 lazyGridItemProviderKt$$ExternalSyntheticLambda1 = new LazyGridItemProviderKt$$ExternalSyntheticLambda1();
            lazyGridItemProviderKt$$ExternalSyntheticLambda1.f$0 = stateDerivedStateOf;
            lazyGridItemProviderKt$$ExternalSyntheticLambda1.f$1 = lazyGridState;
            VarHandle.storeStoreFence();
            LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1 lazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1 = new LazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1(SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy2, lazyGridItemProviderKt$$ExternalSyntheticLambda1), State.class, "value", "getValue()Ljava/lang/Object;", 0);
            composer.updateRememberedValue(lazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1);
            objRememberedValue = lazyGridItemProviderKt$rememberLazyGridItemProviderLambda$1$1;
        }
        KProperty0 kProperty0 = (KProperty0) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return kProperty0;
    }
}
