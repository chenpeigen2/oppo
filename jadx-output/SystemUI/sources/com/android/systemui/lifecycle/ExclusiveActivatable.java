package com.android.systemui.lifecycle;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ExclusiveActivatable implements Activatable {
    private final AtomicBoolean _isActive = new AtomicBoolean(false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lifecycle.ExclusiveActivatable$activate$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExclusiveActivatable.this.activate(this);
        }
    }

    private final void setActive(boolean z) {
        this._isActive.set(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.android.systemui.lifecycle.Activatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object activate(kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.lifecycle.ExclusiveActivatable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.lifecycle.ExclusiveActivatable$activate$1 r0 = (com.android.systemui.lifecycle.ExclusiveActivatable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.lifecycle.ExclusiveActivatable$activate$1 r0 = new com.android.systemui.lifecycle.ExclusiveActivatable$activate$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L49
            if (r2 == r7) goto L43
            if (r2 == r6) goto L3b
            if (r2 == r5) goto L33
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L33:
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L81
        L3b:
            boolean r2 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L41
            goto L6a
        L41:
            r9 = move-exception
            goto L70
        L43:
            boolean r2 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L41
            goto L5f
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r8._isActive
            boolean r2 = r9.compareAndSet(r4, r7)
            if (r2 == 0) goto L82
            r0.Z$0 = r2     // Catch: java.lang.Throwable -> L41
            r0.label = r7     // Catch: java.lang.Throwable -> L41
            java.lang.Object r9 = r8.onActivated(r0)     // Catch: java.lang.Throwable -> L41
            if (r9 != r1) goto L5f
            goto L7f
        L5f:
            r0.Z$0 = r2     // Catch: java.lang.Throwable -> L41
            r0.label = r6     // Catch: java.lang.Throwable -> L41
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L41
            if (r9 != r1) goto L6a
            goto L7f
        L6a:
            kotlin.KotlinNothingValueException r9 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L41
            r9.<init>()     // Catch: java.lang.Throwable -> L41
            throw r9     // Catch: java.lang.Throwable -> L41
        L70:
            r8.setActive(r4)
            r0.L$0 = r9
            r0.Z$0 = r2
            r0.label = r5
            java.lang.Object r8 = r8.onDeactivated(r0)
            if (r8 != r1) goto L80
        L7f:
            return r1
        L80:
            r8 = r9
        L81:
            throw r8
        L82:
            java.lang.String r9 = "Cannot activate an already active ExclusiveActivatable! "
            androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0.m(r8, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lifecycle.ExclusiveActivatable.activate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean isActive() {
        return this._isActive.get();
    }

    public Object onActivated(Continuation continuation) {
        return Unit.INSTANCE;
    }

    public Object onDeactivated(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
