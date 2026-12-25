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
final class TurbulenceNoiseNode$startProgressAnimatableJob$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ TurbulenceNoiseNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TurbulenceNoiseNode$startProgressAnimatableJob$1(TurbulenceNoiseNode turbulenceNoiseNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = turbulenceNoiseNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TurbulenceNoiseNode$startProgressAnimatableJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TurbulenceNoiseNode$startProgressAnimatableJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TurbulenceNoiseNode$startProgressAnimatableJob$1 turbulenceNoiseNode$startProgressAnimatableJob$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.isEnabled) {
                Animatable Animatable = AnimatableKt.Animatable(0.0f, 0.01f);
                Float fBoxFloat = Boxing.boxFloat(1.0f);
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default((int) this.this$0.getShaderConfig().getMaxDuration(), 0, EasingKt.getLinearEasing(), 2);
                TurbulenceNoiseNode turbulenceNoiseNode = this.this$0;
                TurbulenceNoiseNode$$ExternalSyntheticLambda0 turbulenceNoiseNode$$ExternalSyntheticLambda0 = new TurbulenceNoiseNode$$ExternalSyntheticLambda0(3);
                turbulenceNoiseNode$$ExternalSyntheticLambda0.f$0 = turbulenceNoiseNode;
                VarHandle.storeStoreFence();
                this.label = 1;
                turbulenceNoiseNode$startProgressAnimatableJob$1 = this;
                if (Animatable.animateTo$default(Animatable, fBoxFloat, tweenSpecTween$default, null, turbulenceNoiseNode$$ExternalSyntheticLambda0, turbulenceNoiseNode$startProgressAnimatableJob$1, 4) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        turbulenceNoiseNode$startProgressAnimatableJob$1 = this;
        turbulenceNoiseNode$startProgressAnimatableJob$1.this$0.getOnAnimationFinished().invoke();
        return Unit.INSTANCE;
    }
}
