package com.android.systemui.screencapture.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureComponentInteractorKt$withLogOnTimeout$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Function0 $message;
    final /* synthetic */ long $timeout;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureComponentInteractorKt$withLogOnTimeout$2(Function2 function2, long j, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$timeout = j;
        this.$message = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureComponentInteractorKt$withLogOnTimeout$2 screenCaptureComponentInteractorKt$withLogOnTimeout$2 = new ScreenCaptureComponentInteractorKt$withLogOnTimeout$2(this.$block, this.$timeout, this.$message, continuation);
        screenCaptureComponentInteractorKt$withLogOnTimeout$2.L$0 = obj;
        return screenCaptureComponentInteractorKt$withLogOnTimeout$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureComponentInteractorKt$withLogOnTimeout$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Job job;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            job = (Job) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                Job.Key key = Job.Key;
                job.cancel(null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                Job.Key key2 = Job.Key;
                job.cancel(null);
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new ScreenCaptureComponentInteractorKt$withLogOnTimeout$2$loggingJob$1(this.$timeout, this.$message, null), 3);
        try {
            Function2 function2 = this.$block;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = jobLaunch$default;
            this.label = 1;
            if (function2.invoke(coroutineScope, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            job = jobLaunch$default;
            Job.Key key3 = Job.Key;
            job.cancel(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            job = jobLaunch$default;
            Job.Key key22 = Job.Key;
            job.cancel(null);
            throw th;
        }
    }
}
