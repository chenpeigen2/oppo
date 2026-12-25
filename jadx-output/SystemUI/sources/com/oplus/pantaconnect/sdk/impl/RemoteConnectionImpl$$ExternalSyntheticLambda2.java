package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.sdk.connection.ConnectionReceiver;
import com.oplus.pantaconnect.sdk.connection.Payload;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RemoteConnectionImpl$$ExternalSyntheticLambda2 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteConnectionImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RemoteConnectionImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return RemoteConnectionImpl.acceptPayload$lambda$10(this.f$0, (Payload) this.f$1);
            default:
                return RemoteConnectionImpl.registerConnectionReceiver$lambda$2(this.f$0, (ConnectionReceiver) this.f$1);
        }
    }
}
