package com.android.systemui.statusbar.chips.call.ui.viewmodel;

import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.util.time.SystemClock;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class CallChipViewModel$chipLegacy$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemClock $systemClock;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CallChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallChipViewModel$chipLegacy$1(CallChipViewModel callChipViewModel, SystemClock systemClock, Continuation continuation) {
        super(3, continuation);
        this.this$0 = callChipViewModel;
        this.$systemClock = systemClock;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CallChipViewModel$chipLegacy$1 callChipViewModel$chipLegacy$1 = new CallChipViewModel$chipLegacy$1(this.this$0, this.$systemClock, (Continuation) obj3);
        callChipViewModel$chipLegacy$1.L$0 = (OngoingCallModel) obj;
        callChipViewModel$chipLegacy$1.L$1 = (TopPinnedState) obj2;
        return callChipViewModel$chipLegacy$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
        TopPinnedState topPinnedState = (TopPinnedState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (ongoingCallModel instanceof OngoingCallModel.NoCall) {
            return new OngoingActivityChipModel.Inactive(3);
        }
        if (ongoingCallModel instanceof OngoingCallModel.InCall) {
            return CallChipViewModel.prepareChip$default(this.this$0, (OngoingCallModel.InCall) ongoingCallModel, topPinnedState, this.$systemClock);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
