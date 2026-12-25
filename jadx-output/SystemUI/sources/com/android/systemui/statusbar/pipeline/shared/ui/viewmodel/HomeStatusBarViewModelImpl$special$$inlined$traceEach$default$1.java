package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TraceStateLogger $stateLogger;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1(TraceStateLogger traceStateLogger, Continuation continuation) {
        super(2, continuation);
        this.$stateLogger = traceStateLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1 homeStatusBarViewModelImpl$special$$inlined$traceEach$default$1 = new HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1(this.$stateLogger, continuation);
        homeStatusBarViewModelImpl$special$$inlined$traceEach$default$1.L$0 = obj;
        return homeStatusBarViewModelImpl$special$$inlined$traceEach$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeStatusBarViewModelImpl$special$$inlined$traceEach$default$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ChipsVisibilityModel chipsVisibilityModel = (ChipsVisibilityModel) obj2;
        this.$stateLogger.log("Chips[allowed=" + chipsVisibilityModel.getAreChipsAllowed() + " numChips=" + chipsVisibilityModel.getChips().getActive().size() + "]");
        return Unit.INSTANCE;
    }
}
