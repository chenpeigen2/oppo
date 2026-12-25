package com.oplus.systemui.qs.tileex;

import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class QSTileExImpl$isDisableVolumeMute$result$1 extends SuspendLambda implements Function2 {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ QSTileExImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSTileExImpl$isDisableVolumeMute$result$1(QSTileExImpl qSTileExImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = qSTileExImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSTileExImpl$isDisableVolumeMute$result$1 qSTileExImpl$isDisableVolumeMute$result$1 = new QSTileExImpl$isDisableVolumeMute$result$1(this.this$0, continuation);
        qSTileExImpl$isDisableVolumeMute$result$1.L$0 = obj;
        return qSTileExImpl$isDisableVolumeMute$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSTileExImpl$isDisableVolumeMute$result$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSTileExImpl$isDisableVolumeMute$result$1$1$1 qSTileExImpl$isDisableVolumeMute$result$1$1$1 = new QSTileExImpl$isDisableVolumeMute$result$1$1$1(this.this$0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                obj = TimeoutKt.withTimeout(5000L, qSTileExImpl$isDisableVolumeMute$result$1$1$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            objM10817constructorimpl = Result.m10817constructorimpl((String) obj);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        QSTileExImpl qSTileExImpl = this.this$0;
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_QS, qSTileExImpl.getTAG(), RowInflaterTask$$ExternalSyntheticOutline0.m("isDisableVolumeMute execute error: ", thM10818exceptionOrNullimpl), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            return null;
        }
        return objM10817constructorimpl;
    }
}
