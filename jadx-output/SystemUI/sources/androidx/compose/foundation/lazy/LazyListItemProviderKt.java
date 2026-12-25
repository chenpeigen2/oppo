package androidx.compose.foundation.lazy;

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
public abstract class LazyListItemProviderKt {
    public static final Function0 rememberLazyListItemProviderLambda(LazyListState lazyListState, Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-343736148, i, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:41)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, (i >> 3) & 14);
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(lazyListState)) || (i & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.Companion.getEmpty()) {
            LazyItemScopeImpl lazyItemScopeImpl = new LazyItemScopeImpl();
            SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy = SnapshotStateKt.referentialEqualityPolicy();
            LazyListItemProviderKt$$ExternalSyntheticLambda0 lazyListItemProviderKt$$ExternalSyntheticLambda0 = new LazyListItemProviderKt$$ExternalSyntheticLambda0();
            lazyListItemProviderKt$$ExternalSyntheticLambda0.f$0 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            State stateDerivedStateOf = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy, lazyListItemProviderKt$$ExternalSyntheticLambda0);
            SnapshotMutationPolicy snapshotMutationPolicyReferentialEqualityPolicy2 = SnapshotStateKt.referentialEqualityPolicy();
            LazyListItemProviderKt$$ExternalSyntheticLambda1 lazyListItemProviderKt$$ExternalSyntheticLambda1 = new LazyListItemProviderKt$$ExternalSyntheticLambda1();
            lazyListItemProviderKt$$ExternalSyntheticLambda1.f$0 = stateDerivedStateOf;
            lazyListItemProviderKt$$ExternalSyntheticLambda1.f$1 = lazyListState;
            lazyListItemProviderKt$$ExternalSyntheticLambda1.f$2 = lazyItemScopeImpl;
            VarHandle.storeStoreFence();
            LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1 lazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1 = new LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1(SnapshotStateKt.derivedStateOf(snapshotMutationPolicyReferentialEqualityPolicy2, lazyListItemProviderKt$$ExternalSyntheticLambda1), State.class, "value", "getValue()Ljava/lang/Object;", 0);
            composer.updateRememberedValue(lazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1);
            objRememberedValue = lazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1;
        }
        KProperty0 kProperty0 = (KProperty0) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return kProperty0;
    }
}
