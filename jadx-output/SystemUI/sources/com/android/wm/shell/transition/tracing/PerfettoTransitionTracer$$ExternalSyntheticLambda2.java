package com.android.wm.shell.transition.tracing;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PerfettoTransitionTracer$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PerfettoTransitionTracer$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((AtomicInteger) obj).incrementAndGet();
                break;
            case 1:
                ((AtomicInteger) obj).decrementAndGet();
                break;
            default:
                ((PerfettoTransitionTracer) obj).onFlush();
                break;
        }
    }
}
