package com.android.systemui.wallpapers;

import android.os.Process;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ImageWallpaper$$ExternalSyntheticLambda2 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = ImageWallpaper.DEBUG;
        OplusSysUiSchedMgr.getInstance().reportKeyThread("ImageWallpaper", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.SYSTEM_FOLDSCREEN_SPEED, false);
    }
}
