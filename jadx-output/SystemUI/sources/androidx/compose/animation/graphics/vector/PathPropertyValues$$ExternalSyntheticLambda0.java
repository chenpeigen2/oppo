package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PathPropertyValues$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.f$0;
        Transition.Segment segment = (Transition.Segment) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        composer.startReplaceGroup(2115989621);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2115989621, iIntValue, -1, "androidx.compose.animation.graphics.vector.PathPropertyValues.createState.<anonymous> (Animator.kt:232)");
        }
        FiniteAnimationSpec finiteAnimationSpecTween$default = AnimationSpecKt.tween$default(i, 0, EasingKt.getLinearEasing(), 2);
        if (!((Boolean) segment.getTargetState()).booleanValue()) {
            finiteAnimationSpecTween$default = AnimatorAnimationSpecsKt.reversed(finiteAnimationSpecTween$default, i);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return finiteAnimationSpecTween$default;
    }
}
