package com.android.systemui.kairos.internal.util;

import android.os.Trace;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceUtilsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogIndent {
    public int currentLogIndent;

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LogIndent m5864boximpl(int i) {
        LogIndent logIndent = new LogIndent();
        logIndent.currentLogIndent = i;
        VarHandle.storeStoreFence();
        return logIndent;
    }

    /* renamed from: logDuration-impl, reason: not valid java name */
    public static final <R> R m5865logDurationimpl(int i, Function0 function0, boolean z, boolean z2, Function1 function1) {
        if (!z2) {
            return (R) function1.invoke(m5864boximpl(0));
        }
        String str = Trace.isTagEnabled(4096L) ? (String) function0.invoke() : null;
        boolean z3 = str != null;
        if (z3) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return (R) function1.invoke(m5864boximpl(0));
        } finally {
            if (z3) {
                Trace.traceEnd(4096L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: logDurationCoroutine-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object m5866logDurationCoroutineimpl(int r5, kotlin.jvm.functions.Function0 r6, boolean r7, boolean r8, kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.android.systemui.kairos.internal.util.LogIndent$logDurationCoroutine$1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.kairos.internal.util.LogIndent$logDurationCoroutine$1 r0 = (com.android.systemui.kairos.internal.util.LogIndent$logDurationCoroutine$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.internal.util.LogIndent$logDurationCoroutine$1 r0 = new com.android.systemui.kairos.internal.util.LogIndent$logDurationCoroutine$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L47
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L34:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3b:
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7a
        L47:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 0
            if (r8 == 0) goto L7b
            com.android.systemui.kairos.internal.util.LogIndent r2 = m5864boximpl(r10)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r6
            r0.I$0 = r5
            r0.Z$0 = r7
            r0.Z$1 = r8
            r0.I$1 = r10
            r0.I$2 = r5
            r0.Z$2 = r7
            r0.Z$3 = r8
            r0.I$3 = r10
            r0.I$4 = r10
            r0.I$5 = r10
            r0.label = r4
            java.lang.Object r10 = r9.invoke(r2, r0)
            if (r10 != r1) goto L7a
            goto La3
        L7a:
            return r10
        L7b:
            com.android.systemui.kairos.internal.util.LogIndent r2 = m5864boximpl(r10)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r6
            r0.I$0 = r5
            r0.Z$0 = r7
            r0.Z$1 = r8
            r0.I$1 = r10
            r0.I$2 = r5
            r0.Z$2 = r7
            r0.Z$3 = r8
            r0.I$3 = r10
            r0.label = r3
            java.lang.Object r5 = r9.invoke(r2, r0)
            if (r5 != r1) goto La4
        La3:
            return r1
        La4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.util.LogIndent.m5866logDurationCoroutineimpl(int, kotlin.jvm.functions.Function0, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: logLn-impl, reason: not valid java name */
    public static final void m5867logLnimpl(int i, Function0 function0) {
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LogIndent) && this.currentLogIndent == ((LogIndent) obj).currentLogIndent;
    }

    public final int getCurrentLogIndent() {
        return this.currentLogIndent;
    }

    public final int hashCode() {
        return Integer.hashCode(this.currentLogIndent);
    }

    public final String toString() {
        return ActionsConstraints$$ExternalSyntheticOutline0.m(this.currentLogIndent, "LogIndent(currentLogIndent=", ")");
    }
}
