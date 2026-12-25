package com.android.systemui.qs.tiles.base.ui.viewmodel;

import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QSTileViewModelImpl$state$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ QSTileViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSTileViewModelImpl$state$1(QSTileViewModelImpl qSTileViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = qSTileViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        QSTileViewModelImpl$state$1 qSTileViewModelImpl$state$1 = new QSTileViewModelImpl$state$1(this.this$0, (Continuation) obj3);
        qSTileViewModelImpl$state$1.L$0 = obj;
        qSTileViewModelImpl$state$1.Z$0 = zBooleanValue;
        return qSTileViewModelImpl$state$1.invokeSuspend(Unit.INSTANCE);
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
        if (obj2 == null) {
            return null;
        }
        QSTileViewModelImpl qSTileViewModelImpl = this.this$0;
        QSTileState map = ((QSTileDataToStateMapper) qSTileViewModelImpl.mapper.invoke()).map(qSTileViewModelImpl.getConfig(), obj2);
        qSTileViewModelImpl.qsTileLogger.logStateUpdate(qSTileViewModelImpl.getSpec(), map, obj2);
        return map;
    }
}
