package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.res.Configuration;
import android.graphics.Region;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowDecorWindowlessWindowManager extends WindowlessWindowManager {
    public WindowDecorWindowlessWindowManager(Configuration configuration, SurfaceControl surfaceControl) {
        super(configuration, surfaceControl, (InputTransferToken) null);
    }

    public final void setTouchRegion(SurfaceControlViewHost surfaceControlViewHost, Region region) {
        setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), region);
    }
}
