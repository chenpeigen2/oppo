package io.grpc;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ServerMethodDefinition {
    public final ServerCallHandler handler;
    public final MethodDescriptor method;

    public ServerMethodDefinition(MethodDescriptor methodDescriptor, ServerCallHandler serverCallHandler) {
        this.method = methodDescriptor;
        this.handler = serverCallHandler;
    }

    public MethodDescriptor getMethodDescriptor() {
        return this.method;
    }

    public ServerCallHandler getServerCallHandler() {
        return this.handler;
    }
}
