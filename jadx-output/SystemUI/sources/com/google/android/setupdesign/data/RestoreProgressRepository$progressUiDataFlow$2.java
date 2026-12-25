package com.google.android.setupdesign.data;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import com.google.android.setupcompat.util.Logger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.DelayKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class RestoreProgressRepository$progressUiDataFlow$2 extends SuspendLambda implements Function4 {
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    int label;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long jLongValue = ((Number) obj3).longValue();
        RestoreProgressRepository$progressUiDataFlow$2 restoreProgressRepository$progressUiDataFlow$2 = new RestoreProgressRepository$progressUiDataFlow$2(4, (Continuation) obj4);
        restoreProgressRepository$progressUiDataFlow$2.L$0 = (Throwable) obj2;
        restoreProgressRepository$progressUiDataFlow$2.J$0 = jLongValue;
        return restoreProgressRepository$progressUiDataFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            long j = this.J$0;
            if (th instanceof ServiceConnectionException) {
                long jMin = Math.min(60000L, (long) (Math.pow(2.0d, j) * 1000.0d));
                Logger logger = RestoreProgressRepository.logger;
                StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jMin, "Retrying connection in ", " ms (attempt ");
                sbM.append(j);
                sbM.append(")");
                logger.atInfo(sbM.toString());
                this.label = 1;
                if (DelayKt.delay(jMin, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                z = false;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(z);
    }
}
