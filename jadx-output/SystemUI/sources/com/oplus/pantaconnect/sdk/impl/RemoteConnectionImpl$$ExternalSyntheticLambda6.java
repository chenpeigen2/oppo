package com.oplus.pantaconnect.sdk.impl;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RemoteConnectionImpl$$ExternalSyntheticLambda6 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RemoteConnectionImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return RemoteConnectionImpl.registerConnectionReceiver$lambda$4((RemoteConnectionImpl) obj2, (Throwable) obj);
            case 1:
                return RemoteConnectionImpl.unregisterConnectionReceiver$lambda$7((RemoteConnectionImpl) obj2, (Throwable) obj);
            default:
                return RemoteConnectionImpl.send$lambda$1((CompletableFuture) obj2, (Throwable) obj);
        }
    }
}
