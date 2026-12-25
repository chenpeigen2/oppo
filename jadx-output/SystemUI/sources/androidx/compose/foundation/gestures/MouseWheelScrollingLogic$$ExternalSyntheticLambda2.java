package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MouseWheelScrollingLogic$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ MouseWheelScrollingLogic f$1;
    public /* synthetic */ ScrollingLogic$nestedScrollScope$1 f$2;
    public /* synthetic */ MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        MouseWheelScrollingLogic mouseWheelScrollingLogic = this.f$1;
        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = this.f$2;
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 mouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0 = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        float fFloatValue = ((Number) animationScope.getValue()).floatValue() - ref$FloatRef.element;
        if (!MouseWheelScrollingLogicKt.access$isLowScrollingDelta(fFloatValue)) {
            if (!MouseWheelScrollingLogicKt.access$isLowScrollingDelta(fFloatValue - mouseWheelScrollingLogic.dispatchMouseWheelScroll(scrollingLogic$nestedScrollScope$1, fFloatValue))) {
                animationScope.cancelAnimation();
                return Unit.INSTANCE;
            }
            ref$FloatRef.element += fFloatValue;
        }
        if (((Boolean) mouseWheelScrollingLogic$dispatchMouseWheelScroll$3$$ExternalSyntheticLambda0.invoke(Float.valueOf(ref$FloatRef.element))).booleanValue()) {
            animationScope.cancelAnimation();
        }
        return Unit.INSTANCE;
    }
}
