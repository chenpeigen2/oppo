package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellMainThread;
import com.android.wm.shell.splitscreen.SplitControlBarManager;
import com.oplus.launcher.graphic.GaussianBlur;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitDecorManagerExt {
    private static final float GAUSS_BRIGHTNESS = 1.0f;
    private static final int GAUSS_RADIUS = 20;
    private static final float GAUSS_SCALE = 0.1f;
    private static final int PIXEL_ALPHA_THRESHOLD = 220;
    private static final int SKIP_PIXEL_COLLECT = 5;
    private static final String TAG = "SplitDecorManagerExt";
    private SurfaceControl mScreenshotLeash;
    private SplitControlBarManager mSplitControlBarManager;
    private final Rect mTempRect = new Rect();
    private final Rect mCreatedBounds = new Rect();
    public Rect topActivityLetterboxInsets = new Rect();
    private final boolean mEnable = SplitToggleHelper.getInstance().mHasColorSplitFeature;

    private BitmapShader getBitmapScaleShader(Bitmap bitmap, Bitmap bitmap2) {
        Matrix matrix = new Matrix();
        matrix.postScale(bitmap2.getWidth() / bitmap.getWidth(), bitmap2.getHeight() / bitmap.getHeight());
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        return bitmapShader;
    }

    private boolean isTransparent(Bitmap bitmap) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        for (int i = 0; i < width; i += 5) {
            int pixel = bitmapCopy.getPixel(i, 0);
            if (Color.alpha(pixel) < PIXEL_ALPHA_THRESHOLD || pixel >= 0) {
                return true;
            }
        }
        for (int i2 = height - 1; i2 >= 0; i2 -= 5) {
            int pixel2 = bitmapCopy.getPixel(width - 1, i2);
            if (Color.alpha(pixel2) < PIXEL_ALPHA_THRESHOLD || pixel2 >= 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCustomFadeAnimation$0(SurfaceControl.Transaction transaction, boolean z, SurfaceControl surfaceControl, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SurfaceControl surfaceControl2 = this.mScreenshotLeash;
        if (surfaceControl2 != null) {
            transaction.setAlpha(surfaceControl2, z ? 1.0f : 1.0f - fFloatValue);
        }
        if (surfaceControl != null) {
            if (!z) {
                fFloatValue = 1.0f - fFloatValue;
            }
            transaction.setAlpha(surfaceControl, fFloatValue);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGaussianScreenshot$2(HardwareBuffer hardwareBuffer) {
        if (this.mScreenshotLeash != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setBuffer(this.mScreenshotLeash, hardwareBuffer);
            transaction.apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$takeScreenshotIfNeed$1(Bitmap bitmap) {
        showGaussianScreenshot(Bitmap.createScaledBitmap(GaussianBlur.getInstance().generateGaussianBitmap(scaleScreenshot(bitmap), 20, 1.0f, true).copy(Bitmap.Config.HARDWARE, false), bitmap.getWidth(), bitmap.getHeight(), true).getHardwareBuffer());
    }

    private Bitmap scaleScreenshot(Bitmap bitmap) {
        int iCeil = (int) Math.ceil(bitmap.getWidth() * 0.1f);
        int iCeil2 = (int) Math.ceil(bitmap.getHeight() * 0.1f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF rectF = new RectF(0.0f, 0.0f, iCeil, iCeil2);
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Paint paint = new Paint();
        paint.setShader(getBitmapScaleShader(bitmapCopy, bitmapCreateBitmap));
        canvas.drawRect(rectF, paint);
        return bitmapCreateBitmap;
    }

    private void showGaussianScreenshot(HardwareBuffer hardwareBuffer) {
        Handler handler;
        if (hardwareBuffer == null || (handler = ShellMainThread.getHandler()) == null) {
            return;
        }
        SplitDecorManagerExt$$ExternalSyntheticLambda0 splitDecorManagerExt$$ExternalSyntheticLambda0 = new SplitDecorManagerExt$$ExternalSyntheticLambda0(0);
        splitDecorManagerExt$$ExternalSyntheticLambda0.f$0 = this;
        splitDecorManagerExt$$ExternalSyntheticLambda0.f$1 = hardwareBuffer;
        VarHandle.storeStoreFence();
        handler.postAtFrontOfQueue(splitDecorManagerExt$$ExternalSyntheticLambda0);
    }

    public Drawable getApplicationIcon(Context context, ActivityManager.RunningTaskInfo runningTaskInfo) {
        return context.getPackageManager().getApplicationIcon(runningTaskInfo.topActivityInfo.applicationInfo);
    }

    public SurfaceControl getBackgroundLeash(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, int i, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo) {
        SplitDecorManagerExt splitDecorManagerExt;
        SurfaceControl.Transaction transaction2;
        SurfaceControl surfaceControl2;
        if (this.mScreenshotLeash == null) {
            SplitControlBarManager splitControlBarManager = this.mSplitControlBarManager;
            SurfaceControl controlBarSurface = splitControlBarManager != null ? splitControlBarManager.getControlBarSurface() : null;
            SplitControlBarManager splitControlBarManager2 = this.mSplitControlBarManager;
            splitDecorManagerExt = this;
            transaction2 = transaction;
            surfaceControl2 = surfaceControl;
            splitDecorManagerExt.takeScreenshotIfNeed(rect, surfaceControl2, controlBarSurface, transaction2, splitControlBarManager2 != null ? splitControlBarManager2.getSplitControlBarYOffset() : -1, runningTaskInfo);
        } else {
            splitDecorManagerExt = this;
            transaction2 = transaction;
            surfaceControl2 = surfaceControl;
        }
        if (splitDecorManagerExt.mScreenshotLeash == null) {
            return null;
        }
        SurfaceControl surfaceControl3 = new SurfaceControl(splitDecorManagerExt.mScreenshotLeash, "SplitDecorManager#getBackgroundLeash");
        transaction2.reparent(surfaceControl3, surfaceControl2);
        transaction2.setLayer(surfaceControl3, i);
        transaction2.show(surfaceControl3);
        return surfaceControl3;
    }

    public ValueAnimator getCustomFadeAnimation(ValueAnimator valueAnimator, boolean z, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        if (this.mScreenshotLeash == null) {
            return valueAnimator;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        SplitDecorManagerExt$$ExternalSyntheticLambda1 splitDecorManagerExt$$ExternalSyntheticLambda1 = new SplitDecorManagerExt$$ExternalSyntheticLambda1();
        splitDecorManagerExt$$ExternalSyntheticLambda1.f$0 = this;
        splitDecorManagerExt$$ExternalSyntheticLambda1.f$1 = transaction;
        splitDecorManagerExt$$ExternalSyntheticLambda1.f$2 = z;
        splitDecorManagerExt$$ExternalSyntheticLambda1.f$3 = surfaceControl;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitDecorManagerExt$$ExternalSyntheticLambda1);
        return valueAnimatorOfFloat;
    }

    public void init(SplitControlBarManager splitControlBarManager) {
        this.mSplitControlBarManager = splitControlBarManager;
    }

    public boolean isSplitDecorManagerIdle() {
        return this.mScreenshotLeash == null;
    }

    public FrameLayout onCreateSplitDecorLayout(Context context) {
        return (FrameLayout) LayoutInflater.from(context).inflate(this.mEnable ? R.layout.oplus_split_decor : R.layout.split_decor, (ViewGroup) null);
    }

    public void onResizeStart(Rect rect) {
        if (rect != null) {
            this.topActivityLetterboxInsets.set(rect);
        }
        LogUtil.debugD(TAG, "onResizeStart  LetterboxInsets=" + this.topActivityLetterboxInsets);
    }

    public void onResizing(Rect rect, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mScreenshotLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float fWidth = (rect.width() + 5) / this.mCreatedBounds.width();
        int i = this.mCreatedBounds.top;
        transaction.setMatrix(this.mScreenshotLeash, fWidth, 0.0f, 0.0f, (rect.height() > i ? (rect.height() + 5) - i : rect.height() + 5) / this.mCreatedBounds.height()).setPosition(this.mScreenshotLeash, 0.0f, i);
    }

    public void release(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mScreenshotLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mScreenshotLeash = null;
            this.topActivityLetterboxInsets.setEmpty();
        }
    }

    public void releaseDecor(SurfaceControl.Transaction transaction) {
        release(transaction);
    }

    public void takeScreenshotIfNeed(Rect rect, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i2;
        int i3;
        if (this.mEnable && this.mScreenshotLeash == null && surfaceControl != null) {
            this.mTempRect.set(rect);
            this.mTempRect.offsetTo(0, 0);
            SplitToggleHelper splitToggleHelper = SplitToggleHelper.getInstance();
            Rect rect2 = this.mTempRect;
            Rect rect3 = this.topActivityLetterboxInsets;
            splitToggleHelper.getClass();
            Rect rect4 = new Rect(rect2);
            if (rect3 != null) {
                int i4 = rect3.top;
                if (i4 > 0) {
                    rect2.top += i4;
                }
                int i5 = rect3.bottom;
                if (i5 > 0 && i5 < (i3 = rect2.bottom)) {
                    rect2.bottom = i3 - i5;
                }
                int i6 = rect3.left;
                if (i6 > 0) {
                    rect2.left += i6;
                }
                int i7 = rect3.right;
                if (i7 > 0 && i7 < (i2 = rect2.right)) {
                    rect2.right = i2 - i7;
                }
            }
            LogUtil.debugD("SplitToggleHelper", "hookOffsetForScreenshotIfNeeded rootBounds=" + rect + "shotRect(new=" + rect2 + ",old=" + rect4 + "),YOffset=" + i + "),isLand=false,letterbox=" + rect3);
            ScreenCaptureInternal.LayerCaptureArgs.Builder sourceCrop = new ScreenCaptureInternal.LayerCaptureArgs.Builder(surfaceControl).setSourceCrop(this.mTempRect);
            int i8 = 1;
            ScreenCaptureInternal.LayerCaptureArgs.Builder protectedContentPolicy = sourceCrop.setSecureContentPolicy(1).setProtectedContentPolicy(1);
            if (surfaceControl2 != null) {
                protectedContentPolicy.setExcludeLayers(new SurfaceControl[]{surfaceControl2});
            }
            ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers = ScreenCaptureInternal.captureLayers(protectedContentPolicy.build());
            if (screenshotHardwareBufferCaptureLayers == null || screenshotHardwareBufferCaptureLayers.getHardwareBuffer() == null) {
                LogUtil.debugD(TAG, "takeScreenshot failed.");
                return;
            }
            Bitmap bitmapAsBitmap = screenshotHardwareBufferCaptureLayers.asBitmap();
            if (bitmapAsBitmap == null || bitmapAsBitmap.isRecycled() || bitmapAsBitmap.getWidth() <= 0 || bitmapAsBitmap.getHeight() <= 0 || isTransparent(bitmapAsBitmap)) {
                LogUtil.debugD(TAG, "takeScreenshot bitmap no valid." + bitmapAsBitmap);
                return;
            }
            this.mCreatedBounds.set(this.mTempRect);
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setName("Background screenshot").setFormat(screenshotHardwareBufferCaptureLayers.getHardwareBuffer().getFormat()).setSecure(screenshotHardwareBufferCaptureLayers.containsSecureLayers()).setCallsite("SplitDecorManager.takeScreenshot").setBLASTLayer().build();
            this.mScreenshotLeash = surfaceControlBuild;
            transaction.setColorSpace(surfaceControlBuild, screenshotHardwareBufferCaptureLayers.getColorSpace());
            transaction.setBuffer(this.mScreenshotLeash, screenshotHardwareBufferCaptureLayers.getHardwareBuffer());
            LogUtil.debugD(TAG, "takeScreenshot -X   mScreenshotLeash=" + this.mScreenshotLeash);
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            SplitDecorManagerExt$$ExternalSyntheticLambda0 splitDecorManagerExt$$ExternalSyntheticLambda0 = new SplitDecorManagerExt$$ExternalSyntheticLambda0(i8);
            splitDecorManagerExt$$ExternalSyntheticLambda0.f$0 = this;
            splitDecorManagerExt$$ExternalSyntheticLambda0.f$1 = bitmapAsBitmap;
            VarHandle.storeStoreFence();
            executorServiceNewSingleThreadExecutor.execute(splitDecorManagerExt$$ExternalSyntheticLambda0);
        }
    }
}
