package com.oplus.epona.ipc.remote;

import android.os.IBinder;
import com.oplus.utils.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class Dispatcher$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ Dispatcher f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        Dispatcher dispatcher = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        dispatcher.mTransferBinders.remove(str);
        dispatcher.mComponents.remove(str2);
        Logger.e("Epona->Dispatcher", "unregister cached binder: " + str, new Object[0]);
    }
}
