package com.oplus.epona.internal;

import android.os.IBinder;
import com.oplus.utils.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BinderCache$$ExternalSyntheticLambda0 implements IBinder.DeathRecipient {
    public /* synthetic */ BinderCache f$0;
    public /* synthetic */ String f$1;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        BinderCache binderCache = this.f$0;
        String str = this.f$1;
        binderCache.mCache.remove(str);
        Logger.e("Epona->BinderCache", "unregister cached binder： " + str, new Object[0]);
    }
}
