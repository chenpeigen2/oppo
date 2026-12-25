package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModeTileGridKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        boolean z = this.f$1;
        LazyGridScope lazyGridScope = (LazyGridScope) obj;
        int size = ((List) state.getValue()).size();
        ModeTileGridKt$$ExternalSyntheticLambda2 modeTileGridKt$$ExternalSyntheticLambda2 = new ModeTileGridKt$$ExternalSyntheticLambda2();
        modeTileGridKt$$ExternalSyntheticLambda2.f$0 = state;
        VarHandle.storeStoreFence();
        ModeTileGridKt$$ExternalSyntheticLambda3 modeTileGridKt$$ExternalSyntheticLambda3 = new ModeTileGridKt$$ExternalSyntheticLambda3();
        modeTileGridKt$$ExternalSyntheticLambda3.f$0 = z;
        modeTileGridKt$$ExternalSyntheticLambda3.f$1 = state;
        VarHandle.storeStoreFence();
        lazyGridScope.items(size, modeTileGridKt$$ExternalSyntheticLambda2, null, LazyGridScope.AnonymousClass1.INSTANCE, ComposableLambdaKt.composableLambdaInstance(9169067, true, modeTileGridKt$$ExternalSyntheticLambda3));
        return Unit.INSTANCE;
    }
}
