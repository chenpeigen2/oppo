package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.ScrollState;
import androidx.compose.runtime.State;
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
final class EditTileKt$AutoScrollGrid$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScrollState $scrollState;
    final /* synthetic */ State $scrollTarget$delegate;
    int I$0;
    int I$1;
    int I$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditTileKt$AutoScrollGrid$2$1(State state, ScrollState scrollState, Continuation continuation) {
        super(2, continuation);
        this.$scrollTarget$delegate = state;
        this.$scrollState = scrollState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EditTileKt$AutoScrollGrid$2$1(this.$scrollTarget$delegate, this.$scrollState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EditTileKt$AutoScrollGrid$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Integer num = (Integer) this.$scrollTarget$delegate.getValue();
            if (num != null) {
                ScrollState scrollState = this.$scrollState;
                int iIntValue = num.intValue();
                int iAbs = Math.abs(iIntValue - scrollState.getValue());
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(iAbs * 2, 0, EasingKt.getLinearEasing(), 2);
                this.I$0 = iIntValue;
                this.I$1 = 0;
                this.I$2 = iAbs;
                this.label = 1;
                if (scrollState.animateScrollTo(iIntValue, tweenSpecTween$default, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
