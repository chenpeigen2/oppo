package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComposableLambdaImpl$$ExternalSyntheticLambda14 implements Function2 {
    public /* synthetic */ ComposableLambdaImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposableLambdaImpl composableLambdaImpl = this.f$0;
        Object obj3 = this.f$1;
        Object obj4 = this.f$2;
        Object obj5 = this.f$3;
        Object obj6 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).getClass();
        composableLambdaImpl.invoke(obj3, obj4, obj5, obj6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i) | 1);
        return Unit.INSTANCE;
    }
}
