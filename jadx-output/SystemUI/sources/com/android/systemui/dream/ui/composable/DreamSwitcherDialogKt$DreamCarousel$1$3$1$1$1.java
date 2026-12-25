package com.android.systemui.dream.ui.composable;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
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
final class DreamSwitcherDialogKt$DreamCarousel$1$3$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LazyListState $lazyListState;
    final /* synthetic */ float $scrollAmount;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DreamSwitcherDialogKt$DreamCarousel$1$3$1$1$1(LazyListState lazyListState, float f, Continuation continuation) {
        super(2, continuation);
        this.$lazyListState = lazyListState;
        this.$scrollAmount = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DreamSwitcherDialogKt$DreamCarousel$1$3$1$1$1(this.$lazyListState, this.$scrollAmount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DreamSwitcherDialogKt$DreamCarousel$1$3$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LazyListState lazyListState = this.$lazyListState;
            float f = -this.$scrollAmount;
            this.label = 1;
            if (ScrollExtensionsKt.animateScrollBy(lazyListState, f, AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7), this) == coroutine_suspended) {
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
