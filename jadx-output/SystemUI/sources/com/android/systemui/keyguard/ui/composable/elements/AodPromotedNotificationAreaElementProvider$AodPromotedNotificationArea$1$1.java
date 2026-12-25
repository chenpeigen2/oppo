package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.runtime.State;
import com.android.systemui.util.ui.AnimatedValue;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $isVisible$delegate;
    final /* synthetic */ MutableTransitionState $transitionState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(MutableTransitionState mutableTransitionState, State state, Continuation continuation) {
        super(2, continuation);
        this.$transitionState = mutableTransitionState;
        this.$isVisible$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1(this.$transitionState, this.$isVisible$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AodPromotedNotificationAreaElementProvider$AodPromotedNotificationArea$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MutableTransitionState mutableTransitionState = this.$transitionState;
        AnimatedValue animatedValue = (AnimatedValue) this.$isVisible$delegate.getValue();
        if (animatedValue instanceof AnimatedValue.Animating) {
            value = ((AnimatedValue.Animating) animatedValue).getValue();
        } else {
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
        }
        mutableTransitionState.setTargetState$animation_core(value);
        if ((((AnimatedValue) this.$isVisible$delegate.getValue()) instanceof AnimatedValue.Animating) && this.$transitionState.isIdle()) {
            AnimatedValue animatedValue2 = (AnimatedValue) this.$isVisible$delegate.getValue();
            if (animatedValue2 instanceof AnimatedValue.Animating) {
                ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating().invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
