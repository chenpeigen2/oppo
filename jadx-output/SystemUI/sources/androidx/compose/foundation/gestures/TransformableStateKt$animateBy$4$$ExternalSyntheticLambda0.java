package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TransformableStateKt$animateBy$4$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ TransformScope f$1;
    public /* synthetic */ long f$2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17, types: [T, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$0;
                TransformScope transformScope = this.f$1;
                AnimationScope animationScope = (AnimationScope) obj;
                ((DefaultTransformableState$transformScope$1) transformScope).m258transformByWithCentroidIEwrmTk(this.f$2, ((AnimationData) ref$ObjectRef.element).getZoom() == 0.0f ? 1.0f : ((AnimationData) animationScope.getValue()).getZoom() / ((AnimationData) ref$ObjectRef.element).getZoom(), Offset.m2834minusMKHz9U(((AnimationData) animationScope.getValue()).m251getOffsetF1C5BW0(), ((AnimationData) ref$ObjectRef.element).m251getOffsetF1C5BW0()), ((AnimationData) animationScope.getValue()).getDegrees() - ((AnimationData) ref$ObjectRef.element).getDegrees());
                ref$ObjectRef.element = animationScope.getValue();
                break;
            default:
                Ref$LongRef ref$LongRef = (Ref$LongRef) this.f$0;
                AnimationScope animationScope2 = (AnimationScope) obj;
                TransformScope.m337transformByWithCentroidIEwrmTk$default(this.f$1, this.f$2, 0.0f, Offset.m2834minusMKHz9U(((Offset) animationScope2.getValue()).packedValue, ref$LongRef.element), 0.0f, 10);
                ref$LongRef.element = ((Offset) animationScope2.getValue()).packedValue;
                break;
        }
        return Unit.INSTANCE;
    }
}
