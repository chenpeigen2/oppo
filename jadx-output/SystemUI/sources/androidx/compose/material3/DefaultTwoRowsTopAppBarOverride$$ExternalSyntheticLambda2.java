package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultTwoRowsTopAppBarOverride$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ DefaultTwoRowsTopAppBarOverride f$0;
    public /* synthetic */ TwoRowsTopAppBarOverrideScope f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DefaultTwoRowsTopAppBarOverride defaultTwoRowsTopAppBarOverride = this.f$0;
        TwoRowsTopAppBarOverrideScope twoRowsTopAppBarOverrideScope = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        defaultTwoRowsTopAppBarOverride.TwoRowsTopAppBar(twoRowsTopAppBarOverrideScope, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
