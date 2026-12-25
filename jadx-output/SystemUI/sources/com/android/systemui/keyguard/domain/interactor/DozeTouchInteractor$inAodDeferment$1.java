package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DozeTouchInteractor$inAodDeferment$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozeTouchInteractor$inAodDeferment$1 dozeTouchInteractor$inAodDeferment$1 = new DozeTouchInteractor$inAodDeferment$1(3, (Continuation) obj3);
        dozeTouchInteractor$inAodDeferment$1.L$0 = (DozeStateModel) obj;
        dozeTouchInteractor$inAodDeferment$1.L$1 = (DozeScreenStateModel) obj2;
        return dozeTouchInteractor$inAodDeferment$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DozeStateModel dozeStateModel = (DozeStateModel) this.L$0;
        DozeScreenStateModel dozeScreenStateModel = (DozeScreenStateModel) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(dozeStateModel == DozeStateModel.DOZE_AOD && dozeScreenStateModel == DozeScreenStateModel.ON);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
