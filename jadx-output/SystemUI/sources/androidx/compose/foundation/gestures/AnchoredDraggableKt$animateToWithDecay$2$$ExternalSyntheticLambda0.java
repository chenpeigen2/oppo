package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnchoredDraggableKt$animateToWithDecay$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Ref$FloatRef f$1;
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 f$2;
    public /* synthetic */ Ref$FloatRef f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f$2;
        Ref$FloatRef ref$FloatRef2 = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        if ((((Number) animationScope.getValue()).floatValue() >= f || ref$FloatRef.element <= f) && (((Number) animationScope.getValue()).floatValue() <= f || ref$FloatRef.element >= f)) {
            anchoredDraggableState$anchoredDragScope$1.dragTo(((Number) animationScope.getValue()).floatValue(), ((Number) animationScope.getVelocity()).floatValue());
            ref$FloatRef2.element = ((Number) animationScope.getVelocity()).floatValue();
            ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
        } else {
            float fFloatValue = ((Number) animationScope.getValue()).floatValue();
            float f2 = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
            if (f == 0.0f) {
                f = 0.0f;
            } else if (f <= 0.0f ? fFloatValue >= f : fFloatValue <= f) {
                f = fFloatValue;
            }
            anchoredDraggableState$anchoredDragScope$1.dragTo(f, ((Number) animationScope.getVelocity()).floatValue());
            ref$FloatRef2.element = Float.isNaN(((Number) animationScope.getVelocity()).floatValue()) ? 0.0f : ((Number) animationScope.getVelocity()).floatValue();
            ref$FloatRef.element = f;
            animationScope.cancelAnimation();
        }
        return Unit.INSTANCE;
    }
}
