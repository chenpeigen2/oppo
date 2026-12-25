package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.oplus.systemui.statusbar.policy.MobileIconSets;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;
    final /* synthetic */ OplusStackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4(OplusStackedMobileIconViewModelImpl oplusStackedMobileIconViewModelImpl, Continuation continuation) {
        super(5, continuation);
        this.this$0 = oplusStackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        OplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4 oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4 = new OplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4(this.this$0, (Continuation) obj5);
        oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4.Z$0 = zBooleanValue;
        oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4.Z$1 = zBooleanValue2;
        oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4.Z$2 = zBooleanValue3;
        oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4.L$0 = (MobileIconSets) obj4;
        return oplusStackedMobileIconViewModelImpl$activityIndicatorIconResId$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SignalIconModel.CellularTypeIconModel.Cellular primary;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        MobileIconSets mobileIconSets = (MobileIconSets) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int stackedActivityIndicatorIcon = 0;
        z = false;
        boolean z4 = false;
        if (z) {
            DualSim dualSim = this.this$0.stackedMobileIconViewModel.getDualSim();
            if (dualSim != null && (primary = dualSim.getPrimary()) != null) {
                z4 = primary.isSoftSimCard;
            }
            mobileIconSets.getClass();
            stackedActivityIndicatorIcon = MobileIconSets.getStackedActivityIndicatorIcon(z2, z3, z4);
        }
        return Boxing.boxInt(stackedActivityIndicatorIcon);
    }
}
