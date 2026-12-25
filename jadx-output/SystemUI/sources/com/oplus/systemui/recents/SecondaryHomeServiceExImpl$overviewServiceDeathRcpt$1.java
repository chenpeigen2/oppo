package com.oplus.systemui.recents;

import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecondaryHomeServiceExImpl$overviewServiceDeathRcpt$1 implements IBinder.DeathRecipient {
    public /* synthetic */ SecondaryHomeServiceExImpl this$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.this$0.startConnectionToCurrentUser$1();
    }
}
