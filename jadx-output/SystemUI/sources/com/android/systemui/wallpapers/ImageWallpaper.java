package com.android.systemui.wallpapers;

import android.annotation.Nullable;
import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemProperties;
import android.os.Trace;
import android.service.wallpaper.WallpaperService;
import android.util.ArraySet;
import android.util.Log;
import android.util.LruCache;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class ImageWallpaper extends WallpaperService {
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public final DelayableExecutor mLongExecutor;
    public final ImageWallpaperEx mServiceEx;
    public final WindowManagerProvider mWindowManagerProvider;
    public HandlerThread mWorker;
    public volatile int mPages = 1;
    public boolean mPagesComputed = false;
    public boolean mForceUpdate = false;
    public final List mActiveEngine = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class CanvasEngine extends WallpaperService.Engine implements DisplayManager.DisplayListener {

        @VisibleForTesting
        static final int MIN_SURFACE_HEIGHT = 128;

        @VisibleForTesting
        static final int MIN_SURFACE_WIDTH = 128;
        public Bitmap mBitmap;
        public int mBitmapUsages;
        public final ImageWallpaperColorExtractor mColorExtractor;
        public boolean mDrawn;
        public CanvasEngineEx mEngineExt;
        public final AnonymousClass1 mEngineWrapper;
        public final Object mLock;
        public SurfaceHolder mSurfaceHolder;
        public final Object mSurfaceLock;
        public WallpaperManager mWallpaperManager;
        public boolean mWideColorGamut;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallpapers.ImageWallpaper$CanvasEngine$1, reason: invalid class name */
        public final class AnonymousClass1 implements CanvasEngineWrapper {
            public /* synthetic */ CanvasEngine this$1;

            public final void drawFrame$1() {
                DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
                ImageWallpaper$$ExternalSyntheticLambda0 imageWallpaper$$ExternalSyntheticLambda0 = new ImageWallpaper$$ExternalSyntheticLambda0(1);
                imageWallpaper$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$$ExternalSyntheticLambda0);
            }

            @Override // com.android.systemui.wallpapers.CanvasEngineWrapper
            public WallpaperService.Engine getEngine() {
                return this.this$1;
            }

            @Override // com.android.systemui.wallpapers.CanvasEngineWrapper
            @Nullable
            public CanvasEngineEx getEngineExt() {
                return this.this$1.mEngineExt;
            }

            @Override // com.android.systemui.wallpapers.CanvasEngineWrapper
            public Object getLock() {
                return this.this$1.mLock;
            }

            @Override // com.android.systemui.wallpapers.CanvasEngineWrapper
            public int getSourceFlag() {
                return this.this$1.getSourceFlag();
            }

            @Override // com.android.systemui.wallpapers.CanvasEngineWrapper
            @Nullable
            public HandlerThread getWorkThread() {
                return ImageWallpaper.this.mWorker;
            }

            public final void updateEngine(boolean z) {
                CanvasEngine canvasEngine = this.this$1;
                boolean z2 = ImageWallpaper.DEBUG;
                Log.i("ImageWallpaper", "updateEngine getSourceFlag: " + getSourceFlag() + " needRedraw: " + z);
                if (getSourceFlag() != 2) {
                    return;
                }
                canvasEngine.mEngineExt.onDestroy();
                CanvasEngineEx canvasEngineExNewCanvasEngineExt = ImageWallpaper.this.mServiceEx.newCanvasEngineExt(canvasEngine.mEngineWrapper);
                canvasEngine.mEngineExt = canvasEngineExNewCanvasEngineExt;
                canvasEngineExNewCanvasEngineExt.onCreate(canvasEngine.getSurfaceHolder());
                if (z) {
                    canvasEngine.mDrawn = false;
                    canvasEngine.mEngineWrapper.drawFrame$1();
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.wallpapers.ImageWallpaper$CanvasEngine$2, reason: invalid class name */
        /* loaded from: classes4.dex */
        public final class AnonymousClass2 {
            public /* synthetic */ CanvasEngine this$1;
        }

        public static void $r8$lambda$VshxuokDFVeFgjfJ1M361xizpC8(CanvasEngine canvasEngine) {
            synchronized (canvasEngine.mLock) {
                canvasEngine.unloadBitmapIfNotUsedInternal();
            }
        }

        public CanvasEngine() {
            super(ImageWallpaper.this);
            this.mDrawn = false;
            this.mWideColorGamut = false;
            this.mBitmapUsages = 0;
            Object obj = new Object();
            this.mLock = obj;
            this.mSurfaceLock = new Object();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            this.mEngineWrapper = anonymousClass1;
            setFixedSizeAllowed(true);
            setShowForAllUsers(true);
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$1 = this;
            VarHandle.storeStoreFence();
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = new ImageWallpaperColorExtractor();
            imageWallpaperColorExtractor.mDisplayWidth = -1;
            imageWallpaperColorExtractor.mDisplayHeight = -1;
            imageWallpaperColorExtractor.mPages = -1;
            imageWallpaperColorExtractor.mBitmapWidth = -1;
            imageWallpaperColorExtractor.mBitmapHeight = -1;
            imageWallpaperColorExtractor.mPendingRegions = new ArrayList();
            imageWallpaperColorExtractor.mProcessedRegions = new ArraySet();
            imageWallpaperColorExtractor.mWallpaperDimAmount = 0.0f;
            imageWallpaperColorExtractor.mPendingDimAmountCalculation = new ArrayList();
            imageWallpaperColorExtractor.mRecentCalculatedWallpaperColors = new LruCache(10);
            imageWallpaperColorExtractor.mRecomputeColors = false;
            imageWallpaperColorExtractor.mLongExecutor = delayableExecutor;
            imageWallpaperColorExtractor.mLock = obj;
            imageWallpaperColorExtractor.mColorExtractorCallback = anonymousClass2;
            VarHandle.storeStoreFence();
            this.mColorExtractor = imageWallpaperColorExtractor;
            if (ImageWallpaper.this.mPagesComputed) {
                int i = ImageWallpaper.this.mPages;
                ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 imageWallpaperColorExtractor$$ExternalSyntheticLambda7 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda7();
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$0 = imageWallpaperColorExtractor;
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$1 = i;
                VarHandle.storeStoreFence();
                delayableExecutor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda7);
            }
        }

        private void getDisplaySizeAndUpdateColorExtractor() {
            Rect bounds = ((WindowManagerProviderImpl) ImageWallpaper.this.mWindowManagerProvider).getWindowManager(getDisplayContext()).getCurrentWindowMetrics().getBounds();
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda2 imageWallpaperColorExtractor$$ExternalSyntheticLambda2 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda2();
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$1 = iWidth;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda2.f$2 = iHeight;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getSourceFlag() {
            return (getWallpaperFlags() & 3) == 2 ? 2 : 1;
        }

        public final void addLocalColorsAreas(List list) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            imageWallpaperColorExtractor.getClass();
            if (list.size() <= 0) {
                Log.w("ImageWallpaperColorExtractor", "Attempt to add colors with an empty list");
                return;
            }
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(0);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        public final WallpaperColors computeColorsWithDim(float f) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            if (imageWallpaperColorExtractor.mMiniBitmap == null) {
                return null;
            }
            if (f == imageWallpaperColorExtractor.mWallpaperDimAmount) {
                return imageWallpaperColorExtractor.mWallpaperColors;
            }
            WallpaperColors wallpaperColors = (WallpaperColors) imageWallpaperColorExtractor.mRecentCalculatedWallpaperColors.get(Float.valueOf(f));
            if (wallpaperColors == null) {
                imageWallpaperColorExtractor.mPendingDimAmountCalculation.add(Float.valueOf(f));
                Executor executor = imageWallpaperColorExtractor.mLongExecutor;
                ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 imageWallpaperColorExtractor$$ExternalSyntheticLambda1 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(0);
                imageWallpaperColorExtractor$$ExternalSyntheticLambda1.f$0 = imageWallpaperColorExtractor;
                VarHandle.storeStoreFence();
                executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda1);
            }
            return wallpaperColors;
        }

        public final void drawFrameInternal() {
            boolean z = ImageWallpaper.DEBUG;
            Log.i("ImageWallpaper", "drawFrameInternal");
            if (!ImageWallpaper.this.mForceUpdate) {
                if (!isBitmapLoaded()) {
                    loadWallpaperAndDrawFrameInternal();
                    return;
                }
                synchronized (this.mSurfaceLock) {
                    try {
                        if (this.mSurfaceHolder == null) {
                            Log.i("ImageWallpaper", "Surface released before the image could be drawn");
                            return;
                        }
                        this.mBitmapUsages++;
                        drawFrameOnCanvas(this.mBitmap);
                        reportEngineShown(false);
                        this.mEngineExt.reportFinishEngineDrawn(this.mSurfaceHolder.getSurfaceFrame());
                        unloadBitmapIfNotUsedInternal();
                        return;
                    } finally {
                    }
                }
            }
            Log.i("ImageWallpaper", "ImageWallpaper force loadWallpaperAndDrawFrameInternal");
            if (this.mEngineExt.isNeedForbidRedraw()) {
                Log.i("ImageWallpaper", "ForbidRedraw");
            } else {
                boolean zIsLockscreenLiveWallpaperEnabled = this.mWallpaperManager.isLockscreenLiveWallpaperEnabled();
                CanvasEngineEx canvasEngineEx = this.mEngineExt;
                WallpaperManager wallpaperManager = this.mWallpaperManager;
                Rect rectPeekBitmapDimensions = zIsLockscreenLiveWallpaperEnabled ? canvasEngineEx.peekBitmapDimensions(wallpaperManager, getSourceFlag()) : canvasEngineEx.peekBitmapDimensions(wallpaperManager, 131073);
                int iMax = Math.max(128, rectPeekBitmapDimensions.width());
                int iMax2 = Math.max(128, rectPeekBitmapDimensions.height());
                synchronized (this.mSurfaceLock) {
                    try {
                        if (this.mSurfaceHolder != null) {
                            reloadSurfaceSizeInner(iMax, iMax2);
                        }
                    } finally {
                    }
                }
            }
            loadWallpaperAndDrawFrameInternal();
        }

        @VisibleForTesting
        public void drawFrameOnCanvas(Bitmap bitmap) {
            Canvas canvasLockHardwareWideColorGamutCanvas;
            Trace.beginSection("ImageWallpaper.CanvasEngine#drawFrame");
            Surface surface = this.mSurfaceHolder.getSurface();
            try {
                canvasLockHardwareWideColorGamutCanvas = this.mWideColorGamut ? surface.lockHardwareWideColorGamutCanvas() : surface.lockHardwareCanvas();
            } catch (IllegalStateException e) {
                boolean z = ImageWallpaper.DEBUG;
                Log.w("ImageWallpaper", "Unable to lock canvas", e);
                canvasLockHardwareWideColorGamutCanvas = null;
            }
            if (canvasLockHardwareWideColorGamutCanvas != null) {
                Rect surfaceFrame = this.mSurfaceHolder.getSurfaceFrame();
                try {
                    Paint paint = new Paint();
                    paint.setFilterBitmap(true);
                    if (bitmap == null || bitmap.isRecycled()) {
                        boolean z2 = ImageWallpaper.DEBUG;
                        Log.i("ImageWallpaper", "draw bitmap cannot draw");
                    } else {
                        canvasLockHardwareWideColorGamutCanvas.drawBitmap(bitmap, (Rect) null, surfaceFrame, paint);
                        this.mEngineExt.setLastDrawnSurfaceSize(surfaceFrame);
                    }
                    this.mDrawn = true;
                    if (bitmap != null) {
                        boolean z3 = ImageWallpaper.DEBUG;
                        Log.i("ImageWallpaper", "draw bitmap h=" + bitmap.getHeight() + " w=" + bitmap.getWidth() + " dest=" + surfaceFrame + " flag=" + getWallpaperFlags());
                    } else {
                        boolean z4 = ImageWallpaper.DEBUG;
                        Log.i("ImageWallpaper", "draw bitmap dest=" + surfaceFrame + " flag=" + getWallpaperFlags());
                    }
                    try {
                        surface.unlockCanvasAndPost(canvasLockHardwareWideColorGamutCanvas);
                    } catch (IllegalStateException e2) {
                        boolean z5 = ImageWallpaper.DEBUG;
                        Log.e("ImageWallpaper", "Unable to unlock canvas", e2);
                    }
                } catch (Throwable th) {
                    try {
                        surface.unlockCanvasAndPost(canvasLockHardwareWideColorGamutCanvas);
                    } catch (IllegalStateException e3) {
                        boolean z6 = ImageWallpaper.DEBUG;
                        Log.e("ImageWallpaper", "Unable to unlock canvas", e3);
                    }
                    throw th;
                }
            }
            Trace.endSection();
            if (this.mDrawn) {
                ImageWallpaper.this.mServiceEx.onDrawn();
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            String str2;
            super.dump(str, fileDescriptor, printWriter, strArr);
            printWriter.print(str);
            printWriter.print("Engine=");
            printWriter.println(this);
            printWriter.print(str);
            printWriter.print("valid surface=");
            String str3 = "null";
            printWriter.println((getSurfaceHolder() == null || getSurfaceHolder().getSurface() == null) ? "null" : Boolean.valueOf(getSurfaceHolder().getSurface().isValid()));
            printWriter.print(str);
            printWriter.print("surface frame=");
            printWriter.println(getSurfaceHolder() != null ? getSurfaceHolder().getSurfaceFrame() : "null");
            printWriter.print(str);
            printWriter.print("bitmap=");
            Bitmap bitmap = this.mBitmap;
            if (bitmap == null) {
                str2 = "null";
            } else if (bitmap.isRecycled()) {
                str2 = "recycled";
            } else {
                str2 = this.mBitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + this.mBitmap.getHeight();
            }
            printWriter.println(str2);
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            imageWallpaperColorExtractor.getClass();
            printWriter.print(str);
            printWriter.print("display=");
            printWriter.println(imageWallpaperColorExtractor.mDisplayWidth + SurfaceAnimValueHolder.PROPERTY_X + imageWallpaperColorExtractor.mDisplayHeight);
            printWriter.print(str);
            printWriter.print("mPages=");
            printWriter.println(imageWallpaperColorExtractor.mPages);
            printWriter.print(str);
            printWriter.print("bitmap dimensions=");
            printWriter.println(imageWallpaperColorExtractor.mBitmapWidth + SurfaceAnimValueHolder.PROPERTY_X + imageWallpaperColorExtractor.mBitmapHeight);
            printWriter.print(str);
            printWriter.print("bitmap=");
            Bitmap bitmap2 = imageWallpaperColorExtractor.mMiniBitmap;
            if (bitmap2 != null) {
                if (bitmap2.isRecycled()) {
                    str3 = "recycled";
                } else {
                    str3 = imageWallpaperColorExtractor.mMiniBitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + imageWallpaperColorExtractor.mMiniBitmap.getHeight();
                }
            }
            printWriter.println(str3);
            printWriter.print(str);
            printWriter.print("PendingRegions size=");
            printWriter.print(((ArrayList) imageWallpaperColorExtractor.mPendingRegions).size());
            printWriter.print(str);
            printWriter.print("ProcessedRegions size=");
            printWriter.print(((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).size());
        }

        @VisibleForTesting
        public boolean isBitmapLoaded() {
            Bitmap bitmap;
            return (this.mEngineExt.isBitmapReloadRequired(this.mBitmap) || (bitmap = this.mBitmap) == null || bitmap.isRecycled()) ? false : true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:56:0x0186, code lost:
        
            r7 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x018a, code lost:
        
            throw r7;
         */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void loadWallpaperAndDrawFrameInternal() {
            /*
                Method dump skipped, instructions count: 395
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.ImageWallpaper.CanvasEngine.loadWallpaperAndDrawFrameInternal():void");
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final Bundle onCommand(String str, int i, int i2, int i3, Bundle bundle, boolean z) {
            Pair<Boolean, Bundle> pairOnCommand = this.mEngineExt.onCommand(str, i, i2, i3, bundle, z);
            if (str.equals("wallpaper.config.resize")) {
                boolean z2 = ImageWallpaper.DEBUG;
                Log.i("ImageWallpaper", "onCommand wallpaper.config.resize");
                ImageWallpaper.this.mServiceEx.onCommandRedrawNeeded(getWallpaperFlags());
            }
            return pairOnCommand.getFirst().booleanValue() ? pairOnCommand.getSecond() : super.onCommand(str, i, i2, i3, bundle, z);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final WallpaperColors onComputeColors() {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 imageWallpaperColorExtractor$$ExternalSyntheticLambda1 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(0);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda1.f$0 = imageWallpaperColorExtractor;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda1);
            return imageWallpaperColorExtractor.mWallpaperColors;
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onCreate(SurfaceHolder surfaceHolder) {
            Trace.beginSection("ImageWallpaper.CanvasEngine#onCreate");
            if (ImageWallpaper.DEBUG) {
                Log.d("ImageWallpaper", "onCreate");
            }
            CanvasEngineEx canvasEngineExNewCanvasEngineExt = ImageWallpaper.this.mServiceEx.newCanvasEngineExt(this.mEngineWrapper);
            this.mEngineExt = canvasEngineExNewCanvasEngineExt;
            canvasEngineExNewCanvasEngineExt.onCreate(surfaceHolder);
            WallpaperManager wallpaperManager = (WallpaperManager) getDisplayContext().getSystemService(WallpaperManager.class);
            this.mWallpaperManager = wallpaperManager;
            this.mSurfaceHolder = surfaceHolder;
            Rect rectPeekBitmapDimensions = this.mEngineExt.peekBitmapDimensions(wallpaperManager, getSourceFlag());
            int iMax = Math.max(128, rectPeekBitmapDimensions.width());
            int iMax2 = Math.max(128, rectPeekBitmapDimensions.height());
            this.mEngineExt.setFixedSize(this.mSurfaceHolder, iMax, iMax2, null);
            this.mEngineExt.onSurfaceSizeSet(iMax, iMax2);
            ((DisplayManager) getDisplayContext().getSystemService(DisplayManager.class)).registerDisplayListener(this, null);
            getDisplaySizeAndUpdateColorExtractor();
            Trace.endSection();
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            if (((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).size() + ((ArrayList) imageWallpaperColorExtractor.mPendingRegions).size() == 0) {
                Log.i("ImageWallpaper", "No color areas, disable offset notice");
                setOffsetNotificationsEnabled(false);
            }
            ImageWallpaper.this.mServiceEx.onEngineCreate(getSourceFlag());
            ImageWallpaper.this.mActiveEngine.add(this);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onDestroy() {
            DisplayManager displayManager;
            Context displayContext = getDisplayContext();
            if (displayContext != null && (displayManager = (DisplayManager) displayContext.getSystemService(DisplayManager.class)) != null) {
                displayManager.unregisterDisplayListener(this);
            }
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 imageWallpaperColorExtractor$$ExternalSyntheticLambda1 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(1);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda1.f$0 = imageWallpaperColorExtractor;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda1);
            this.mEngineExt.onDestroy();
            ImageWallpaper.this.mServiceEx.onEngineDestroy(getSourceFlag());
            ImageWallpaper.this.mActiveEngine.remove(this);
        }

        public final void onDimAmountChanged(float f) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda4 imageWallpaperColorExtractor$$ExternalSyntheticLambda4 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda4();
            imageWallpaperColorExtractor$$ExternalSyntheticLambda4.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda4.f$1 = f;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda4);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            Trace.beginSection("ImageWallpaper.CanvasEngine#onDisplayChanged");
            try {
                if (i == getDisplayContext().getDisplayId()) {
                    getDisplaySizeAndUpdateColorExtractor();
                }
            } finally {
                Trace.endSection();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }

        @VisibleForTesting
        public void onMiniBitmapUpdated() {
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 = new ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(0);
            imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onOffsetsChanged(float f, float f2, float f3, float f4, int i, int i2) {
            int iRound = (f3 <= 0.0f || f3 > 1.0f) ? 1 : Math.round(1.0f / f3) + 1;
            if (iRound != ImageWallpaper.this.mPages || !ImageWallpaper.this.mPagesComputed) {
                ImageWallpaper.this.mPages = iRound;
                ImageWallpaper imageWallpaper = ImageWallpaper.this;
                imageWallpaper.mPagesComputed = true;
                ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
                int i3 = imageWallpaper.mPages;
                Executor executor = imageWallpaperColorExtractor.mLongExecutor;
                ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 imageWallpaperColorExtractor$$ExternalSyntheticLambda7 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda7();
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$0 = imageWallpaperColorExtractor;
                imageWallpaperColorExtractor$$ExternalSyntheticLambda7.f$1 = i3;
                VarHandle.storeStoreFence();
                executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda7);
            }
            ImageWallpaper.this.mServiceEx.onOffsetsChanged(getWallpaperFlags());
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (ImageWallpaper.DEBUG) {
                ExifInterface$$ExternalSyntheticOutline1.m("onSurfaceChanged: width=", i2, i3, ", height=", "ImageWallpaper");
            }
            this.mEngineExt.onSurfaceChanged(surfaceHolder, i, i2, i3);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
            if (ImageWallpaper.DEBUG) {
                Log.i("ImageWallpaper", "onSurfaceCreated");
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ImageWallpaper.DEBUG) {
                Log.i("ImageWallpaper", "onSurfaceDestroyed");
            }
            synchronized (this.mSurfaceLock) {
                this.mSurfaceHolder = null;
            }
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onSurfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            if (ImageWallpaper.DEBUG) {
                Log.d("ImageWallpaper", "onSurfaceRedrawNeeded");
            }
            ImageWallpaper.this.mServiceEx.onSurfaceRedrawNeeded(getWallpaperFlags());
            DelayableExecutor delayableExecutor = ImageWallpaper.this.mLongExecutor;
            ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 = new ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(1);
            imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(imageWallpaper$CanvasEngine$$ExternalSyntheticLambda0);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onVisibilityChanged(boolean z) {
            super.onVisibilityChanged(z);
            ImageWallpaper.this.mServiceEx.onVisibilityChanged(getWallpaperFlags(), z);
        }

        @Override // android.service.wallpaper.WallpaperService.Engine
        public final void onWallpaperFlagsChanged(int i) {
            super.onWallpaperFlagsChanged(i);
            onCommand("wallpaper.flag.changed", 0, 0, 0, null, false);
        }

        @VisibleForTesting
        public void recomputeColorExtractorMiniBitmap() {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Bitmap bitmap = this.mBitmap;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(2);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = bitmap;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        public final void reloadSurfaceSizeInner(int i, int i2) {
            boolean z = ImageWallpaper.DEBUG;
            Log.i("ImageWallpaper", "reloadSurfaceSize width:" + i + ",height:" + i2);
            this.mEngineExt.setFixedSize(this.mSurfaceHolder, i, i2, ImageWallpaper.this.mLongExecutor);
            this.mEngineExt.onSurfaceSizeSet(i, i2);
        }

        public final void removeLocalColorsAreas(List list) {
            ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.mColorExtractor;
            Executor executor = imageWallpaperColorExtractor.mLongExecutor;
            ImageWallpaperColorExtractor$$ExternalSyntheticLambda0 imageWallpaperColorExtractor$$ExternalSyntheticLambda0 = new ImageWallpaperColorExtractor$$ExternalSyntheticLambda0(1);
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$0 = imageWallpaperColorExtractor;
            imageWallpaperColorExtractor$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            executor.execute(imageWallpaperColorExtractor$$ExternalSyntheticLambda0);
        }

        public final boolean shouldWaitForEngineShown() {
            return true;
        }

        public final boolean shouldZoomOutWallpaper() {
            return ImageWallpaper.this.mServiceEx.shouldZoomOutWallpaper(getDisplayContext(), getWallpaperFlags());
        }

        public final boolean supportsLocalColorExtraction() {
            return true;
        }

        public final void unloadBitmapIfNotUsedInternal() {
            int i = this.mBitmapUsages - 1;
            this.mBitmapUsages = i;
            if (i <= 0) {
                this.mBitmapUsages = 0;
                Trace.beginSection("ImageWallpaper.CanvasEngine#unloadBitmap");
                Bitmap bitmap = this.mBitmap;
                if (bitmap != null && !this.mEngineExt.isHoldingBitmap(bitmap)) {
                    boolean z = ImageWallpaper.DEBUG;
                    Log.d("ImageWallpaper", "unloadBitmapInternal: recycle" + this.mBitmap);
                    this.mBitmap.recycle();
                    this.mEngineExt.resetBitmap();
                }
                this.mBitmap = null;
                synchronized (this.mSurfaceLock) {
                    try {
                        SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                        if (surfaceHolder != null) {
                            surfaceHolder.getSurface().hwuiDestroy();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mWallpaperManager.forgetLoadedWallpaper();
                Trace.endSection();
            }
        }
    }

    public ImageWallpaper(DelayableExecutor delayableExecutor, UserTracker userTracker, ImageWallpaperEx imageWallpaperEx, WindowManagerProvider windowManagerProvider) {
        this.mLongExecutor = delayableExecutor;
        this.mServiceEx = imageWallpaperEx;
        this.mWindowManagerProvider = windowManagerProvider;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Handler threadHandler = this.mWorker.getThreadHandler();
        ImageWallpaper$$ExternalSyntheticLambda1 imageWallpaper$$ExternalSyntheticLambda1 = new ImageWallpaper$$ExternalSyntheticLambda1();
        imageWallpaper$$ExternalSyntheticLambda1.f$0 = this;
        imageWallpaper$$ExternalSyntheticLambda1.f$1 = configuration;
        VarHandle.storeStoreFence();
        threadHandler.post(imageWallpaper$$ExternalSyntheticLambda1);
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("ImageWallpaper");
        this.mWorker = handlerThread;
        handlerThread.start();
        this.mWorker.getThreadHandler().post(new ImageWallpaper$$ExternalSyntheticLambda2());
        this.mServiceEx.onCreate(this, this.mWorker);
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        return new CanvasEngine();
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.mServiceEx.onDestroy();
        Handler threadHandler = this.mWorker.getThreadHandler();
        ImageWallpaper$$ExternalSyntheticLambda0 imageWallpaper$$ExternalSyntheticLambda0 = new ImageWallpaper$$ExternalSyntheticLambda0(0);
        imageWallpaper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        threadHandler.postDelayed(imageWallpaper$$ExternalSyntheticLambda0, 200L);
    }

    public final Looper onProvideEngineLooper() {
        HandlerThread handlerThread = this.mWorker;
        return handlerThread != null ? handlerThread.getLooper() : super.onProvideEngineLooper();
    }
}
