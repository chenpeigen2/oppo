package com.oplus.pantaconnect.sdk.impl;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RemoteConnectionImpl$$ExternalSyntheticLambda3 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteConnectionImpl f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ RemoteConnectionImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return RemoteConnectionImpl.rejectPayload$lambda$8(this.f$0, this.f$1);
            default:
                return RemoteConnectionImpl.cancelPayload$lambda$9(this.f$0, this.f$1);
        }
    }
}
