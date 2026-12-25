package com.android.systemui.coroutines;

import com.android.app.tracing.coroutines.TraceContextElementKt;
import kotlin.coroutines.CoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class TracingKt {
    public static final CoroutineContext newTracingContext(String str) {
        return TraceContextElementKt.createCoroutineTracingContext(str, false, false, true, false, false);
    }
}
