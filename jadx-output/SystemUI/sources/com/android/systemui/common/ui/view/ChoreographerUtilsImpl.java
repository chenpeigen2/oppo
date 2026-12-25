package com.android.systemui.common.ui.view;

import android.os.Handler;
import android.view.View;
import com.android.app.tracing.coroutines.TrackTracer;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChoreographerUtilsImpl implements ChoreographerUtils {
    public static final ChoreographerUtilsImpl INSTANCE = new ChoreographerUtilsImpl();
    private static final TrackTracer t = new TrackTracer("ChoreographerUtils", (String) null, 6);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChoreographerUtilsImpl.this.waitUntilNextDoFrameDone(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.common.ui.view.ChoreographerUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object waitUntilNextDoFrameDone(android.view.View r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.android.systemui.common.ui.view.ChoreographerUtilsImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r12
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1 r0 = (com.android.systemui.common.ui.view.ChoreographerUtilsImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1 r0 = new com.android.systemui.common.ui.view.ChoreographerUtilsImpl$waitUntilNextDoFrameDone$1
            r0.<init>(r12)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = -1
            if (r1 == 0) goto L50
            if (r1 != r2) goto L49
            int r11 = r0.I$3
            long r1 = r0.J$1
            java.lang.Object r12 = r0.L$5
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r4 = r0.L$4
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r4 = (com.android.app.tracing.coroutines.TrackTracer) r4
            java.lang.Object r0 = r0.L$0
            android.view.View r0 = (android.view.View) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L46
            goto Lb5
        L46:
            r10 = move-exception
            goto Lc1
        L49:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L50:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.app.tracing.coroutines.TrackTracer r10 = com.android.systemui.common.ui.view.ChoreographerUtilsImpl.t
            long r4 = r10.getTraceTag()
            java.lang.String r1 = r10.getTrackName()
            boolean r6 = android.os.Trace.isEnabled()
            if (r6 == 0) goto L6f
            java.util.concurrent.ThreadLocalRandom r6 = java.util.concurrent.ThreadLocalRandom.current()
            r7 = 2147483647(0x7fffffff, float:NaN)
            int r6 = r6.nextInt(r2, r7)
            goto L70
        L6f:
            r6 = r3
        L70:
            java.lang.String r7 = "waitUntilNextDoFrameDone"
            if (r6 == r3) goto L78
            android.os.Trace.asyncTraceForTrackBegin(r4, r1, r7, r6)
        L78:
            com.android.systemui.common.ui.view.ChoreographerUtilsImpl r8 = com.android.systemui.common.ui.view.ChoreographerUtilsImpl.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Throwable -> Lbd
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Throwable -> Lbd
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> Lbd
            r0.L$2 = r10     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Throwable -> Lbd
            r0.L$3 = r10     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Throwable -> Lbd
            r0.L$4 = r10     // Catch: java.lang.Throwable -> Lbd
            r0.L$5 = r1     // Catch: java.lang.Throwable -> Lbd
            r10 = 0
            r0.I$0 = r10     // Catch: java.lang.Throwable -> Lbd
            r0.J$0 = r4     // Catch: java.lang.Throwable -> Lbd
            r0.I$1 = r10     // Catch: java.lang.Throwable -> Lbd
            r0.J$1 = r4     // Catch: java.lang.Throwable -> Lbd
            r0.I$2 = r10     // Catch: java.lang.Throwable -> Lbd
            r0.I$3 = r6     // Catch: java.lang.Throwable -> Lbd
            r0.I$4 = r10     // Catch: java.lang.Throwable -> Lbd
            r0.label = r2     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = r8.waitUntilNextDoFrameDoneTraced(r11, r0)     // Catch: java.lang.Throwable -> Lbd
            if (r10 != r12) goto Lb2
            return r12
        Lb2:
            r12 = r1
            r1 = r4
            r11 = r6
        Lb5:
            if (r11 == r3) goto Lba
            android.os.Trace.asyncTraceForTrackEnd(r1, r12, r11)
        Lba:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        Lbd:
            r10 = move-exception
            r12 = r1
            r1 = r4
            r11 = r6
        Lc1:
            if (r11 == r3) goto Lc6
            android.os.Trace.asyncTraceForTrackEnd(r1, r12, r11)
        Lc6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.view.ChoreographerUtilsImpl.waitUntilNextDoFrameDone(android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object waitUntilNextDoFrameDoneTraced(View view, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1 = new ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1();
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1.$view = view;
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1.$cont = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ChoreographerUtilsImpl choreographerUtilsImpl = INSTANCE;
        ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1 choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1 = new ChoreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1();
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.$cont = cancellableContinuationImpl;
        choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.$frameCallback = choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$frameCallback$1;
        VarHandle.storeStoreFence();
        choreographerUtilsImpl.getClass();
        if (view.getHandler().getLooper().isCurrentThread()) {
            choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1.invoke();
        } else {
            Handler handler = view.getHandler();
            ChoreographerUtilsImpl$sam$java_lang_Runnable$0 choreographerUtilsImpl$sam$java_lang_Runnable$0 = new ChoreographerUtilsImpl$sam$java_lang_Runnable$0(0);
            choreographerUtilsImpl$sam$java_lang_Runnable$0.function = choreographerUtilsImpl$waitUntilNextDoFrameDoneTraced$2$1;
            VarHandle.storeStoreFence();
            handler.postAtFrontOfQueue(choreographerUtilsImpl$sam$java_lang_Runnable$0);
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
