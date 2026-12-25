package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda21 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Ref$FloatRef f$2;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$FloatRef ref$FloatRef = this.f$0;
                TopAppBarState topAppBarState = (TopAppBarState) this.f$1;
                Ref$FloatRef ref$FloatRef2 = this.f$2;
                AnimationScope animationScope = (AnimationScope) obj;
                float fFloatValue = ((Number) animationScope.getValue()).floatValue() - ref$FloatRef.element;
                float heightOffset = topAppBarState.getHeightOffset();
                topAppBarState.setHeightOffset(heightOffset + fFloatValue);
                float fAbs = Math.abs(heightOffset - topAppBarState.getHeightOffset());
                ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
                ref$FloatRef2.element = ((Number) animationScope.getVelocity()).floatValue();
                if (Math.abs(fFloatValue - fAbs) > 0.5f) {
                    animationScope.cancelAnimation();
                }
                break;
            default:
                Ref$FloatRef ref$FloatRef3 = this.f$0;
                BottomAppBarState bottomAppBarState = (BottomAppBarState) this.f$1;
                Ref$FloatRef ref$FloatRef4 = this.f$2;
                AnimationScope animationScope2 = (AnimationScope) obj;
                float fFloatValue2 = ((Number) animationScope2.getValue()).floatValue() - ref$FloatRef3.element;
                BottomAppBarStateImpl bottomAppBarStateImpl = (BottomAppBarStateImpl) bottomAppBarState;
                float heightOffset2 = bottomAppBarStateImpl.getHeightOffset();
                bottomAppBarStateImpl.setHeightOffset(heightOffset2 + fFloatValue2);
                float fAbs2 = Math.abs(heightOffset2 - bottomAppBarStateImpl.getHeightOffset());
                ref$FloatRef3.element = ((Number) animationScope2.getValue()).floatValue();
                ref$FloatRef4.element = ((Number) animationScope2.getVelocity()).floatValue();
                if (Math.abs(fFloatValue2 - fAbs2) > 0.5f) {
                    animationScope2.cancelAnimation();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
