package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class UpdatableAnimationState$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ UpdatableAnimationState f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UpdatableAnimationState updatableAnimationState = this.f$0;
        Function1 function1 = this.f$1;
        ((Long) obj).longValue();
        float f = updatableAnimationState.value;
        updatableAnimationState.value = 0.0f;
        function1.invoke(Float.valueOf(f));
        return Unit.INSTANCE;
    }
}
