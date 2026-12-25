package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class CellularIconViewModel$contentDescription$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CellularIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularIconViewModel$contentDescription$1(CellularIconViewModel cellularIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = cellularIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CellularIconViewModel$contentDescription$1 cellularIconViewModel$contentDescription$1 = new CellularIconViewModel$contentDescription$1(this.this$0, (Continuation) obj3);
        cellularIconViewModel$contentDescription$1.L$0 = (SignalIconModel) obj;
        cellularIconViewModel$contentDescription$1.L$1 = (NetworkNameModel) obj2;
        return cellularIconViewModel$contentDescription$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel r0 = (com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel) r0
            java.lang.Object r1 = r4.L$1
            com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel r1 = (com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel) r1
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r4.label
            r3 = 0
            if (r2 != 0) goto L64
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r0 instanceof com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel.Cellular
            if (r5 == 0) goto L63
            com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular r5 = new com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular
            java.lang.String r1 = r1.getName()
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel r4 = r4.this$0
            com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel$CellularTypeIconModel$Cellular r0 = (com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.CellularTypeIconModel.Cellular) r0
            r4.getClass()
            int r4 = r0.getLevel()
            if (r4 == 0) goto L5c
            r2 = 1
            if (r4 == r2) goto L58
            r2 = 2
            if (r4 == r2) goto L54
            r2 = 3
            if (r4 == r2) goto L50
            r2 = 4
            r3 = 6
            if (r4 == r2) goto L42
            r2 = 5
            if (r4 == r2) goto L3b
            goto L5c
        L3b:
            int r4 = r0.getNumberOfLevels()
            if (r4 != r3) goto L5c
            goto L4c
        L42:
            int r4 = r0.getNumberOfLevels()
            if (r4 != r3) goto L4c
            r4 = 2131951811(0x7f1300c3, float:1.9540047E38)
            goto L5f
        L4c:
            r4 = 2131951965(0x7f13015d, float:1.954036E38)
            goto L5f
        L50:
            r4 = 2131951985(0x7f130171, float:1.95404E38)
            goto L5f
        L54:
            r4 = 2131951988(0x7f130174, float:1.9540406E38)
            goto L5f
        L58:
            r4 = 2131951895(0x7f130117, float:1.9540217E38)
            goto L5f
        L5c:
            r4 = 2131951888(0x7f130110, float:1.9540203E38)
        L5f:
            r5.<init>(r1, r4)
            return r5
        L63:
            return r3
        L64:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel$contentDescription$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
