package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransformableStateKt$animateZoomBy$4$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ TransformScope f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$FloatRef ref$FloatRef = this.f$0;
                AnimationScope animationScope = (AnimationScope) obj;
                TransformScope.m337transformByWithCentroidIEwrmTk$default(this.f$1, this.f$2, ref$FloatRef.element == 0.0f ? 1.0f : ((Number) animationScope.getValue()).floatValue() / ref$FloatRef.element, 0L, 0.0f, 12);
                ref$FloatRef.element = ((Number) animationScope.getValue()).floatValue();
                break;
            default:
                Ref$FloatRef ref$FloatRef2 = this.f$0;
                AnimationScope animationScope2 = (AnimationScope) obj;
                TransformScope.m337transformByWithCentroidIEwrmTk$default(this.f$1, this.f$2, 0.0f, 0L, ((Number) animationScope2.getValue()).floatValue() - ref$FloatRef2.element, 6);
                ref$FloatRef2.element = ((Number) animationScope2.getValue()).floatValue();
                break;
        }
        return Unit.INSTANCE;
    }
}
