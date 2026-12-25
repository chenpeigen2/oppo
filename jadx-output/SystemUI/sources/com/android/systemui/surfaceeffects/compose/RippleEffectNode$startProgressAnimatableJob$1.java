package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class RippleEffectNode$startProgressAnimatableJob$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ RippleEffectNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RippleEffectNode$startProgressAnimatableJob$1(RippleEffectNode rippleEffectNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = rippleEffectNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RippleEffectNode$startProgressAnimatableJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RippleEffectNode$startProgressAnimatableJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RippleEffectNode$startProgressAnimatableJob$1 rippleEffectNode$startProgressAnimatableJob$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable Animatable = AnimatableKt.Animatable(0.0f, 0.01f);
            Float fBoxFloat = Boxing.boxFloat(1.0f);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default((int) this.this$0.getShaderConfig().getDuration(), 0, EasingKt.getLinearEasing(), 2);
            RippleEffectNode rippleEffectNode = this.this$0;
            RippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0 rippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0 = new RippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0();
            rippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0.f$0 = rippleEffectNode;
            VarHandle.storeStoreFence();
            this.label = 1;
            rippleEffectNode$startProgressAnimatableJob$1 = this;
            if (Animatable.animateTo$default(Animatable, fBoxFloat, tweenSpecTween$default, null, rippleEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0, rippleEffectNode$startProgressAnimatableJob$1, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            rippleEffectNode$startProgressAnimatableJob$1 = this;
        }
        rippleEffectNode$startProgressAnimatableJob$1.this$0.getOnAnimationFinished().invoke();
        return Unit.INSTANCE;
    }
}
