package androidx.compose.material3;

import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarHostKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ SnackbarData f$0;
    public /* synthetic */ FadeInFadeOutState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SnackbarData snackbarData = this.f$0;
        FadeInFadeOutState fadeInFadeOutState = this.f$1;
        if (!Intrinsics.areEqual(snackbarData, fadeInFadeOutState.getCurrent())) {
            List<FadeInFadeOutAnimationItem> items = fadeInFadeOutState.getItems();
            SnackbarHostKt$$ExternalSyntheticLambda7 snackbarHostKt$$ExternalSyntheticLambda7 = new SnackbarHostKt$$ExternalSyntheticLambda7();
            snackbarHostKt$$ExternalSyntheticLambda7.f$0 = snackbarData;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsKt.removeAll((List) items, (Function1) snackbarHostKt$$ExternalSyntheticLambda7);
            RecomposeScope scope = fadeInFadeOutState.getScope();
            if (scope != null) {
                ((RecomposeScopeImpl) scope).invalidate();
            }
        }
        return Unit.INSTANCE;
    }
}
