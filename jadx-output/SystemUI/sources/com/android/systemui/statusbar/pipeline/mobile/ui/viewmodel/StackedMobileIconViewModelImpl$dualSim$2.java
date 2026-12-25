package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSimKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class StackedMobileIconViewModelImpl$dualSim$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$dualSim$2(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$dualSim$2 stackedMobileIconViewModelImpl$dualSim$2 = new StackedMobileIconViewModelImpl$dualSim$2(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$dualSim$2.L$0 = (DualSim) obj;
        stackedMobileIconViewModelImpl$dualSim$2.L$1 = (DualSim) obj2;
        return stackedMobileIconViewModelImpl$dualSim$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DualSim dualSim = (DualSim) this.L$0;
        DualSim dualSim2 = (DualSim) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        DualSimKt.logDualSimDiff(dualSim, dualSim2, this.this$0.tableLogger);
        return dualSim2;
    }
}
