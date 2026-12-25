package com.android.systemui.compose;

import android.os.Trace;
import androidx.compose.runtime.CompositionTracer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CompositionSlicesTracing$enable$1 implements CompositionTracer {
    @Override // androidx.compose.runtime.CompositionTracer
    public final void traceEventStart(int i, int i2, int i3, String str) {
        Trace.traceBegin(4096L, str);
    }
}
