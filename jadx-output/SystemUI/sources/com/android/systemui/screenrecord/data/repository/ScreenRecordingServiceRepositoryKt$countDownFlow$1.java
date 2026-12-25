package com.android.systemui.screenrecord.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenRecordingServiceRepositoryKt$countDownFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $duration;
    final /* synthetic */ long $intervalDuration;
    final /* synthetic */ Function0 $onFinished;
    final /* synthetic */ Function1 $onTick;
    long J$0;
    long J$1;
    long J$2;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceRepositoryKt$countDownFlow$1(long j, long j2, Function1 function1, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$intervalDuration = j;
        this.$duration = j2;
        this.$onTick = function1;
        this.$onFinished = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenRecordingServiceRepositoryKt$countDownFlow$1 screenRecordingServiceRepositoryKt$countDownFlow$1 = new ScreenRecordingServiceRepositoryKt$countDownFlow$1(this.$intervalDuration, this.$duration, this.$onTick, this.$onFinished, continuation);
        screenRecordingServiceRepositoryKt$countDownFlow$1.L$0 = obj;
        return screenRecordingServiceRepositoryKt$countDownFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingServiceRepositoryKt$countDownFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b0, code lost:
    
        if (r0.emit(r15, r14) != r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008a -> B:13:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r14.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L31
            if (r2 == r5) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lb3
        L1a:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
            r14 = 0
            return r14
        L21:
            long r6 = r14.J$1
            long r8 = r14.J$0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L43
        L29:
            long r6 = r14.J$1
            long r8 = r14.J$0
            kotlin.ResultKt.throwOnFailure(r15)
            goto L74
        L31:
            kotlin.ResultKt.throwOnFailure(r15)
            long r6 = r14.$intervalDuration
            long r6 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r6)
            long r8 = r14.$duration
            long r8 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r8)
            r12 = r8
            r8 = r6
            r6 = r12
        L43:
            r10 = 0
            int r15 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r15 <= 0) goto L8d
            kotlin.coroutines.CoroutineContext r15 = r14.getContext()
            boolean r15 = kotlinx.coroutines.JobKt.isActive(r15)
            if (r15 == 0) goto L8d
            kotlin.jvm.functions.Function1 r15 = r14.$onTick
            kotlin.time.Duration$Companion r2 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            long r10 = kotlin.time.DurationKt.toDuration(r6, r2)
            kotlin.time.Duration r2 = kotlin.time.Duration.m11079boximpl(r10)
            java.lang.Object r15 = r15.invoke(r2)
            r14.L$0 = r0
            r14.J$0 = r8
            r14.J$1 = r6
            r14.label = r5
            java.lang.Object r15 = r0.emit(r15, r14)
            if (r15 != r1) goto L74
            goto Lb2
        L74:
            int r15 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r15 <= 0) goto L7a
            r10 = r8
            goto L7b
        L7a:
            r10 = r6
        L7b:
            long r6 = r6 - r10
            r14.L$0 = r0
            r14.J$0 = r8
            r14.J$1 = r6
            r14.J$2 = r10
            r14.label = r4
            java.lang.Object r15 = kotlinx.coroutines.DelayKt.delay(r10, r14)
            if (r15 != r1) goto L43
            goto Lb2
        L8d:
            kotlin.jvm.functions.Function1 r15 = r14.$onTick
            kotlin.time.Duration$Companion r2 = kotlin.time.Duration.Companion
            r2 = 0
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.MILLISECONDS
            long r4 = kotlin.time.DurationKt.toDuration(r2, r4)
            kotlin.time.Duration r2 = kotlin.time.Duration.m11079boximpl(r4)
            java.lang.Object r15 = r15.invoke(r2)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r14.L$0 = r2
            r14.J$0 = r8
            r14.J$1 = r6
            r14.label = r3
            java.lang.Object r15 = r0.emit(r15, r14)
            if (r15 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            kotlin.jvm.functions.Function0 r14 = r14.$onFinished
            r14.invoke()
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepositoryKt$countDownFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
