package com.android.systemui.qs.pipeline.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class CurrentTilesInteractorImpl$userAndTiles$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CurrentTilesInteractorImpl$userAndTiles$2 currentTilesInteractorImpl$userAndTiles$2 = new CurrentTilesInteractorImpl$userAndTiles$2(3, (Continuation) obj3);
        currentTilesInteractorImpl$userAndTiles$2.L$0 = (UserTilesAndComponents) obj;
        currentTilesInteractorImpl$userAndTiles$2.L$1 = (UserTilesAndComponents) obj2;
        return currentTilesInteractorImpl$userAndTiles$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserTilesAndComponents userTilesAndComponents = (UserTilesAndComponents) this.L$0;
        UserTilesAndComponents userTilesAndComponents2 = (UserTilesAndComponents) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new DataWithUserChange(userTilesAndComponents2.getUserId(), userTilesAndComponents2.getTiles(), userTilesAndComponents2.getInstalledComponents(), userTilesAndComponents.getUserId() != userTilesAndComponents2.getUserId());
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
