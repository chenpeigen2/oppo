package io.grpc.internal;

import io.grpc.Attributes;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class GrpcAttributes {
    public static final Attributes.Key ATTR_SECURITY_LEVEL = Attributes.Key.create("io.grpc.internal.GrpcAttributes.securityLevel");

    static {
        Attributes.Key.create("io.grpc.internal.GrpcAttributes.clientEagAttrs");
    }
}
