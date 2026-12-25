package io.grpc;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServerCall {
    public abstract void close(Status status, Metadata metadata);

    public Attributes getAttributes() {
        return Attributes.EMPTY;
    }

    public String getAuthority() {
        return null;
    }

    public abstract MethodDescriptor getMethodDescriptor();

    public SecurityLevel getSecurityLevel() {
        return SecurityLevel.NONE;
    }

    public void setCompression(String str) {
    }

    public void setMessageCompression(boolean z) {
    }
}
