package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ ScrollScope f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ DefaultFlingBehavior f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        ScrollScope scrollScope = this.f$1;
        Ref$FloatRef ref$FloatRef2 = this.f$2;
        DefaultFlingBehavior defaultFlingBehavior = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        float fFloatValue = ((Number) animationScope.getValue()).floatValue() - ref$FloatRef.element;
        float fScrollBy = scrollScope.scrollBy(fFloatValue);
        ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
        ref$FloatRef2.element = ((Number) animationScope.getVelocity()).floatValue();
        if (Math.abs(fFloatValue - fScrollBy) > 0.5f) {
            animationScope.cancelAnimation();
        }
        defaultFlingBehavior.setLastAnimationCycleCount(defaultFlingBehavior.getLastAnimationCycleCount() + 1);
        return Unit.INSTANCE;
    }
}
