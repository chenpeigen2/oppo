package com.oplus.posteffect.manager;

import android.os.IBinder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ServiceConnector$$ExternalSyntheticLambda1 implements IBinder.DeathRecipient {
    public /* synthetic */ ServiceConnector f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        ServiceConnector serviceConnector = this.f$0;
        ServiceConnector$$ExternalSyntheticLambda0 serviceConnector$$ExternalSyntheticLambda0 = new ServiceConnector$$ExternalSyntheticLambda0(2);
        serviceConnector$$ExternalSyntheticLambda0.f$0 = serviceConnector;
        VarHandle.storeStoreFence();
        serviceConnector.runInWorkThread(serviceConnector$$ExternalSyntheticLambda0);
    }
}
