package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1 oplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1 = new OplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1(3, (Continuation) obj3);
        oplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1.L$0 = (List) obj;
        oplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1.L$1 = (List) obj2;
        return oplusStackedMobileIconViewModelImpl$oplusIconViewModelFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (((OplusMobileIconViewModelCommon) next).getSubscriptionId() == iIntValue) {
                    break;
                }
            }
            OplusMobileIconViewModelCommon oplusMobileIconViewModelCommon = (OplusMobileIconViewModelCommon) next;
            if (oplusMobileIconViewModelCommon != null) {
                arrayList.add(oplusMobileIconViewModelCommon);
            }
        }
        return arrayList;
    }
}
