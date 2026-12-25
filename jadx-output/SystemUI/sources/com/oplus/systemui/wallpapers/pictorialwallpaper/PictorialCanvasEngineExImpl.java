package com.oplus.systemui.wallpapers.pictorialwallpaper;

import android.app.WallpaperManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import android.view.SurfaceHolder;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.SoftReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PictorialCanvasEngineExImpl extends DefaultCanvasEngineExImpl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PictorialCanvasEngineExImpl";
    private Rect cacheRect;
    private Bitmap curBitmap;
    public boolean hasForceRefreshedAfterRebootPictorialChange;
    public boolean isBitmapReloadRequired;
    public boolean isLastDrawBitmapFromPictorial;
    private Bitmap lastBitmapGivenToImageWallpaper;
    private SoftReference<Bitmap> lastPictorialFrameRef;
    private final OplusLockScreenWallpaperController lockScreenWallpaper;
    private final OplusWallpaperAnimControllerImpl oplusWallpaperAnimController;
    private PictorialMediator pictorialMediator;
    private SurfaceHolder surfaceHolder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public PictorialCanvasEngineExImpl(CanvasEngineWrapper canvasEngineWrapper, OplusLockScreenWallpaperController oplusLockScreenWallpaperController, OplusWallpaperAnimControllerImpl oplusWallpaperAnimControllerImpl) {
        super(canvasEngineWrapper);
        this.lockScreenWallpaper = oplusLockScreenWallpaperController;
        this.oplusWallpaperAnimController = oplusWallpaperAnimControllerImpl;
    }

    public final Bitmap callSuperGetBitmap(WallpaperManager wallpaperManager, int i, int i2) {
        Bitmap bitmapCreateCenterCropBitmapIfNeedForPhone;
        SurfaceHolder surfaceHolder;
        Bitmap bitmap = super.getBitmap(wallpaperManager, i, i2);
        if (bitmap == null) {
            return null;
        }
        if (this.lockScreenWallpaper.isPictorialReboot()) {
            LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "need forbid redraw", null, 8);
            return bitmap;
        }
        Rect rect = this.cacheRect;
        if (rect != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "PictorialCanvasEngineExImpl-->".concat("targetRect=" + rect));
            }
            bitmapCreateCenterCropBitmapIfNeedForPhone = PictorialUtils.createCenterCropBitmapIfNeed(bitmap, rect.width(), rect.height(), bitmap.getConfig());
        } else {
            bitmapCreateCenterCropBitmapIfNeedForPhone = PictorialUtils.createCenterCropBitmapIfNeedForPhone(getEngine().getDisplayContext(), bitmap, bitmap.getConfig());
        }
        if ((bitmap.getWidth() != bitmapCreateCenterCropBitmapIfNeedForPhone.getWidth() || bitmap.getHeight() != bitmapCreateCenterCropBitmapIfNeedForPhone.getHeight()) && (surfaceHolder = this.surfaceHolder) != null) {
            setFixedSize(surfaceHolder, bitmapCreateCenterCropBitmapIfNeedForPhone.getWidth(), bitmapCreateCenterCropBitmapIfNeedForPhone.getHeight(), null);
        }
        if (!bitmap.equals(bitmapCreateCenterCropBitmapIfNeedForPhone)) {
            bitmap.recycle();
        }
        return bitmapCreateCenterCropBitmapIfNeedForPhone;
    }

    public final Bitmap copyLastPictorialFrameForDraw() {
        Bitmap bitmap;
        SoftReference<Bitmap> softReference = this.lastPictorialFrameRef;
        if (softReference == null || (bitmap = softReference.get()) == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            return bitmap.copy(config, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ae  */
    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Bitmap getBitmap(android.app.WallpaperManager r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.wallpapers.pictorialwallpaper.PictorialCanvasEngineExImpl.getBitmap(android.app.WallpaperManager, int, int):android.graphics.Bitmap");
    }

    public final Bitmap getCurrentWallpaperBitmapLocked(boolean z) {
        Bitmap bitmap;
        if (z || (bitmap = this.curBitmap) == null || bitmap.isRecycled()) {
            this.curBitmap = this.lockScreenWallpaper.copyWallpaperBitmap();
        }
        Bitmap bitmap2 = this.curBitmap;
        if (bitmap2 != null && bitmap2.isRecycled()) {
            this.curBitmap = null;
        }
        Bitmap bitmap3 = this.curBitmap;
        Boolean boolValueOf = bitmap3 != null ? Boolean.valueOf(bitmap3.isRecycled()) : null;
        Bitmap bitmap4 = this.curBitmap;
        Integer numValueOf = bitmap4 != null ? Integer.valueOf(bitmap4.getWidth()) : null;
        Bitmap bitmap5 = this.curBitmap;
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "getCurrentWallpaperBitmap curBitmap=" + bitmap3 + " forceRefresh=" + z + "recycle=" + boolValueOf + " w=" + numValueOf + " h=" + (bitmap5 != null ? Integer.valueOf(bitmap5.getHeight()) : null), null, 8);
        return this.curBitmap;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public boolean isBitmapReloadRequired(Bitmap bitmap) {
        return this.isBitmapReloadRequired;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public final boolean isNeedForbidRedraw() {
        return this.lockScreenWallpaper.isPictorialReboot();
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public final boolean isNeedForceDraw() {
        return true;
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void onCreate(SurfaceHolder surfaceHolder) {
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "onCreate", null, 8);
        this.surfaceHolder = surfaceHolder;
        setWallpaperTouchEnable(false);
        this.pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public final void onDestroy() {
        Bitmap bitmap;
        super.onDestroy();
        synchronized (((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getLock()) {
            SoftReference<Bitmap> softReference = this.lastPictorialFrameRef;
            if (softReference != null && (bitmap = softReference.get()) != null) {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
            this.lastPictorialFrameRef = null;
        }
        LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "onDestroy", null, 8);
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        super.onSurfaceChanged(surfaceHolder, i, i2, i3);
        setBitmapReloadRequired(true);
        this.oplusWallpaperAnimController.onPictorialWallpaperSurfaceChanged();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.graphics.Rect peekBitmapDimensions(android.app.WallpaperManager r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.wallpapers.pictorialwallpaper.PictorialCanvasEngineExImpl.peekBitmapDimensions(android.app.WallpaperManager, int):android.graphics.Rect");
    }

    public final void releaseUndeliveredCurBitmap() {
        synchronized (((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getLock()) {
            try {
                Bitmap bitmap = this.curBitmap;
                if (bitmap == null) {
                    return;
                }
                if (bitmap == this.lastBitmapGivenToImageWallpaper) {
                    return;
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                this.curBitmap = null;
                LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, "release leftover curBitmap=" + bitmap, null, 8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void rememberLastPictorialFrame(Bitmap bitmap, boolean z) {
        Bitmap bitmap2;
        if (bitmap.isRecycled()) {
            return;
        }
        SoftReference<Bitmap> softReference = this.lastPictorialFrameRef;
        Bitmap bitmap3 = softReference != null ? softReference.get() : null;
        if (z || bitmap3 == null || bitmap3.isRecycled() || bitmap3.getWidth() != bitmap.getWidth() || bitmap3.getHeight() != bitmap.getHeight()) {
            SoftReference<Bitmap> softReference2 = this.lastPictorialFrameRef;
            if (softReference2 != null && (bitmap2 = softReference2.get()) != null) {
                if (bitmap2.isRecycled()) {
                    bitmap2 = null;
                }
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
            }
            this.lastPictorialFrameRef = null;
            try {
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                this.lastPictorialFrameRef = new SoftReference<>(bitmap.copy(config, false));
            } catch (OutOfMemoryError unused) {
                this.lastPictorialFrameRef = null;
            }
        }
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public final void resetBitmap() {
        synchronized (((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getLock()) {
            this.curBitmap = null;
            this.lastBitmapGivenToImageWallpaper = null;
            this.lockScreenWallpaper.releaseDrawable();
            this.cacheRect = null;
        }
    }

    public final void setBitmapReloadRequired(boolean z) {
        if (z != this.isBitmapReloadRequired) {
            this.isBitmapReloadRequired = z;
            LogUtil.i$default(LogUtil.TAG_WALLPAPER, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("setBitmapReloadRequired to ", z), null, 8);
        }
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void setFixedSize(SurfaceHolder surfaceHolder, int i, int i2, DelayableExecutor delayableExecutor) {
        surfaceHolder.setFixedSize(i, i2);
    }
}
