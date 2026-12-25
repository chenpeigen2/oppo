package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CellularIconViewModel$mobileSubIsDefault$1 extends SuspendLambda implements Function3 {
    /* synthetic */ int I$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ CellularIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularIconViewModel$mobileSubIsDefault$1(CellularIconViewModel cellularIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = cellularIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        CellularIconViewModel$mobileSubIsDefault$1 cellularIconViewModel$mobileSubIsDefault$1 = new CellularIconViewModel$mobileSubIsDefault$1(this.this$0, (Continuation) obj3);
        cellularIconViewModel$mobileSubIsDefault$1.Z$0 = zBooleanValue;
        cellularIconViewModel$mobileSubIsDefault$1.I$0 = iIntValue;
        return cellularIconViewModel$mobileSubIsDefault$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        int i = this.I$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        CellularIconViewModel cellularIconViewModel = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(cellularIconViewModel.getSubscriptionId(), "MobileIconViewModel-->", "SystemUi--Statusbar", OplusLockIconView$$ExternalSyntheticOutline0.m("mobileSubIsDefault mobileIsDefault:", i, "; mobileCellularSubId :", "; subscriptionId:", z));
        }
        return Boxing.boxBoolean(z && (i == Integer.MAX_VALUE || i == this.this$0.getSubscriptionId()));
    }
}
