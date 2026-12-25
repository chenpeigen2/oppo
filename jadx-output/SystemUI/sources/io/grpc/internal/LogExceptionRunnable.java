package io.grpc.internal;

import com.google.common.base.Throwables;
import io.grpc.internal.SharedResourceHolder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LogExceptionRunnable implements Runnable {
    public static final Logger log = Logger.getLogger(LogExceptionRunnable.class.getName());
    public SharedResourceHolder.AnonymousClass2 task;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.task.run();
        } catch (Throwable th) {
            log.log(Level.SEVERE, "Exception while executing runnable " + this.task, th);
            Throwables.throwIfUnchecked(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + this.task + ")";
    }
}
