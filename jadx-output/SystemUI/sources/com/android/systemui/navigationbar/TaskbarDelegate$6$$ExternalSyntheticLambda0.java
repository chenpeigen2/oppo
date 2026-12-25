package com.android.systemui.navigationbar;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.navigationbar.TaskbarDelegate;
import com.android.systemui.shared.recents.ILauncherProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TaskbarDelegate$6$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TaskbarDelegate.AnonymousClass6 f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TaskbarDelegate.AnonymousClass6 anonymousClass6 = this.f$0;
        float f = this.f$1;
        LauncherProxyService launcherProxyService = anonymousClass6.this$0.mLauncherProxyService;
        launcherProxyService.getClass();
        try {
            ILauncherProxy iLauncherProxy = launcherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                iLauncherProxy.onNavButtonsDarkIntensityChanged(f);
            } else {
                Log.e("LauncherProxyService", "Failed to get launcher proxy to update nav buttons dark intensity");
            }
        } catch (RemoteException e) {
            Log.e("LauncherProxyService", "Failed to call onNavButtonsDarkIntensityChanged()", e);
        }
    }
}
