package com.android.systemui.headline.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.material3.MotionScheme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class HeadlineImplKt$DotIndicator$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $alpha;
    final /* synthetic */ boolean $isShown;
    final /* synthetic */ MotionScheme $motionScheme;
    final /* synthetic */ Animatable $scale;
    float F$0;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineImplKt$DotIndicator$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Animatable $alpha;
        final /* synthetic */ MotionScheme $motionScheme;
        final /* synthetic */ float $targetValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Animatable animatable, float f, MotionScheme motionScheme, Continuation continuation) {
            super(2, continuation);
            this.$alpha = animatable;
            this.$targetValue = f;
            this.$motionScheme = motionScheme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$alpha, this.$targetValue, this.$motionScheme, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatable = this.$alpha;
                Float fBoxFloat = Boxing.boxFloat(this.$targetValue);
                FiniteAnimationSpec finiteAnimationSpecDefaultEffectsSpec = this.$motionScheme.defaultEffectsSpec();
                this.label = 1;
                if (Animatable.animateTo$default(animatable, fBoxFloat, finiteAnimationSpecDefaultEffectsSpec, null, null, this, 12) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadlineImplKt$DotIndicator$1$1(boolean z, Animatable animatable, MotionScheme motionScheme, Animatable animatable2, Continuation continuation) {
        super(2, continuation);
        this.$isShown = z;
        this.$scale = animatable;
        this.$motionScheme = motionScheme;
        this.$alpha = animatable2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HeadlineImplKt$DotIndicator$1$1 headlineImplKt$DotIndicator$1$1 = new HeadlineImplKt$DotIndicator$1$1(this.$isShown, this.$scale, this.$motionScheme, this.$alpha, continuation);
        headlineImplKt$DotIndicator$1$1.L$0 = obj;
        return headlineImplKt$DotIndicator$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HeadlineImplKt$DotIndicator$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z = this.$isShown;
            float f = HeadlineImplKt.HeadlineHeight;
            float f2 = z ? 1.0f : 0.0f;
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$alpha, f2, this.$motionScheme, null), 3);
            Animatable animatable = this.$scale;
            Float fBoxFloat = Boxing.boxFloat(f2);
            FiniteAnimationSpec finiteAnimationSpecDefaultSpatialSpec = this.$motionScheme.defaultSpatialSpec();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.F$0 = f2;
            this.label = 1;
            if (Animatable.animateTo$default(animatable, fBoxFloat, finiteAnimationSpecDefaultSpatialSpec, null, null, this, 12) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
