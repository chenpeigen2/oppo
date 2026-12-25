package com.android.systemui.recents;

import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.LauncherProxyService;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OverviewProxyRecentsImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OverviewProxyRecentsImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LauncherProxyService launcherProxyService = this.f$0.mLauncherProxyService;
        try {
            try {
                OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
                if (launcherProxyService.getProxy() != null) {
                    launcherProxyService.getProxy().onOverviewToggle();
                    launcherProxyService.notifyToggleRecentApps();
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NAVBAR, "OverviewProxyRecentsImpl", "toggleRecentApps onOverviewToggle");
                    }
                }
            } catch (RemoteException e) {
                Log.e("OverviewProxyRecentsImpl", "Cannot send toggle recents through proxy service.", e);
            }
        } finally {
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
        }
    }
}
