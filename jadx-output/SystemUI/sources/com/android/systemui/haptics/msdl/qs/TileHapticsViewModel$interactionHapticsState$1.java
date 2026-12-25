package com.android.systemui.haptics.msdl.qs;

import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class TileHapticsViewModel$interactionHapticsState$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TileHapticsViewModel$interactionHapticsState$1 tileHapticsViewModel$interactionHapticsState$1 = new TileHapticsViewModel$interactionHapticsState$1(3, (Continuation) obj3);
        tileHapticsViewModel$interactionHapticsState$1.L$0 = (TileHapticsViewModel.TileInteractionState) obj;
        tileHapticsViewModel$interactionHapticsState$1.L$1 = (TileHapticsViewModel.TileAnimationState) obj2;
        return tileHapticsViewModel$interactionHapticsState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TileHapticsViewModel.TileInteractionState tileInteractionState = (TileHapticsViewModel.TileInteractionState) this.L$0;
        TileHapticsViewModel.TileAnimationState tileAnimationState = (TileHapticsViewModel.TileAnimationState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return (tileInteractionState != TileHapticsViewModel.TileInteractionState.LONG_CLICKED || tileAnimationState == TileHapticsViewModel.TileAnimationState.IDLE) ? TileHapticsViewModel.TileHapticsState.NO_HAPTICS : TileHapticsViewModel.TileHapticsState.LONG_PRESS;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
