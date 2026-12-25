package io.grpc.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FixedObjectPool implements ObjectPool {
    public Object object;

    @Override // io.grpc.internal.ObjectPool
    public Object getObject() {
        return this.object;
    }

    @Override // io.grpc.internal.ObjectPool
    public final void returnObject(Object obj) {
    }
}
