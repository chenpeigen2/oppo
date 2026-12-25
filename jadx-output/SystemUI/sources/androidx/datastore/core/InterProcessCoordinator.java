package androidx.datastore.core;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface InterProcessCoordinator {
    Flow getUpdateNotifications();

    Object getVersion(Continuation continuation);

    Object incrementAndGetVersion(Continuation continuation);

    <T> Object lock(Function1 function1, Continuation continuation);

    <T> Object tryLock(Function2 function2, Continuation continuation);
}
