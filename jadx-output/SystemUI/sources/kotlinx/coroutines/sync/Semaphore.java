package kotlinx.coroutines.sync;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Semaphore {
    Object acquire(Continuation continuation);

    int getAvailablePermits();
}
