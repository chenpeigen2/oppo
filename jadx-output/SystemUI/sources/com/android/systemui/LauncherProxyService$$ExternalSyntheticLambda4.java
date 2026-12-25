package com.android.systemui;

import android.os.IBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LauncherProxyService$$ExternalSyntheticLambda4 implements IBinder.DeathRecipient {
    public /* synthetic */ LauncherProxyService f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        LauncherProxyService launcherProxyService = this.f$0;
        launcherProxyService.mIsPrevServiceCleanedUp = true;
        launcherProxyService.startConnectionToCurrentUser();
    }
}
