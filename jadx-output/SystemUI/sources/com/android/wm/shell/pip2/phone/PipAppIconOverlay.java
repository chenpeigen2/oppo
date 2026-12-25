package com.android.wm.shell.pip2.phone;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.pip.PipContentOverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PipAppIconOverlay extends PipContentOverlay {
    private static final int MAX_APP_ICON_SIZE_DP = 72;
    private static final String TAG = PipContentOverlay.PipAppIconOverlay.class.getSimpleName();
    private final int mAppIconSizePx;
    private Bitmap mBitmap;
    private final Context mContext;
    private final int mOverlayHalfSize;
    private final Matrix mTmpTransform = new Matrix();
    private final float[] mTmpFloat9 = new float[9];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlexibleIconOverlay extends PipContentOverlay {
        private static final int MAX_APP_ICON_SIZE_DP = 72;
        private static final String TAG = PipContentOverlay.PipAppIconOverlay.class.getSimpleName();
        private final int mAppIconSizePx;
        private Bitmap mBitmap;
        private final Context mContext;
        private final int mOverlayHeight;
        private final int mOverlayWidth;
        private final Matrix mTmpTransform = new Matrix();
        private final float[] mTmpFloat9 = new float[9];

        public FlexibleIconOverlay(Context context, Drawable drawable, int i) {
            this.mContext = context;
            this.mAppIconSizePx = Math.min((int) RowView$$ExternalSyntheticOutline0.m(context, 1, 72.0f), i);
            int i2 = context.getResources().getDisplayMetrics().widthPixels;
            this.mOverlayWidth = i2;
            int i3 = context.getResources().getDisplayMetrics().heightPixels;
            this.mOverlayHeight = i3;
            this.mBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            prepareAppIconOverlay(drawable);
            this.mLeash = new SurfaceControl.Builder().setCallsite(TAG).setName("FlexibleIconOverlay").build();
        }

        private void prepareAppIconOverlay(Drawable drawable) {
            Canvas canvas = new Canvas();
            canvas.setBitmap(this.mBitmap);
            TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.colorBackground});
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                canvas.drawRGB(Color.red(color), Color.green(color), Color.blue(color));
                typedArrayObtainStyledAttributes.recycle();
                int i = this.mOverlayWidth;
                int i2 = this.mAppIconSizePx;
                int i3 = this.mOverlayHeight;
                drawable.setBounds(new Rect((i - i2) / 2, (i3 - i2) / 2, (i + i2) / 2, (i3 + i2) / 2));
                drawable.draw(canvas);
                Bitmap bitmap = this.mBitmap;
                this.mBitmap = bitmap.copy(Bitmap.Config.HARDWARE, false);
                bitmap.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            HardwareBuffer hardwareBuffer = this.mBitmap.getHardwareBuffer();
            transaction.show(this.mLeash);
            transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
            transaction.setBuffer(this.mLeash, hardwareBuffer);
            transaction.setAlpha(this.mLeash, 0.0f);
            transaction.reparent(this.mLeash, surfaceControl);
            transaction.apply();
            this.mBitmap.recycle();
            this.mBitmap = null;
            hardwareBuffer.close();
        }

        public void onAnimationUpdate(SurfaceControl.Transaction transaction, RectF rectF, float f) {
            this.mTmpTransform.reset();
            float fCenterX = rectF.centerX();
            float f2 = fCenterX - (this.mOverlayWidth / 2.0f);
            float fCenterY = rectF.centerY() - (this.mOverlayHeight / 2.0f);
            Rect rect = new Rect(Math.round(rectF.left - f2), Math.round(rectF.top - fCenterY), Math.round(rectF.right - f2), Math.round(rectF.bottom - fCenterY));
            this.mTmpTransform.setTranslate(f2, fCenterY);
            transaction.setMatrix(this.mLeash, this.mTmpTransform, this.mTmpFloat9).setAlpha(this.mLeash, f == 1.0f ? 0.0f : 1.0f).setCrop(this.mLeash, rect);
        }
    }

    public PipAppIconOverlay(Context context, Rect rect, Rect rect2, Drawable drawable, int i) {
        this.mContext = context;
        this.mAppIconSizePx = Math.min((int) RowView$$ExternalSyntheticOutline0.m(context, 1, 72.0f), i);
        int overlaySize = getOverlaySize(rect, rect2);
        this.mOverlayHalfSize = overlaySize >> 1;
        this.mBitmap = Bitmap.createBitmap(overlaySize, overlaySize, Bitmap.Config.ARGB_8888);
        prepareAppIconOverlay(drawable);
        this.mLeash = new SurfaceControl.Builder().setCallsite(TAG).setName("PipContentOverlay").build();
    }

    public static int getOverlaySize(Rect rect, Rect rect2) {
        return Math.max(Math.max(rect.width(), rect.height()), Math.max(rect2.width(), rect2.height())) + 1;
    }

    private void prepareAppIconOverlay(Drawable drawable) {
        Canvas canvas = new Canvas();
        canvas.setBitmap(this.mBitmap);
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.colorBackground});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            canvas.drawRGB(Color.red(color), Color.green(color), Color.blue(color));
            typedArrayObtainStyledAttributes.recycle();
            int i = this.mOverlayHalfSize;
            int i2 = this.mAppIconSizePx;
            drawable.setBounds(new Rect(i - (i2 / 2), i - (i2 / 2), (i2 / 2) + i, (i2 / 2) + i));
            drawable.draw(canvas);
            Bitmap bitmap = this.mBitmap;
            this.mBitmap = bitmap.copy(Bitmap.Config.HARDWARE, false);
            bitmap.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // com.android.wm.shell.shared.pip.PipContentOverlay
    public void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        HardwareBuffer hardwareBuffer = this.mBitmap.getHardwareBuffer();
        transaction.show(this.mLeash);
        transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
        transaction.setBuffer(this.mLeash, hardwareBuffer);
        transaction.setAlpha(this.mLeash, 0.0f);
        transaction.reparent(this.mLeash, surfaceControl);
        transaction.apply();
        this.mBitmap.recycle();
        this.mBitmap = null;
        hardwareBuffer.close();
    }

    @Override // com.android.wm.shell.shared.pip.PipContentOverlay
    public void onAnimationUpdate(SurfaceControl.Transaction transaction, float f, float f2, Rect rect) {
        this.mTmpTransform.reset();
        this.mTmpTransform.setScale(f, f);
        this.mTmpTransform.postTranslate((rect.width() / 2.0f) - (this.mOverlayHalfSize * f), (rect.height() / 2.0f) - (this.mOverlayHalfSize * f));
        transaction.setMatrix(this.mLeash, this.mTmpTransform, this.mTmpFloat9).setAlpha(this.mLeash, f2 < 0.5f ? 0.0f : (f2 - 0.5f) * 2.0f);
    }
}
