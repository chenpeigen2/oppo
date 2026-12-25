package io.grpc.internal;

import io.grpc.internal.GrpcUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SharedResourcePool implements ObjectPool {
    public GrpcUtil.AnonymousClass3 resource;

    @Override // io.grpc.internal.ObjectPool
    public Object getObject() {
        return SharedResourceHolder.get(this.resource);
    }

    @Override // io.grpc.internal.ObjectPool
    public final void returnObject(Object obj) {
        SharedResourceHolder.release(this.resource, obj);
    }
}
