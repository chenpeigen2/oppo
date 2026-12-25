package com.android.systemui.wallpapers;

import android.os.HandlerThread;
import android.service.wallpaper.WallpaperService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CanvasEngineWrapper {
    WallpaperService.Engine getEngine();

    CanvasEngineEx getEngineExt();

    Object getLock();

    int getSourceFlag();

    HandlerThread getWorkThread();
}
