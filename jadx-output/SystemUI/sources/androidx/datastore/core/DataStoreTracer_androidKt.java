package androidx.datastore.core;

import android.annotation.SuppressLint;
import androidx.tracing.Tracer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DataStoreTracer_androidKt {
    private static final String TRACE_CATEGORY = "Jetpack DataStore";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.datastore.core.DataStoreTracer_androidKt$trace$1, reason: invalid class name */
    final class AnonymousClass1<R> extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataStoreTracer_androidKt.trace(null, null, null, null, this);
        }
    }

    @SuppressLint({"NullAnnotationGroup"})
    public static final Object captureTraceToken(Tracer tracer, Continuation continuation) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0317, code lost:
    
        if (r0 == r2) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x018d, code lost:
    
        if (r0 == r2) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object trace(androidx.tracing.Tracer r16, java.lang.String r17, androidx.tracing.PropagationToken r18, kotlin.jvm.functions.Function1 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreTracer_androidKt.trace(androidx.tracing.Tracer, java.lang.String, androidx.tracing.PropagationToken, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
