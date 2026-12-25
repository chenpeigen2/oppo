package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class DisableFlagsRepositoryImpl$disableFlags$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DisableFlagsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisableFlagsRepositoryImpl$disableFlags$2(DisableFlagsRepositoryImpl disableFlagsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = disableFlagsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisableFlagsRepositoryImpl$disableFlags$2 disableFlagsRepositoryImpl$disableFlags$2 = new DisableFlagsRepositoryImpl$disableFlags$2(this.this$0, continuation);
        disableFlagsRepositoryImpl$disableFlags$2.L$0 = obj;
        return disableFlagsRepositoryImpl$disableFlags$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisableFlagsRepositoryImpl$disableFlags$2) create((DisableFlagsModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DisableFlagsModel disableFlagsModel = (DisableFlagsModel) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        disableFlagsModel.logChange(this.this$0.logBuffer, this.this$0.disableFlagsLogger);
        return Unit.INSTANCE;
    }
}
