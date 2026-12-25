package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.AuthenticationParams;
import com.oplus.pantaconnect.sdk.Agent;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ConnectionClientsImpl$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConnectionClientsImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ConnectionClientsImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return ConnectionClientsImpl.rejectConnection$lambda$0(this.f$0, (Agent) this.f$1);
            default:
                return ConnectionClientsImpl.authResponse$lambda$1((AuthenticationParams) this.f$1, this.f$0);
        }
    }
}
