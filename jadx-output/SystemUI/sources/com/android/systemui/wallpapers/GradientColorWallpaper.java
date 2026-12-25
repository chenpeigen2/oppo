package com.android.systemui.wallpapers;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.service.wallpaper.WallpaperService;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.core.graphics.ColorUtils;
import com.android.wm.shell.windowdecor.common.ThemeUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientColorWallpaper extends WallpaperService {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "GradientColorWallpaper";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GradientColorWallpaperEngine extends WallpaperService.Engine {
        @Override // android.service.wallpaper.WallpaperService.Engine
        public void onSurfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            Context displayContext = getDisplayContext();
            if (displayContext == null) {
                return;
            }
            Surface surface = surfaceHolder.getSurface();
            Canvas canvasLockHardwareCanvas = null;
            try {
                try {
                    canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                    RectF rectF = new RectF(surfaceHolder.getSurfaceFrame());
                    int color = displayContext.getColor(R.color.profile_badge_2);
                    int alphaComponent = ColorUtils.setAlphaComponent(displayContext.getColor(R.color.profile_badge_2_dark), ThemeUtilsKt.OPACITY_60);
                    Paint paint = new Paint();
                    paint.setColor(color);
                    canvasLockHardwareCanvas.drawRect(rectF, paint);
                    float dimensionPixelSize = displayContext.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.gradient_color_wallpaper_center_offset);
                    float f = -dimensionPixelSize;
                    float fHeight = ((dimensionPixelSize * 2.0f) + rectF.height()) - dimensionPixelSize;
                    float fWidth = dimensionPixelSize + rectF.width();
                    float fWidth2 = (rectF.width() / 2.0f) + dimensionPixelSize;
                    Paint paint2 = new Paint();
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    paint2.setShader(new RadialGradient(f, fHeight, fWidth2, alphaComponent, color, tileMode));
                    canvasLockHardwareCanvas.drawCircle(f, fHeight, fWidth2, paint2);
                    Paint paint3 = new Paint();
                    paint3.setShader(new RadialGradient(fWidth, f, fWidth2, alphaComponent, color, tileMode));
                    canvasLockHardwareCanvas.drawCircle(fWidth, f, fWidth2, paint3);
                    boolean z = (displayContext.getResources().getConfiguration().uiMode & 48) == 32;
                    int alphaComponent2 = ColorUtils.setAlphaComponent(z ? -16777216 : -1, 87);
                    Paint paint4 = new Paint();
                    paint4.setXfermode(new PorterDuffXfermode(z ? PorterDuff.Mode.DARKEN : PorterDuff.Mode.LIGHTEN));
                    paint4.setColor(alphaComponent2);
                    canvasLockHardwareCanvas.drawRect(rectF, paint4);
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                } catch (IllegalStateException e) {
                    Log.d(GradientColorWallpaper.TAG, "Fail to draw in the canvas", e);
                    if (canvasLockHardwareCanvas != null) {
                        surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.service.wallpaper.WallpaperService
    public WallpaperService.Engine onCreateEngine() {
        GradientColorWallpaperEngine gradientColorWallpaperEngine = new GradientColorWallpaperEngine(this);
        gradientColorWallpaperEngine.setShowForAllUsers(true);
        return gradientColorWallpaperEngine;
    }
}
