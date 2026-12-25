package com.android.systemui.util.kotlin;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SuspendKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.kotlin.SuspendKt$race$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1[] $blocks;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1[] function1Arr, Continuation continuation) {
            super(2, continuation);
            this.$blocks = function1Arr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$blocks, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CompletableDeferred CompletableDeferred = CompletableDeferredKt.CompletableDeferred((Job) null);
                Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new SuspendKt$race$2$raceJob$1(this.$blocks, CompletableDeferred, null), 7);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(CompletableDeferred);
                this.L$2 = jobLaunchTraced$default;
                this.label = 1;
                obj = CompletableDeferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunchTraced$default;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                job = (Job) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            Job.Key key = Job.Key;
            job.cancel(null);
            return obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: awaitAndCancelOnTimeout-8Mi8wO0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object m6897awaitAndCancelOnTimeout8Mi8wO0(kotlinx.coroutines.Deferred r5, long r6, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$1 r0 = (com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$1 r0 = new com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r5 = r0.L$1
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$2 r8 = new com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$2
            r8.<init>(r5, r3)
            com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$3 r2 = new com.android.systemui.util.kotlin.SuspendKt$awaitAndCancelOnTimeout$3
            r2.<init>(r5, r6, r3)
            kotlin.jvm.functions.Function1[] r8 = new kotlin.jvm.functions.Function1[]{r8, r2}
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$0 = r2
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$1 = r5
            r0.J$0 = r6
            r0.label = r4
            java.lang.Object r8 = race(r8, r0)
            if (r8 != r1) goto L60
            return r1
        L60:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r5 = r8.m10820unboximpl()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.SuspendKt.m6897awaitAndCancelOnTimeout8Mi8wO0(kotlinx.coroutines.Deferred, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: launchWithTimeout-KLykuaI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object m6898launchWithTimeoutKLykuaI(long r5, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$1 r0 = (com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$1 r0 = new com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L56
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$2 r8 = new com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$2
            r8.<init>(r7, r3)
            com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$3 r2 = new com.android.systemui.util.kotlin.SuspendKt$launchWithTimeout$3
            r2.<init>(r5, r7, r3)
            kotlin.jvm.functions.Function1[] r8 = new kotlin.jvm.functions.Function1[]{r8, r2}
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r8 = race(r8, r0)
            if (r8 != r1) goto L56
            return r1
        L56:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r5 = r8.m10820unboximpl()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.kotlin.SuspendKt.m6898launchWithTimeoutKLykuaI(long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <R> Object race(Function1[] function1Arr, Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(function1Arr, null), continuation);
    }
}
