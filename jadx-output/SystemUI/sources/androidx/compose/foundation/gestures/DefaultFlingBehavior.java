package androidx.compose.foundation.gestures;

import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.ui.MotionDurationScale;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultFlingBehavior implements ScrollableDefaultFlingBehavior {
    private DecayAnimationSpec flingDecay;
    public int lastAnimationCycleCount;
    private final MotionDurationScale motionDurationScale;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ ScrollScope $this_performFling;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ DefaultFlingBehavior this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(float f, DefaultFlingBehavior defaultFlingBehavior, ScrollScope scrollScope, Continuation continuation) {
            super(2, continuation);
            this.$initialVelocity = f;
            this.this$0 = defaultFlingBehavior;
            this.$this_performFling = scrollScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$initialVelocity, this.this$0, this.$this_performFling, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f;
            Ref$FloatRef ref$FloatRef;
            AnimationState animationState;
            DecayAnimationSpec decayAnimationSpec;
            DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Math.abs(this.$initialVelocity) > 1.0f) {
                    Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
                    ref$FloatRef2.element = this.$initialVelocity;
                    Ref$FloatRef ref$FloatRef3 = new Ref$FloatRef();
                    AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(0.0f, this.$initialVelocity, 28);
                    try {
                        decayAnimationSpec = this.this$0.flingDecay;
                        ScrollScope scrollScope = this.$this_performFling;
                        DefaultFlingBehavior defaultFlingBehavior = this.this$0;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0 = new DefaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0();
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$0 = ref$FloatRef3;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$1 = scrollScope;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$2 = ref$FloatRef2;
                        defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0.f$3 = defaultFlingBehavior;
                        VarHandle.storeStoreFence();
                        this.L$0 = ref$FloatRef2;
                        this.L$1 = animationStateAnimationState$default;
                        this.label = 1;
                    } catch (CancellationException unused) {
                        ref$FloatRef = ref$FloatRef2;
                        animationState = animationStateAnimationState$default;
                        ref$FloatRef.element = ((Number) animationState.getVelocity()).floatValue();
                        f = ref$FloatRef.element;
                        return Boxing.boxFloat(f);
                    }
                    if (SuspendAnimationKt.animateDecay(animationStateAnimationState$default, decayAnimationSpec, false, (Function1) defaultFlingBehavior$performFling$2$$ExternalSyntheticLambda0, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ref$FloatRef = ref$FloatRef2;
                    f = ref$FloatRef.element;
                } else {
                    f = this.$initialVelocity;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                animationState = (AnimationState) this.L$1;
                ref$FloatRef = (Ref$FloatRef) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException unused2) {
                    ref$FloatRef.element = ((Number) animationState.getVelocity()).floatValue();
                    f = ref$FloatRef.element;
                    return Boxing.boxFloat(f);
                }
                f = ref$FloatRef.element;
            }
            return Boxing.boxFloat(f);
        }
    }

    public DefaultFlingBehavior(DecayAnimationSpec decayAnimationSpec, MotionDurationScale motionDurationScale) {
        this.flingDecay = decayAnimationSpec;
        this.motionDurationScale = motionDurationScale;
    }

    public final int getLastAnimationCycleCount() {
        return this.lastAnimationCycleCount;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableDefaultFlingBehavior, androidx.compose.foundation.gestures.FlingBehavior
    public Object performFling(ScrollScope scrollScope, float f, Continuation continuation) {
        this.lastAnimationCycleCount = 0;
        return BuildersKt.withContext(this.motionDurationScale, new AnonymousClass2(f, this, scrollScope, null), continuation);
    }

    public final void setLastAnimationCycleCount(int i) {
        this.lastAnimationCycleCount = i;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableDefaultFlingBehavior
    public void updateDensity(Density density) {
        this.flingDecay = SplineBasedDecayKt.splineBasedDecay(density);
    }

    public /* synthetic */ DefaultFlingBehavior(DecayAnimationSpec decayAnimationSpec) {
        this(decayAnimationSpec, ScrollableKt.getDefaultScrollMotionDurationScale());
    }
}
