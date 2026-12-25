package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InfiniteTransition$run$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ InfiniteTransition f$1;
    public /* synthetic */ Ref$FloatRef f$2;
    public /* synthetic */ CoroutineScope f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        InfiniteTransition infiniteTransition = this.f$1;
        Ref$FloatRef ref$FloatRef = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        long jLongValue = ((Long) obj).longValue();
        State state = (State) mutableState.getValue();
        long jLongValue2 = state != null ? ((Number) state.getValue()).longValue() : jLongValue;
        if (infiniteTransition.startTimeNanos == Long.MIN_VALUE || ref$FloatRef.element != SuspendAnimationKt.getDurationScale(coroutineScope.getCoroutineContext())) {
            infiniteTransition.startTimeNanos = jLongValue;
            MutableVector mutableVector = infiniteTransition._animations;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i = 0; i < size; i++) {
                ((InfiniteTransition.TransitionAnimationState) objArr[i]).startOnTheNextFrame = true;
            }
            ref$FloatRef.element = SuspendAnimationKt.getDurationScale(coroutineScope.getCoroutineContext());
        }
        float f = ref$FloatRef.element;
        if (f == 0.0f) {
            MutableVector mutableVector2 = infiniteTransition._animations;
            Object[] objArr2 = mutableVector2.content;
            int size2 = mutableVector2.getSize();
            for (int i2 = 0; i2 < size2; i2++) {
                ((InfiniteTransition.TransitionAnimationState) objArr2[i2]).skipToEnd$animation_core();
            }
        } else {
            InfiniteTransition.access$onFrame(infiniteTransition, (long) ((jLongValue2 - infiniteTransition.startTimeNanos) / f));
        }
        return Unit.INSTANCE;
    }
}
