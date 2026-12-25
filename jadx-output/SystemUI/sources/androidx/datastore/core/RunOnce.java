package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class RunOnce {
    private final Mutex runMutex = MutexKt.Mutex(false);
    private final CompletableDeferred didRun = CompletableDeferredKt.CompletableDeferred((Job) null);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.RunOnce$runIfNeeded$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunOnce.this.runIfNeeded(this);
        }
    }

    public final Object awaitComplete(Continuation continuation) {
        Object objAwait = this.didRun.await(continuation);
        return objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    public abstract Object doRun(Continuation continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runIfNeeded(kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof androidx.datastore.core.RunOnce.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = (androidx.datastore.core.RunOnce.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.RunOnce$runIfNeeded$1 r0 = new androidx.datastore.core.RunOnce$runIfNeeded$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L45
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L32
            goto L88
        L32:
            r7 = move-exception
            goto L95
        L34:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r6
        L3a:
            int r2 = r0.I$0
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.sync.Mutex r5 = (kotlinx.coroutines.sync.Mutex) r5
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r5
            goto L65
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.CompletableDeferred r8 = r7.didRun
            kotlinx.coroutines.JobSupport r8 = (kotlinx.coroutines.JobSupport) r8
            boolean r8 = r8.isCompleted()
            if (r8 == 0) goto L55
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L55:
            kotlinx.coroutines.sync.Mutex r8 = r7.runMutex
            r0.L$0 = r8
            r0.I$0 = r3
            r0.label = r5
            java.lang.Object r2 = r8.lock(r6, r0)
            if (r2 != r1) goto L64
            goto L86
        L64:
            r2 = r3
        L65:
            kotlinx.coroutines.CompletableDeferred r5 = r7.didRun     // Catch: java.lang.Throwable -> L75
            kotlinx.coroutines.JobSupport r5 = (kotlinx.coroutines.JobSupport) r5     // Catch: java.lang.Throwable -> L75
            boolean r5 = r5.isCompleted()     // Catch: java.lang.Throwable -> L75
            if (r5 == 0) goto L78
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L75
            r8.unlock(r6)
            return r7
        L75:
            r7 = move-exception
            r0 = r8
            goto L95
        L78:
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L75
            r0.I$0 = r2     // Catch: java.lang.Throwable -> L75
            r0.I$1 = r3     // Catch: java.lang.Throwable -> L75
            r0.label = r4     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r7.doRun(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 != r1) goto L87
        L86:
            return r1
        L87:
            r0 = r8
        L88:
            kotlinx.coroutines.CompletableDeferred r7 = r7.didRun     // Catch: java.lang.Throwable -> L32
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L32
            kotlinx.coroutines.CompletableDeferredImpl r7 = (kotlinx.coroutines.CompletableDeferredImpl) r7     // Catch: java.lang.Throwable -> L32
            r7.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(r8)     // Catch: java.lang.Throwable -> L32
            r0.unlock(r6)
            return r8
        L95:
            r0.unlock(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.RunOnce.runIfNeeded(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
