package androidx.datastore.core;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StorageConnection extends Closeable {
    InterProcessCoordinator getCoordinator();

    <R> Object readScope(Function3 function3, Continuation continuation);

    Object writeScope(Function2 function2, Continuation continuation);
}
