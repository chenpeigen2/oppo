package com.oplus.tingle.ipc;

import android.os.IBinder;
import com.oplus.tingle.ipc.utils.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class Slave$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Slave.sMaster = null;
        Logger.e("Slave", "sMaster binder died.", new Object[0]);
    }
}
