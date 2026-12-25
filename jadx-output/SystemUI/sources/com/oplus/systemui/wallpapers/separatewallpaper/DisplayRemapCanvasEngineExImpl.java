package com.oplus.systemui.wallpapers.separatewallpaper;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.view.SurfaceHolder;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.android.systemui.wallpapers.ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.utils.WallpaperUtilKt;
import com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DisplayRemapCanvasEngineExImpl extends DefaultCanvasEngineExImpl {
    private Bitmap cacheBitmap;
    public int cacheBitmapWallpaperId;
    private final AtomicInteger currentDisplayFlag;
    public boolean drawFrameOnSurfaceChange;
    public boolean foldStatusChange;
    public boolean isBitmapReloadRequired;
    public boolean isLockscreenLiveWallpaperEnabled;
    private final AtomicBoolean isPreBitmapRecycleRunnableScheduled;
    private final AtomicReference<Rect> lastDrawnSurfaceSize;
    private final AtomicReference<Rect> lastRequestSurfaceSize;
    private final DelayableExecutor longExecutor;
    private final AtomicInteger pendingDisplayFlag;
    private Bitmap preloadBitmap;
    private Runnable preloadBitmapRecycleRunnable;
    public SurfaceHolder surfaceHolder;
    public WallpaperManager wallpaperManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.wallpapers.separatewallpaper.DisplayRemapCanvasEngineExImpl$onDestroy$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DisplayRemapCanvasEngineExImpl this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Object lock = ((ImageWallpaper.CanvasEngine.AnonymousClass1) this.this$0.getEngineWrapper()).getLock();
                    DisplayRemapCanvasEngineExImpl displayRemapCanvasEngineExImpl = this.this$0;
                    synchronized (lock) {
                        try {
                            DisplayRemapCanvasEngineExImpl.super.onDestroy();
                            Bitmap bitmap = displayRemapCanvasEngineExImpl.preloadBitmap;
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            displayRemapCanvasEngineExImpl.preloadBitmap = null;
                            Bitmap bitmap2 = displayRemapCanvasEngineExImpl.cacheBitmap;
                            if (bitmap2 != null) {
                                bitmap2.recycle();
                            }
                            displayRemapCanvasEngineExImpl.cacheBitmap = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                default:
                    DisplayRemapCanvasEngineExImpl displayRemapCanvasEngineExImpl2 = this.this$0;
                    synchronized (((ImageWallpaper.CanvasEngine.AnonymousClass1) displayRemapCanvasEngineExImpl2.getEngineWrapper()).getLock()) {
                        displayRemapCanvasEngineExImpl2.onDisplayFlagChanged();
                    }
                    return;
            }
        }
    }

    public DisplayRemapCanvasEngineExImpl(CanvasEngineWrapper canvasEngineWrapper, DelayableExecutor delayableExecutor) {
        super(canvasEngineWrapper);
        this.longExecutor = delayableExecutor;
        this.pendingDisplayFlag = new AtomicInteger(0);
        this.currentDisplayFlag = new AtomicInteger(0);
        this.lastRequestSurfaceSize = new AtomicReference<>(new Rect(0, 0, 0, 0));
        this.lastDrawnSurfaceSize = new AtomicReference<>(new Rect(0, 0, 0, 0));
        this.isPreBitmapRecycleRunnableScheduled = new AtomicBoolean(false);
        DisplayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1 displayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1 = new DisplayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1();
        displayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1.$engineWrapper = canvasEngineWrapper;
        displayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.preloadBitmapRecycleRunnable = displayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1;
    }

    private final int getFlatDisplaySystemWallpaperId() {
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager == null) {
            wallpaperManager = null;
        }
        return wallpaperManager.getWallpaperIdForUser(17, -2);
    }

    private final Bitmap getPreloadBitmap() {
        Bitmap bitmap = this.preloadBitmap;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("getPreloadBitmap: " + bitmap + " " + this.isPreBitmapRecycleRunnableScheduled.get()));
        }
        if (this.isPreBitmapRecycleRunnableScheduled.compareAndSet(false, true)) {
            HandlerThread workThread = ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getWorkThread();
            if (workThread != null) {
                workThread.getThreadHandler().postDelayed(this.preloadBitmapRecycleRunnable, 1000L);
            } else {
                this.preloadBitmap = null;
            }
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        return bitmap;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public final boolean canResetForceDraw() {
        Rect rect = this.lastDrawnSurfaceSize.get();
        Rect rect2 = this.lastRequestSurfaceSize.get();
        boolean z = !rect.isEmpty() && rect.equals(rect2);
        if (!z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            int wallpaperFlags = getEngine().getWallpaperFlags();
            StringBuilder sb = new StringBuilder("canResetForceDraw target: ");
            sb.append(rect2);
            sb.append(" dest: ");
            sb.append(rect);
            sb.append(" wallpaperType: ");
            MobileInputLogger$$ExternalSyntheticOutline0.m(wallpaperFlags, "DisplayRemapEngineEx-->", "SystemUi--Wallpaper", sb);
        }
        return z;
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public Bitmap getBitmap(WallpaperManager wallpaperManager, int i, int i2) {
        int i3 = this.currentDisplayFlag.get();
        if (!this.isLockscreenLiveWallpaperEnabled) {
            i2 = 1;
        }
        Bitmap preloadBitmap = getPreloadBitmap();
        if (preloadBitmap != null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->getBitmap use preload");
            }
            return preloadBitmap;
        }
        Bitmap cacheBitmap = getCacheBitmap(i3);
        if (cacheBitmap == null) {
            return getBitmapInternal(wallpaperManager, i, i2, i3);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->getBitmap use cache");
        }
        return cacheBitmap;
    }

    public final Bitmap getBitmapInternal(WallpaperManager wallpaperManager, int i, int i2, int i3) {
        Bitmap bitmap;
        Trace.traceBegin(8L, "DisplayRemapEngineEx#getBitmapInternal");
        int i4 = i2 | i3;
        Bitmap bitmapAsUser = wallpaperManager.getBitmapAsUser(i, false, i4);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("which = 0x", Integer.toHexString(i4), "DisplayRemapEngineEx-->", "SystemUi--Wallpaper");
        }
        if (bitmapAsUser != null && i3 == 16) {
            if (bitmapAsUser.isRecycled()) {
                LogUtil.w$default(LogUtil.TAG_WALLPAPER, "DisplayRemapEngineEx", "setCacheBitmap bitmap is recycled", null, 8);
            } else {
                if (!Intrinsics.areEqual(this.cacheBitmap, bitmapAsUser) && (bitmap = this.cacheBitmap) != null) {
                    bitmap.recycle();
                }
                this.cacheBitmap = bitmapAsUser;
                this.cacheBitmapWallpaperId = getFlatDisplaySystemWallpaperId();
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                    Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("setCacheBitmap set cache with id=" + this.cacheBitmapWallpaperId + " cacheBitmap=" + this.cacheBitmap));
                }
            }
        }
        Trace.traceEnd(8L);
        return bitmapAsUser;
    }

    public final Bitmap getCacheBitmap(int i) {
        if (i != 16) {
            return null;
        }
        Bitmap bitmap = this.cacheBitmap;
        int i2 = this.cacheBitmapWallpaperId;
        if (bitmap == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->getCacheBitmap no cache");
            }
            return null;
        }
        if (!bitmap.isRecycled()) {
            if (i2 == getFlatDisplaySystemWallpaperId()) {
                return bitmap;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->getCacheBitmap cache is expired");
            }
            return null;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("getCacheBitmap cache is recycled cacheBitmap=" + this.cacheBitmap));
        }
        this.cacheBitmap = null;
        return null;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public boolean getFoldStatusChange() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("getFoldStatusChange : ", "DisplayRemapEngineEx-->", "SystemUi--Wallpaper", this.foldStatusChange);
        }
        return this.foldStatusChange;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public boolean isBitmapReloadRequired(Bitmap bitmap) {
        boolean z = this.isBitmapReloadRequired;
        this.isBitmapReloadRequired = false;
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->isBitmapReloadRequired=true");
        }
        return z;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public boolean isHoldingBitmap(Bitmap bitmap) {
        return Intrinsics.areEqual(bitmap, this.cacheBitmap) || Intrinsics.areEqual(bitmap, this.preloadBitmap);
    }

    public final void notifyEngineDrawingState(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", KeyguardVFXController$$ExternalSyntheticOutline0.m("notifyEngineDrawingState drawing: ", getEngine().getWallpaperFlags(), " wallpaperType: ", "DisplayRemapEngineEx-->", z));
        }
        if (z) {
            getEngine().onCommand("wallpaper.wait.engine.drawn", 1, 0, 0, null, false);
        } else {
            getEngine().onCommand("wallpaper.wait.engine.drawn", 0, 0, 0, null, false);
        }
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public Pair<Boolean, Bundle> onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
        boolean z2;
        if (Intrinsics.areEqual(str, "switchPhysicalDisplay")) {
            z2 = true;
            z2 = true;
            if (i == 16 || i == 32) {
                setFoldStatusChange(true);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                    Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("onSwitchingDisplay foldStatusChange=" + this.foldStatusChange + " "));
                }
                notifyEngineDrawingState(true);
                this.pendingDisplayFlag.set(i);
                DelayableExecutor delayableExecutor = this.longExecutor;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(z2 ? 1 : 0);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                delayableExecutor.executeAtTime(anonymousClass1, 0L);
            } else {
                LogUtil.w$default(LogUtil.TAG_WALLPAPER, "DisplayRemapEngineEx", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onSwitchingDisplay ignore illegal flag="), null, 8);
            }
        } else {
            z2 = false;
        }
        return new Pair<>(Boolean.valueOf(z2), null);
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void onCreate(SurfaceHolder surfaceHolder) {
        super.onCreate(surfaceHolder);
        this.surfaceHolder = surfaceHolder;
        WallpaperManager wallpaperManager = WallpaperManager.getInstance(getEngine().getDisplayContext());
        this.wallpaperManager = wallpaperManager;
        if (wallpaperManager == null) {
            wallpaperManager = null;
        }
        this.isLockscreenLiveWallpaperEnabled = wallpaperManager.isLockscreenLiveWallpaperEnabled();
        Context displayContext = getEngine().getDisplayContext();
        int i = 16;
        if (displayContext != null && Settings.Global.getInt(displayContext.getContentResolver(), "oplus_system_folding_mode", 1) != 1) {
            i = 32;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "initDisplayFlag=", "DisplayRemapEngineEx-->", "SystemUi--Wallpaper");
        }
        this.currentDisplayFlag.set(i);
        this.pendingDisplayFlag.set(i);
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public final void onDestroy() {
        DelayableExecutor delayableExecutor = this.longExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }

    public final void onDisplayFlagChanged() throws IOException {
        boolean z;
        Handler threadHandler;
        Trace.traceBegin(8L, "DisplayRemapEngineEx#onDisplayFlagChanged");
        int i = this.pendingDisplayFlag.get();
        int i2 = this.currentDisplayFlag.get();
        if (i == i2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "onDisplayFlagChange flag=", " isn't changed", "DisplayRemapEngineEx-->", "SystemUi--Wallpaper");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onDisplayFlagChange from ", i2, i, " to ", "DisplayRemapEngineEx-->"));
        }
        this.currentDisplayFlag.set(i);
        boolean z2 = true;
        this.isBitmapReloadRequired = true;
        Rect rect = this.lastRequestSurfaceSize.get();
        WallpaperManager wallpaperManager = this.wallpaperManager;
        if (wallpaperManager == null) {
            wallpaperManager = null;
        }
        int sourceFlag = ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getSourceFlag();
        if (!this.isLockscreenLiveWallpaperEnabled) {
            sourceFlag = 1;
        }
        Rect rectPeekBitmapDimensions = peekBitmapDimensions(wallpaperManager, sourceFlag);
        if (Intrinsics.areEqual(rectPeekBitmapDimensions, rect)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("updateSurfaceSize size=" + rectPeekBitmapDimensions + " isn't change"));
            }
            z = false;
        } else {
            rect.set(rectPeekBitmapDimensions);
            z = true;
        }
        HandlerThread workThread = ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getWorkThread();
        if (workThread != null && (threadHandler = workThread.getThreadHandler()) != null) {
            threadHandler.removeCallbacks(this.preloadBitmapRecycleRunnable);
        }
        this.preloadBitmapRecycleRunnable.run();
        if (z || this.drawFrameOnSurfaceChange) {
            this.drawFrameOnSurfaceChange = true;
            int i3 = this.currentDisplayFlag.get();
            int sourceFlag2 = ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).getSourceFlag();
            if (!this.isLockscreenLiveWallpaperEnabled) {
                sourceFlag2 = 1;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("preloadBitmap user=-2 display=", i3, sourceFlag2, " type=", "DisplayRemapEngineEx-->"));
            }
            Bitmap cacheBitmap = getCacheBitmap(i3);
            if (cacheBitmap == null || cacheBitmap.isRecycled()) {
                WallpaperManager wallpaperManager2 = this.wallpaperManager;
                if (wallpaperManager2 == null) {
                    wallpaperManager2 = null;
                }
                cacheBitmap = getBitmapInternal(wallpaperManager2, -2, sourceFlag2, i3);
                z2 = false;
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("getCacheBitmap cacheBitmap=" + cacheBitmap));
            }
            this.preloadBitmap = cacheBitmap;
            if (z2) {
                notifyEngineDrawingState(false);
            }
        } else {
            notifyEngineDrawingState(false);
            ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).this$1.drawFrameInternal();
        }
        if (z || this.drawFrameOnSurfaceChange) {
            Rect rect2 = this.lastRequestSurfaceSize.get();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("onDisplayFlagChange setFixedSize " + rect2));
            }
            SurfaceHolder surfaceHolder = this.surfaceHolder;
            (surfaceHolder != null ? surfaceHolder : null).setFixedSize(rect2.width(), rect2.height());
        }
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Rect rect = this.lastRequestSurfaceSize.get();
        if (this.drawFrameOnSurfaceChange && rect.width() == i2 && rect.height() == i3) {
            this.drawFrameOnSurfaceChange = false;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                Log.d("SystemUi--Wallpaper", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onSurfaceChanged draw frame, width:", i2, i3, " height:", "DisplayRemapEngineEx-->"));
            }
            setNeedForceDraw(true);
            ImageWallpaper.CanvasEngine canvasEngine = ((ImageWallpaper.CanvasEngine.AnonymousClass1) getEngineWrapper()).this$1;
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 = new ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(1);
            imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0.f$0 = canvasEngine;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0);
        }
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public final void onSurfaceSizeSet(int i, int i2) {
        this.lastRequestSurfaceSize.set(new Rect(0, 0, i, i2));
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public Rect peekBitmapDimensions(WallpaperManager wallpaperManager, int i) throws IOException {
        Context displayContext = getEngine().getDisplayContext();
        if (displayContext == null) {
            LogUtil.w$default(LogUtil.TAG_WALLPAPER, "DisplayRemapEngineEx", "peekWallpaperDimensions fail with no context", null, 8);
            return new Rect(0, 0, 0, 0);
        }
        Rect rectPeekWallpaperDimensions = WallpaperUtilKt.peekWallpaperDimensions(displayContext, wallpaperManager, i, -2, this.currentDisplayFlag.get());
        return rectPeekWallpaperDimensions == null ? new Rect(0, 0, 0, 0) : rectPeekWallpaperDimensions;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public void reportFinishEngineDrawn(Rect rect) {
        if (Intrinsics.areEqual(rect, this.lastRequestSurfaceSize.get())) {
            notifyEngineDrawingState(false);
        }
    }

    @Override // com.oplus.systemui.wallpapers.DefaultCanvasEngineExImpl, com.android.systemui.wallpapers.CanvasEngineEx
    public void setFixedSize(SurfaceHolder surfaceHolder, int i, int i2, DelayableExecutor delayableExecutor) {
        surfaceHolder.setFixedSize(i, i2);
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public void setFoldStatusChange(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("setFoldStatusChange : ", "DisplayRemapEngineEx-->", "SystemUi--Wallpaper", z);
        }
        this.foldStatusChange = z;
    }

    @Override // com.android.systemui.wallpapers.CanvasEngineEx
    public void setLastDrawnSurfaceSize(Rect rect) {
        Rect rect2 = this.lastDrawnSurfaceSize.get();
        if (Intrinsics.areEqual(rect, rect2)) {
            return;
        }
        rect2.set(rect);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
            Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("setLastDrawnSurfaceSize: " + rect));
        }
    }
}
