package io.grpc;

import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class HandlerRegistry {
    public List<ServerServiceDefinition> getServices() {
        return Collections.EMPTY_LIST;
    }

    public abstract ServerMethodDefinition lookupMethod(String str);
}
