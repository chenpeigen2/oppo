package com.android.systemui.statusbar.phone;

import android.os.RemoteException;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AutoHideControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AutoHideControllerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AutoHideControllerImpl autoHideControllerImpl = this.f$0;
        switch (i) {
            case 0:
                autoHideControllerImpl.mStatusBar.synchronizeState();
                break;
            case 1:
                autoHideControllerImpl.mNavigationBar.synchronizeState();
                break;
            default:
                if (autoHideControllerImpl.isAnyTransientBarShown()) {
                    try {
                        autoHideControllerImpl.mWindowManagerService.hideTransientBars(autoHideControllerImpl.mDisplayId);
                        break;
                    } catch (RemoteException unused) {
                        Log.w("AutoHideController", "Cannot get WindowManager");
                    }
                }
                break;
        }
    }
}
