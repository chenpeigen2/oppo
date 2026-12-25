package com.android.systemui.shade;

import android.content.res.Configuration;
import android.os.Trace;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeTraceLogger {
    public static final ShadeTraceLogger INSTANCE = new ShadeTraceLogger();
    private static final TrackTracer t = new TrackTracer("ShadeTraceLogger", ShadeStateTraceLogger.TRACK_GROUP_NAME, 2);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ShadeTraceLogger$traceReparenting$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShadeTraceLogger.this.traceReparenting(null, this);
        }
    }

    public static final void logMoveShadeWindowTo(int i) {
        TrackTracer trackTracer = t;
        if (Trace.isEnabled()) {
            Trace.instantForTrack(trackTracer.getTraceTag(), trackTracer.getTrackName(), ActionsConstraints$$ExternalSyntheticOutline0.m(i, "moveShadeWindowTo(displayId=", ")"));
        }
    }

    public static final void logOnConfigChanged(Configuration configuration) {
        TrackTracer trackTracer = t;
        if (Trace.isEnabled()) {
            Trace.instantForTrack(trackTracer.getTraceTag(), trackTracer.getTrackName(), MutableVectorKt$$ExternalSyntheticOutline0.m("NotificationShadeWindowView#onConfigurationChanged(dpi=", configuration.densityDpi, configuration.smallestScreenWidthDp, ", smallestWidthDp=", ")"));
        }
    }

    public static final void logOnMovedToDisplay(int i, Configuration configuration) {
        TrackTracer trackTracer = t;
        if (Trace.isEnabled()) {
            Trace.instantForTrack(trackTracer.getTraceTag(), trackTracer.getTrackName(), MutableVectorKt$$ExternalSyntheticOutline0.m("onMovedToDisplay(displayId=", i, configuration.densityDpi, ", dpi=", ")"));
        }
    }

    public final TrackTracer getT() {
        return t;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object traceReparenting(kotlin.jvm.functions.Function1 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.shade.ShadeTraceLogger.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.shade.ShadeTraceLogger$traceReparenting$1 r0 = (com.android.systemui.shade.ShadeTraceLogger.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.shade.ShadeTraceLogger$traceReparenting$1 r0 = new com.android.systemui.shade.ShadeTraceLogger$traceReparenting$1
            r0.<init>(r10)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            r3 = -1
            if (r1 == 0) goto L43
            if (r1 != r2) goto L3c
            int r9 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r10 = r0.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r4 = r0.L$1
            com.android.app.tracing.coroutines.TrackTracer r4 = (com.android.app.tracing.coroutines.TrackTracer) r4
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3a
            goto L90
        L3a:
            r8 = move-exception
            goto L9c
        L3c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.app.tracing.coroutines.TrackTracer r8 = com.android.systemui.shade.ShadeTraceLogger.t
            long r4 = r8.getTraceTag()
            java.lang.String r1 = r8.getTrackName()
            boolean r6 = android.os.Trace.isEnabled()
            if (r6 == 0) goto L62
            java.util.concurrent.ThreadLocalRandom r6 = java.util.concurrent.ThreadLocalRandom.current()
            r7 = 2147483647(0x7fffffff, float:NaN)
            int r6 = r6.nextInt(r2, r7)
            goto L63
        L62:
            r6 = r3
        L63:
            if (r6 == r3) goto L6b
            java.lang.String r7 = "reparenting"
            android.os.Trace.asyncTraceForTrackBegin(r4, r1, r7, r6)
        L6b:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.lang.Throwable -> L98
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L98
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.lang.Throwable -> L98
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L98
            r0.L$2 = r1     // Catch: java.lang.Throwable -> L98
            r8 = 0
            r0.I$0 = r8     // Catch: java.lang.Throwable -> L98
            r0.J$0 = r4     // Catch: java.lang.Throwable -> L98
            r0.I$1 = r8     // Catch: java.lang.Throwable -> L98
            r0.I$2 = r6     // Catch: java.lang.Throwable -> L98
            r0.I$3 = r8     // Catch: java.lang.Throwable -> L98
            r0.label = r2     // Catch: java.lang.Throwable -> L98
            java.lang.Object r8 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L98
            if (r8 != r10) goto L8d
            return r10
        L8d:
            r10 = r1
            r1 = r4
            r9 = r6
        L90:
            if (r9 == r3) goto L95
            android.os.Trace.asyncTraceForTrackEnd(r1, r10, r9)
        L95:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L98:
            r8 = move-exception
            r10 = r1
            r1 = r4
            r9 = r6
        L9c:
            if (r9 == r3) goto La1
            android.os.Trace.asyncTraceForTrackEnd(r1, r10, r9)
        La1:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.ShadeTraceLogger.traceReparenting(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void traceWaitForExpansion(float f, Function0 function0) {
        TrackTracer t2 = getT();
        long traceTag = t2.getTraceTag();
        String trackName = t2.getTrackName();
        int iNextInt = Trace.isEnabled() ? ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE) : -1;
        if (iNextInt != -1) {
            Trace.asyncTraceForTrackBegin(traceTag, trackName, Protection$$ExternalSyntheticOutline0.m(f, "waiting for shade expansion to match "), iNextInt);
        }
        try {
            function0.invoke();
        } finally {
            if (iNextInt != -1) {
                Trace.asyncTraceForTrackEnd(traceTag, trackName, iNextInt);
            }
        }
    }
}
