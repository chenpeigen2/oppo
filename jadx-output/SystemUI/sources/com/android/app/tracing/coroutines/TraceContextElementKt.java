package com.android.app.tracing.coroutines;

import java.lang.StackWalker;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import java.util.stream.Stream;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TraceContextElementKt {
    public static final String COROUTINE_EXECUTION = "coroutine execution;";
    public static final String TAG = "CoroutineTracing";
    private static final TraceDataThreadLocal traceThreadLocal = new TraceDataThreadLocal();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.app.tracing.coroutines.TraceContextElementKt$parseStackForName$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ StringBuilder $sb;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            StackWalker.StackFrame stackFrame = (StackWalker.StackFrame) obj;
            if (StringsKt__StringsJVMKt.startsWith(stackFrame.getMethodName(), "invokeSuspend", false)) {
                if (this.$sb.length() != 0) {
                    this.$sb.append("<~");
                }
                StringBuilder sb = this.$sb;
                String className = stackFrame.getClassName();
                sb.append(StringsKt__StringsKt.substringAfterLast(className, '.', className));
            }
        }
    }

    public static final CoroutineContext createCoroutineTracingContext(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return EmptyCoroutineContext.INSTANCE;
    }

    public static /* synthetic */ void getCOROUTINE_EXECUTION$annotations() {
    }

    public static /* synthetic */ void getDEBUG$annotations() {
    }

    public static /* synthetic */ void getTAG$annotations() {
    }

    public static final TraceDataThreadLocal getTraceThreadLocal() {
        return traceThreadLocal;
    }

    public static /* synthetic */ void getTraceThreadLocal$annotations() {
    }

    public static final String parseStackForName(Stream<StackWalker.StackFrame> stream) {
        StringBuilder sb = new StringBuilder();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$sb = sb;
        VarHandle.storeStoreFence();
        stream.forEach(anonymousClass1);
        return sb.toString();
    }
}
