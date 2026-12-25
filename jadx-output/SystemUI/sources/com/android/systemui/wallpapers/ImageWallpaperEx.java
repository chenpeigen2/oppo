package com.android.systemui.wallpapers;

import android.content.Context;
import android.os.HandlerThread;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ImageWallpaperEx {
    public CanvasEngineEx newCanvasEngineExt(CanvasEngineWrapper canvasEngineWrapper) {
        return new CanvasEngineEx();
    }

    public void onCommandRedrawNeeded(int i) {
    }

    public void onCreate(Context context, HandlerThread handlerThread) {
    }

    public void onDestroy() {
    }

    public void onDrawn() {
    }

    public void onEngineCreate(int i) {
    }

    public void onEngineDestroy(int i) {
    }

    public void onOffsetsChanged(int i) {
    }

    public void onSurfaceRedrawNeeded(int i) {
    }

    public void onVisibilityChanged(int i, boolean z) {
    }

    public boolean shouldZoomOutWallpaper(Context context, int i) {
        return true;
    }
}
