package com.oplus.posteffect.drawable;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.posteffect.drawable.BaseDrawable;
import com.oplus.posteffect.image.ContentImage;
import com.oplus.posteffect.manager.BlurStateListener;
import com.oplus.posteffect.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ContinuousBlurDrawable$blurStateListener$1 implements BlurStateListener {
    public /* synthetic */ ContinuousBlurDrawable this$0;

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public void onBlurComplete(int i, ContentImage contentImage, int i2, float f, Rect rect) {
        ContentImage image;
        Object dataLock = this.this$0.getDataLock();
        ContinuousBlurDrawable continuousBlurDrawable = this.this$0;
        synchronized (dataLock) {
            try {
                BaseDrawable.ImageInfo pendingImageInfo = continuousBlurDrawable.getPendingImageInfo();
                Bitmap bitmap = null;
                if ((pendingImageInfo != null ? pendingImageInfo.getImage() : null) != contentImage && !contentImage.isRecycled) {
                    BaseDrawable.ImageInfo drawingImageInfo = continuousBlurDrawable.getDrawingImageInfo();
                    if (drawingImageInfo != null && (image = drawingImageInfo.getImage()) != null) {
                        bitmap = image.get();
                    }
                    if (!Intrinsics.areEqual(bitmap, contentImage.get()) && Log.DEBUG) {
                        Log.d(ContinuousBlurDrawable.TAG, "[onBlurComplete] drawable=" + i + " update bitmap=" + contentImage.get());
                    }
                    continuousBlurDrawable.releasePendingBitmap();
                    continuousBlurDrawable.setPendingImageInfo(new BaseDrawable.ImageInfo(contentImage, i2, f, rect));
                    continuousBlurDrawable.invalidate();
                    if (continuousBlurDrawable.getEnableHardwareDrawing()) {
                        continuousBlurDrawable.setContentDirty(true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public final void onBlurReleased() {
        Object dataLock = this.this$0.getDataLock();
        ContinuousBlurDrawable continuousBlurDrawable = this.this$0;
        synchronized (dataLock) {
            continuousBlurDrawable.releasePendingBitmap();
            continuousBlurDrawable.invalidate();
        }
    }

    @Override // com.oplus.posteffect.manager.BlurStateListener
    public final void onBlurRemoved(int i) {
        Object dataLock = this.this$0.getDataLock();
        ContinuousBlurDrawable continuousBlurDrawable = this.this$0;
        synchronized (dataLock) {
            continuousBlurDrawable.removeBlurDrawable(true);
            continuousBlurDrawable.releasePendingBitmap();
            continuousBlurDrawable.invalidate();
        }
    }
}
