package com.android.systemui.wallpapers;

import android.app.WallpaperManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.SurfaceHolder;
import com.android.systemui.util.concurrency.DelayableExecutor;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CanvasEngineEx {
    public boolean canResetForceDraw() {
        return true;
    }

    public Bitmap getBitmap(WallpaperManager wallpaperManager, int i, int i2) {
        return wallpaperManager.getBitmapAsUser(i, false, i2, true);
    }

    public boolean getFoldStatusChange() {
        return false;
    }

    public boolean isBitmapReloadRequired(Bitmap bitmap) {
        return false;
    }

    public boolean isHoldingBitmap(Bitmap bitmap) {
        return false;
    }

    public boolean isNeedForbidRedraw() {
        return false;
    }

    public boolean isNeedForceDraw() {
        return false;
    }

    public Pair<Boolean, Bundle> onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
        return new Pair<>(Boolean.FALSE, null);
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onCreate(SurfaceHolder surfaceHolder) {
    }

    public void onDestroy() {
    }

    public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    public void onSurfaceSizeSet(int i, int i2) {
    }

    public Rect peekBitmapDimensions(WallpaperManager wallpaperManager) {
        Rect rectPeekBitmapDimensions = wallpaperManager.peekBitmapDimensions();
        return rectPeekBitmapDimensions == null ? new Rect(0, 0, 0, 0) : rectPeekBitmapDimensions;
    }

    public void reportFinishEngineDrawn(Rect rect) {
    }

    public void resetBitmap() {
    }

    public void setFixedSize(SurfaceHolder surfaceHolder, int i, int i2, DelayableExecutor delayableExecutor) {
        surfaceHolder.setFixedSize(i, i2);
    }

    public void setFoldStatusChange(boolean z) {
    }

    public void setLastDrawnSurfaceSize(Rect rect) {
    }

    public void setNeedForceDraw(boolean z) {
    }

    public boolean wallpaperSupportsWcg(WallpaperManager wallpaperManager, int i, Bitmap bitmap) {
        return wallpaperManager.wallpaperSupportsWcg(i);
    }

    public Rect peekBitmapDimensions(WallpaperManager wallpaperManager, int i) {
        Rect rectPeekBitmapDimensions = wallpaperManager.peekBitmapDimensions(i);
        return rectPeekBitmapDimensions == null ? new Rect(0, 0, 0, 0) : rectPeekBitmapDimensions;
    }
}
