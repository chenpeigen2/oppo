package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.State;
import com.android.systemui.bouncer.ui.viewmodel.PinBouncerViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinBouncerKt$PinPad$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ State $animateFailure$delegate;
    final /* synthetic */ List<Animatable> $buttonScaleAnimatables;
    final /* synthetic */ PinBouncerViewModel $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinBouncerKt$PinPad$1$1(List list, PinBouncerViewModel pinBouncerViewModel, State state, Continuation continuation) {
        super(2, continuation);
        this.$buttonScaleAnimatables = list;
        this.$viewModel = pinBouncerViewModel;
        this.$animateFailure$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PinBouncerKt$PinPad$1$1(this.$buttonScaleAnimatables, this.$viewModel, this.$animateFailure$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinBouncerKt$PinPad$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            State state = this.$animateFailure$delegate;
            float f = PinBouncerKt.pinButtonMaxSize;
            if (((Boolean) state.getValue()).booleanValue()) {
                List<Animatable> list = this.$buttonScaleAnimatables;
                this.label = 1;
                Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new PinBouncerKt$showFailureAnimation$2(list, null), this);
                if (objCoroutineScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objCoroutineScope = Unit.INSTANCE;
                }
                if (objCoroutineScope == coroutine_suspended) {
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
        this.$viewModel.onFailureAnimationShown();
        return Unit.INSTANCE;
    }
}
