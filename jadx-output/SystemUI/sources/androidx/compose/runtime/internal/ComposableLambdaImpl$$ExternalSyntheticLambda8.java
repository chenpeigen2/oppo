package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ComposableLambdaImpl$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ ComposableLambdaImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposableLambdaImpl composableLambdaImpl = this.f$0;
        Object obj3 = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        composableLambdaImpl.invoke(obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i) | 1);
        return Unit.INSTANCE;
    }
}
