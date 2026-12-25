package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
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
final class DwellEffectNode$startProgressAnimatableJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $duration;
    final /* synthetic */ Easing $easing;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ DwellEffectNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DwellEffectNode$startProgressAnimatableJob$1(DwellEffectNode dwellEffectNode, float f, float f2, Easing easing, Continuation continuation) {
        super(2, continuation);
        this.this$0 = dwellEffectNode;
        this.$target = f;
        this.$duration = f2;
        this.$easing = easing;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DwellEffectNode$startProgressAnimatableJob$1(this.this$0, this.$target, this.$duration, this.$easing, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DwellEffectNode$startProgressAnimatableJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DwellEffectNode$startProgressAnimatableJob$1 dwellEffectNode$startProgressAnimatableJob$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable Animatable = AnimatableKt.Animatable(this.this$0.getProgress(), 0.01f);
            Float fBoxFloat = Boxing.boxFloat(this.$target);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default((int) this.$duration, 0, this.$easing, 2);
            DwellEffectNode dwellEffectNode = this.this$0;
            DwellEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0 dwellEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0 = new DwellEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0();
            dwellEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0.f$0 = dwellEffectNode;
            VarHandle.storeStoreFence();
            this.label = 1;
            dwellEffectNode$startProgressAnimatableJob$1 = this;
            if (Animatable.animateTo$default(Animatable, fBoxFloat, tweenSpecTween$default, null, dwellEffectNode$startProgressAnimatableJob$1$$ExternalSyntheticLambda0, dwellEffectNode$startProgressAnimatableJob$1, 4) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            dwellEffectNode$startProgressAnimatableJob$1 = this;
        }
        DwellEffectNode dwellEffectNode2 = dwellEffectNode$startProgressAnimatableJob$1.this$0;
        if (!dwellEffectNode2.isExpanding) {
            dwellEffectNode2.getOnAnimationFinished().invoke();
        }
        return Unit.INSTANCE;
    }
}
