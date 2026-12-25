package io.grpc;

import io.grpc.Context;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreadLocalContextStorage extends Context.Storage {
    public static final Logger log = Logger.getLogger(ThreadLocalContextStorage.class.getName());
    public static final ThreadLocal localContext = new ThreadLocal();
}
