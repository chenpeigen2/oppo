package com.android.wm.shell.shared.pip;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.view.SurfaceControl;
import android.window.TaskSnapshot;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PipContentOverlay {
    protected static final String LAYER_NAME = "PipContentOverlay";
    protected SurfaceControl mLeash;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PipAppIconOverlay extends PipContentOverlay {
        private static final int MAX_APP_ICON_SIZE_DP = 72;
        private static final String TAG = "PipContentOverlay$PipAppIconOverlay";
        private final int mAppIconSizePx;
        private Bitmap mBitmap;
        private final Context mContext;
        private final int mOverlayHalfSize;
        private final Rect mRelativeAppBounds;
        private final Matrix mTmpTransform = new Matrix();
        private final float[] mTmpFloat9 = new float[9];

        public PipAppIconOverlay(@NonNull Context context, @NonNull Rect rect, @NonNull Rect rect2, @NonNull Drawable drawable, int i) {
            this.mContext = context;
            this.mAppIconSizePx = Math.min((int) RowView$$ExternalSyntheticOutline0.m(context, 1, 72.0f), i);
            int overlaySize = getOverlaySize(rect, rect2);
            this.mOverlayHalfSize = overlaySize >> 1;
            this.mRelativeAppBounds = rect;
            this.mBitmap = Bitmap.createBitmap(overlaySize, overlaySize, Bitmap.Config.ARGB_8888);
            prepareAppIconOverlay(drawable);
            this.mLeash = new SurfaceControl.Builder().setCallsite(TAG).setName(PipContentOverlay.LAYER_NAME).build();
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
        public void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
            this.mTmpTransform.reset();
            int iCenterX = this.mRelativeAppBounds.centerX();
            int iCenterY = this.mRelativeAppBounds.centerY();
            Matrix matrix = this.mTmpTransform;
            int i = this.mOverlayHalfSize;
            matrix.setTranslate(iCenterX - i, iCenterY - i);
            float fMin = Math.min(this.mRelativeAppBounds.width() / rect.width(), this.mRelativeAppBounds.height() / rect.height());
            this.mTmpTransform.postScale(fMin, fMin, iCenterX, iCenterY);
            transaction.setMatrix(this.mLeash, this.mTmpTransform, this.mTmpFloat9).setAlpha(this.mLeash, f < 0.5f ? 0.0f : 2.0f * (f - 0.5f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PipColorOverlay extends PipContentOverlay {
        private static final String TAG = "PipContentOverlay$PipColorOverlay";
        private final Context mContext;

        public PipColorOverlay(Context context) {
            this.mContext = context;
            this.mLeash = new SurfaceControl.Builder().setCallsite(TAG).setName(PipContentOverlay.LAYER_NAME).setColorLayer().build();
        }

        private float[] getContentOverlayColor(Context context) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorBackground});
            try {
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                return new float[]{Color.red(color) / 255.0f, Color.green(color) / 255.0f, Color.blue(color) / 255.0f};
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            transaction.show(this.mLeash);
            transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
            transaction.setColor(this.mLeash, getContentOverlayColor(this.mContext));
            transaction.setAlpha(this.mLeash, 0.0f);
            transaction.reparent(this.mLeash, surfaceControl);
            transaction.apply();
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
            transaction.setAlpha(this.mLeash, f < 0.5f ? 0.0f : 2.0f * (f - 0.5f));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PipSnapshotOverlay extends PipContentOverlay {
        private static final String TAG = "PipContentOverlay$PipSnapshotOverlay";
        private final TaskSnapshot mSnapshot;
        private final Rect mSourceRectHint;

        public PipSnapshotOverlay(TaskSnapshot taskSnapshot, Rect rect) {
            this.mSnapshot = taskSnapshot;
            this.mSourceRectHint = new Rect(rect);
            this.mLeash = new SurfaceControl.Builder().setCallsite(TAG).setName(PipContentOverlay.LAYER_NAME).build();
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            this.mSnapshot.setBufferToSurface(transaction, this.mLeash);
            transaction.show(this.mLeash);
            transaction.setLayer(this.mLeash, Integer.MAX_VALUE);
            SurfaceControl surfaceControl2 = this.mLeash;
            Rect rect = this.mSourceRectHint;
            transaction.setPosition(surfaceControl2, -rect.left, -rect.top);
            transaction.setScale(this.mLeash, this.mSnapshot.getTaskSize().x / this.mSnapshot.getHardwareBufferWidth(), this.mSnapshot.getTaskSize().y / this.mSnapshot.getHardwareBufferHeight());
            transaction.reparent(this.mLeash, surfaceControl);
            transaction.apply();
        }

        @Override // com.android.wm.shell.shared.pip.PipContentOverlay
        public void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
        }
    }

    public abstract void attach(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl);

    public void detach(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.remove(this.mLeash);
        transaction.apply();
    }

    @Nullable
    public SurfaceControl getLeash() {
        return this.mLeash;
    }

    public void onAnimationUpdate(SurfaceControl.Transaction transaction, float f, float f2, Rect rect) {
    }

    public void onAnimationUpdate(SurfaceControl.Transaction transaction, Rect rect, float f) {
    }
}
