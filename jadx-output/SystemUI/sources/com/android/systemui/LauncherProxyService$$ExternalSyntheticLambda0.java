package com.android.systemui;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LauncherProxyService$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService f$0;

    public /* synthetic */ LauncherProxyService$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LauncherProxyService launcherProxyService = this.f$0;
        switch (i) {
            case 0:
                launcherProxyService.internalConnectToCurrentUser("runnable: startConnectionToCurrentUser");
                break;
            case 1:
                Log.w("LauncherProxyService", "Binder supposed established connection but actual connection to service timed out, trying again");
                launcherProxyService.retryConnectionWithBackoff();
                break;
            default:
                Log.w("LauncherProxyService", "Timed out waiting for previous service to clean up, binding to new one");
                launcherProxyService.mIsPrevServiceCleanedUp = true;
                launcherProxyService.maybeBindService();
                break;
        }
    }
}
