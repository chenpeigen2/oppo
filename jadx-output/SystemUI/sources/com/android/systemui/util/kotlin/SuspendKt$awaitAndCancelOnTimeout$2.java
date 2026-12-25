package com.android.systemui.util.kotlin;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class SuspendKt$awaitAndCancelOnTimeout$2 extends SuspendLambda implements Function1 {
    final /* synthetic */ Deferred $deferred;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendKt$awaitAndCancelOnTimeout$2(Deferred deferred, Continuation continuation) {
        super(1, continuation);
        this.$deferred = deferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SuspendKt$awaitAndCancelOnTimeout$2(this.$deferred, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((SuspendKt$awaitAndCancelOnTimeout$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferred = this.$deferred;
                this.label = 1;
                obj = deferred.await(this);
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
            objM10817constructorimpl = Result.m10817constructorimpl(obj);
        } catch (CancellationException e) {
            Deferred deferred2 = this.$deferred;
            Job.Key key = Job.Key;
            deferred2.cancel(null);
            throw e;
        } catch (Exception e2) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(e2));
        }
        return new Result(objM10817constructorimpl);
    }
}
