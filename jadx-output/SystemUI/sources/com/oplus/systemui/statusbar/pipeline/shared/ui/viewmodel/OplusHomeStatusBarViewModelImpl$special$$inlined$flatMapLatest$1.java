package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SelectedUserInteractor $selectedUserInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OplusHomeStatusBarViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1(Continuation continuation, SelectedUserInteractor selectedUserInteractor, OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl) {
        super(3, continuation);
        this.$selectedUserInteractor$inlined = selectedUserInteractor;
        this.this$0 = oplusHomeStatusBarViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1 oplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1 = new OplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$selectedUserInteractor$inlined, this.this$0);
        oplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        oplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return oplusHomeStatusBarViewModelImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            LogUtil.i$default(LogUtil.TAG_QS, "OplusHomeStatusBarViewModel", KeyguardLogger$$ExternalSyntheticOutline0.m("isShowOperatorNameFeature: ", zBooleanValue), null, 8);
            Flow flowFlowOf = !zBooleanValue ? FlowKt.flowOf(Boxing.boxInt(-1)) : FlowKt.transformLatest(this.$selectedUserInteractor$inlined.getSelectedUser(), new OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1(this.this$0, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
