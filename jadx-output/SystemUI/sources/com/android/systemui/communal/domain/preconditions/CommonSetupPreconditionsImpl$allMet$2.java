package com.android.systemui.communal.domain.preconditions;

import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CommonSetupPreconditionsImpl$allMet$2 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;
    final /* synthetic */ CommonSetupPreconditionsImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSetupPreconditionsImpl$allMet$2(CommonSetupPreconditionsImpl commonSetupPreconditionsImpl, Continuation continuation) {
        super(6, continuation);
        this.this$0 = commonSetupPreconditionsImpl;
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        CommonSetupPreconditionsImpl$allMet$2 commonSetupPreconditionsImpl$allMet$2 = new CommonSetupPreconditionsImpl$allMet$2(this.this$0, (Continuation) obj6);
        commonSetupPreconditionsImpl$allMet$2.Z$0 = zBooleanValue;
        commonSetupPreconditionsImpl$allMet$2.L$0 = (DefaultConnectionModel) obj2;
        commonSetupPreconditionsImpl$allMet$2.Z$1 = zBooleanValue2;
        commonSetupPreconditionsImpl$allMet$2.Z$2 = zBooleanValue3;
        commonSetupPreconditionsImpl$allMet$2.Z$3 = zBooleanValue4;
        return commonSetupPreconditionsImpl$allMet$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        DefaultConnectionModel defaultConnectionModel = (DefaultConnectionModel) this.L$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CommonSetupPreconditionsImpl commonSetupPreconditionsImpl = this.this$0;
        boolean z5 = defaultConnectionModel.isValidated;
        commonSetupPreconditionsImpl.getClass();
        return Boxing.boxBoolean(z && z5 && !z2 && z3 && z4);
    }
}
