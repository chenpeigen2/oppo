package com.android.systemui.keyguard;

import android.app.IWallpaperManager;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class WakefulnessLifecycle$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WakefulnessLifecycle f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WakefulnessLifecycle wakefulnessLifecycle = this.f$0;
        switch (i) {
            case 0:
                IWallpaperManager iWallpaperManager = wakefulnessLifecycle.mWallpaperManagerService;
                if (iWallpaperManager != null) {
                    try {
                        Point point = wakefulnessLifecycle.mLastWakeOriginLocation;
                        iWallpaperManager.notifyWakingUp(point.x, point.y, new Bundle());
                        KgdLogUtil.i("WakefulnessLifecycle", "notify wallpaper serviece WakingUp");
                        break;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                break;
            default:
                IWallpaperManager iWallpaperManager2 = wakefulnessLifecycle.mWallpaperManagerService;
                if (iWallpaperManager2 != null) {
                    try {
                        Point point2 = wakefulnessLifecycle.mLastSleepOriginLocation;
                        iWallpaperManager2.notifyGoingToSleep(point2.x, point2.y, new Bundle());
                        KgdLogUtil.i("WakefulnessLifecycle", "notify wallpaper serviece notifyGoingToSleep");
                        break;
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                break;
        }
    }
}
