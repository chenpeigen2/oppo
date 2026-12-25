package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ComposableLambdaImpl$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ComposableLambdaImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$10;
    public /* synthetic */ Object f$11;
    public /* synthetic */ Object f$12;
    public /* synthetic */ Object f$13;
    public /* synthetic */ Object f$14;
    public /* synthetic */ Object f$15;
    public /* synthetic */ Object f$16;
    public /* synthetic */ Object f$17;
    public /* synthetic */ Object f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Object f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ Object f$6;
    public /* synthetic */ Object f$7;
    public /* synthetic */ Object f$8;
    public /* synthetic */ Object f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ComposableLambdaImpl composableLambdaImpl = this.f$0;
        Object obj3 = this.f$1;
        Object obj4 = this.f$2;
        Object obj5 = this.f$3;
        Object obj6 = this.f$4;
        Object obj7 = this.f$5;
        Object obj8 = this.f$6;
        Object obj9 = this.f$7;
        Object obj10 = this.f$8;
        Object obj11 = this.f$9;
        Object obj12 = this.f$10;
        Object obj13 = this.f$11;
        Object obj14 = this.f$12;
        Object obj15 = this.f$13;
        Object obj16 = this.f$14;
        Object obj17 = this.f$15;
        Object obj18 = this.f$16;
        Object obj19 = this.f$17;
        Object obj20 = this.f$18;
        int i = this.f$19;
        int i2 = this.f$20;
        ((Integer) obj2).getClass();
        composableLambdaImpl.invoke(obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, obj12, obj13, obj14, obj15, obj16, obj17, obj18, obj19, obj20, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i) | 1, RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
