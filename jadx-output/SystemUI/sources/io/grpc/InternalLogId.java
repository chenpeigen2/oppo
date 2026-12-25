package io.grpc;

import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InternalLogId {
    public static final AtomicLong idAlloc = new AtomicLong();
    public String details;
    public long id;
    public String typeName;

    public static InternalLogId allocate(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return allocate(simpleName, str);
    }

    public static long getNextId() {
        return idAlloc.incrementAndGet();
    }

    public String getDetails() {
        return this.details;
    }

    public long getId() {
        return this.id;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.typeName + "<" + this.id + ">");
        String str = this.details;
        if (str != null) {
            sb.append(": (");
            sb.append(str);
            sb.append(')');
        }
        return sb.toString();
    }

    public static InternalLogId allocate(String str, String str2) {
        long nextId = getNextId();
        InternalLogId internalLogId = new InternalLogId();
        Preconditions.checkArgument(!str.isEmpty(), "empty type");
        internalLogId.typeName = str;
        internalLogId.details = str2;
        internalLogId.id = nextId;
        VarHandle.storeStoreFence();
        return internalLogId;
    }
}
