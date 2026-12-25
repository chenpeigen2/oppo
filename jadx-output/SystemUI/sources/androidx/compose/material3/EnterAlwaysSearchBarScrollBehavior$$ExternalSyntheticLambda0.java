package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f$0;
                EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = (EnterAlwaysSearchBarScrollBehavior) this.f$1;
                Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.f$2;
                AnimationScope animationScope = (AnimationScope) obj;
                float fFloatValue = ((Number) animationScope.getValue()).floatValue() - ref$FloatRef.element;
                float scrollOffset = enterAlwaysSearchBarScrollBehavior.getScrollOffset();
                enterAlwaysSearchBarScrollBehavior.setScrollOffset(scrollOffset + fFloatValue);
                float fAbs = Math.abs(scrollOffset - enterAlwaysSearchBarScrollBehavior.getScrollOffset());
                ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
                ref$FloatRef2.element = ((Number) animationScope.getVelocity()).floatValue();
                if (Math.abs(fFloatValue - fAbs) > 0.5f) {
                    animationScope.cancelAnimation();
                }
                return Unit.INSTANCE;
            default:
                List list = (List) obj;
                return new EnterAlwaysSearchBarScrollBehavior(((Float) list.get(0)).floatValue(), ((Float) list.get(1)).floatValue(), ((Float) list.get(2)).floatValue(), (Function0) this.f$0, ((Boolean) list.get(3)).booleanValue(), (AnimationSpec) this.f$2, (DecayAnimationSpec) this.f$1);
        }
    }
}
