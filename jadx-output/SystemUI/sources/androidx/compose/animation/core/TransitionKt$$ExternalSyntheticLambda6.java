package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransitionKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Transition f$0;
    public /* synthetic */ Transition.TransitionAnimationState f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ FiniteAnimationSpec f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Transition transition = this.f$0;
        Transition.TransitionAnimationState transitionAnimationState = this.f$1;
        Object obj3 = this.f$2;
        Object obj4 = this.f$3;
        FiniteAnimationSpec finiteAnimationSpec = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).intValue();
        TransitionKt.UpdateInitialAndTargetValues(transition, transitionAnimationState, obj3, obj4, finiteAnimationSpec, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
