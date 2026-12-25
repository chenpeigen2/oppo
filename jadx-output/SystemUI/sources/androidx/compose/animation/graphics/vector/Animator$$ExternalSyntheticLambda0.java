package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Animator$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Animator f$0;
    public /* synthetic */ Transition f$1;
    public /* synthetic */ StateVectorConfig f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Animator animator = this.f$0;
        Transition transition = this.f$1;
        StateVectorConfig stateVectorConfig = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).getClass();
        animator.Configure(transition, stateVectorConfig, i, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
