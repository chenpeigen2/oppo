package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.shared.domain.model.StatClockSeedlingState;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class OplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ OplusHomeStatusBarViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1(OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusHomeStatusBarViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1 oplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1 = new OplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1(this.this$0, (Continuation) obj3);
        oplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1.L$0 = (StatClockSeedlingState) obj;
        oplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1.L$1 = (Pair) obj2;
        return oplusHomeStatusBarViewModelImpl$seedlingIntersectsMinutesArea$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StatClockSeedlingState statClockSeedlingState = (StatClockSeedlingState) this.L$0;
        Pair pair = (Pair) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(OplusHomeStatusBarViewModelImpl.access$intersectsSeedling(this.this$0, statClockSeedlingState.getHiddenAreas(), pair));
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
