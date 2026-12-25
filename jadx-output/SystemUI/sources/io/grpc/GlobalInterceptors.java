package io.grpc;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GlobalInterceptors {
    public static synchronized List<ClientInterceptor> getClientInterceptors() {
        return null;
    }

    public static synchronized List<ServerInterceptor> getServerInterceptors() {
        return null;
    }

    public static synchronized List<ServerStreamTracer$Factory> getServerStreamTracerFactories() {
        return null;
    }
}
