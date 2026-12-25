package com.oplus.posteffect;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.interfaces.IBlurable;
import com.oplus.posteffect.manager.BlurDrawableManager;
import com.oplus.posteffect.manager.BlurStateListener;
import com.oplus.posteffect.util.Log;
import com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BlurBitmapFactory implements IBlurable {
    private final Context appContext;
    private final List<BlurBitmapListener> blurBitmapListener = new ArrayList();
    private final BlurDrawableManager blurDrawableManager;
    private BlurParam blurParams;
    private final BlurStateListener blurStateListener;
    private ContentImage image;
    private final SurfaceControl surfaceControl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BlurBitmapListener {
        void onBlurComplete(Bitmap bitmap, int i, float f, Rect rect);
    }

    public BlurBitmapFactory(Context context, SurfaceControl surfaceControl) {
        this.surfaceControl = surfaceControl;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        BlurDrawableManager companion = BlurDrawableManager.Companion.getInstance(applicationContext);
        this.blurDrawableManager = companion;
        BlurBitmapFactory$blurStateListener$1 blurBitmapFactory$blurStateListener$1 = new BlurBitmapFactory$blurStateListener$1();
        blurBitmapFactory$blurStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.blurStateListener = blurBitmapFactory$blurStateListener$1;
        this.blurParams = new BlurParam(0, 63);
        Log.i("BlurBitmapFactory", "Factory#" + hashCode() + " init.");
        companion.addBlurDrawable(surfaceControl, hashCode(), this.blurParams, false, blurBitmapFactory$blurStateListener$1, false);
    }

    public static final void access$updateBitmap(BlurBitmapFactory blurBitmapFactory, ContentImage contentImage, int i, float f, Rect rect) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ContentImage contentImage2 = blurBitmapFactory.image;
        if (contentImage2 != null && contentImage2 != contentImage) {
            contentImage2.recycle();
        }
        blurBitmapFactory.image = contentImage;
        try {
            blurBitmapFactory.notifyBlurComplete(contentImage.require(), i, f, rect);
        } catch (IllegalStateException e) {
            Log.e("BlurBitmapFactory", "Factory#" + blurBitmapFactory.hashCode() + " updateBitmap failed, e=" + e);
        }
    }

    public final void addBlurBitmapListener(BlurBitmapListener blurBitmapListener) {
        synchronized (this.blurBitmapListener) {
            if (!this.blurBitmapListener.contains(blurBitmapListener)) {
                this.blurBitmapListener.add(blurBitmapListener);
            }
        }
    }

    public final Bitmap getBitmap() {
        ContentImage contentImage = this.image;
        if (contentImage != null) {
            return contentImage.get();
        }
        return null;
    }

    public final BlurDrawableManager getBlurDrawManager() {
        return this.blurDrawableManager;
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public BlurParam getBlurParams() {
        return this.blurParams.detachedCopy$app_sdk_release();
    }

    public final SurfaceControl getSurfaceControl() {
        return this.surfaceControl;
    }

    public final void notifyBlurComplete(Bitmap bitmap, int i, float f, Rect rect) {
        synchronized (this.blurBitmapListener) {
            try {
                List<BlurBitmapListener> list = this.blurBitmapListener;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((KeyguardWallpaperDeliveryController$liveWallpaperRealTimeBitmapListener$1) ((BlurBitmapListener) it.next())).onBlurComplete(bitmap, i, f, new Rect(rect));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void release(boolean z) {
        ContentImage contentImage;
        Log.i("BlurBitmapFactory", "Factory#" + hashCode() + " release. BlurBitmap=" + getBitmap() + " recycleBitmap=" + z);
        if (z && (contentImage = this.image) != null) {
            contentImage.recycle();
            this.image = null;
        }
        this.blurDrawableManager.removeBlurDrawable(hashCode());
    }

    public final void removeBlurBitmapListener(BlurBitmapListener blurBitmapListener) {
        synchronized (this.blurBitmapListener) {
            this.blurBitmapListener.remove(blurBitmapListener);
        }
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public void setBlurParams(BlurParam blurParam) {
        setBlurParamsInternal(blurParam, false);
    }

    public final void setBlurParamsInternal(BlurParam blurParam, boolean z) {
        boolean zAreEqual = Intrinsics.areEqual(this.blurParams, blurParam);
        this.blurParams.copyFrom(blurParam);
        if (zAreEqual) {
            return;
        }
        if (Log.DEBUG) {
            Log.d("BlurBitmapFactory", "Factory#" + hashCode() + " setBlurParams: " + Arrays.toString(blurParam.toFloatArray(false)));
        }
        this.blurDrawableManager.updateDrawableParams(hashCode(), new BlurDrawableManager.FloatArrayWrapper(this.blurParams.toFloatArray(false)), false, z);
    }

    @Override // com.oplus.posteffect.interfaces.IBlurable
    public void setBlurParamsSync(BlurParam blurParam) {
        setBlurParamsInternal(blurParam, true);
    }
}
