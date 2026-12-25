package androidx.activity;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FullyDrawnReporter {
    private final Executor executor;
    private final Object lock = new Object();
    private final List<Function0> onReportCallbacks = new ArrayList();
    private final Function0 reportFullyDrawn;
    private final Runnable reportRunnable;
    public boolean reportedFullyDrawn;

    public static void $r8$lambda$TKFtFHklx2CcDV3Ota5gM1TFI_Y(FullyDrawnReporter fullyDrawnReporter) {
        synchronized (fullyDrawnReporter.lock) {
            if (!fullyDrawnReporter.reportedFullyDrawn) {
                fullyDrawnReporter.reportFullyDrawn.invoke();
                fullyDrawnReporter.fullyDrawnReported();
            }
        }
    }

    public FullyDrawnReporter(Executor executor, Function0 function0) {
        this.executor = executor;
        this.reportFullyDrawn = function0;
        FullyDrawnReporter$$ExternalSyntheticLambda0 fullyDrawnReporter$$ExternalSyntheticLambda0 = new FullyDrawnReporter$$ExternalSyntheticLambda0();
        fullyDrawnReporter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.reportRunnable = fullyDrawnReporter$$ExternalSyntheticLambda0;
    }

    public final void addOnReportDrawnListener(Function0 function0) {
        boolean z;
        synchronized (this.lock) {
            if (this.reportedFullyDrawn) {
                z = true;
            } else {
                this.onReportCallbacks.add(function0);
                z = false;
            }
        }
        if (z) {
            function0.invoke();
        }
    }

    public final void fullyDrawnReported() {
        synchronized (this.lock) {
            try {
                this.reportedFullyDrawn = true;
                Iterator<T> it = this.onReportCallbacks.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.onReportCallbacks.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isFullyDrawnReported() {
        boolean z;
        synchronized (this.lock) {
            z = this.reportedFullyDrawn;
        }
        return z;
    }

    public final void removeOnReportDrawnListener(Function0 function0) {
        synchronized (this.lock) {
            this.onReportCallbacks.remove(function0);
        }
    }
}
