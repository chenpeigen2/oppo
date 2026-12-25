package com.android.systemui.mediaprojection.appselector.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.systemui.shared.recents.model.ThumbnailData;
import com.android.systemui.shared.recents.utilities.PreviewPositionHelper;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionTaskView extends View {
    private final Paint backgroundPaint;
    private BitmapShader bitmapShader;
    public final int cornerRadius;
    private final Paint paint;
    private final PreviewPositionHelper previewPositionHelper;
    private final Rect previewRect;
    private RecentTask task;
    private ThumbnailData thumbnailData;

    public MediaProjectionTaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.colorBackgroundFloating});
        int color = typedArrayObtainStyledAttributes.getColor(0, -16777216);
        typedArrayObtainStyledAttributes.recycle();
        this.paint = new Paint(1);
        Paint paint = new Paint(1);
        paint.setColor(color);
        this.backgroundPaint = paint;
        this.cornerRadius = context.getResources().getDimensionPixelSize(com.android.systemui.R.dimen.media_projection_app_selector_task_rounded_corners);
        this.previewPositionHelper = new PreviewPositionHelper();
        this.previewRect = new Rect();
    }

    public final void bindTask(RecentTask recentTask, ThumbnailData thumbnailData) {
        Integer colorBackground;
        this.task = recentTask;
        this.thumbnailData = thumbnailData;
        int iIntValue = ((recentTask == null || (colorBackground = recentTask.getColorBackground()) == null) ? -16777216 : colorBackground.intValue()) | (-16777216);
        this.paint.setColor(iIntValue);
        this.backgroundPaint.setColor(iIntValue);
        ThumbnailData thumbnailData2 = this.thumbnailData;
        Bitmap thumbnail = thumbnailData2 != null ? thumbnailData2.getThumbnail() : null;
        if (thumbnail != null) {
            thumbnail.prepareToDraw();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(thumbnail, tileMode, tileMode);
            this.bitmapShader = bitmapShader;
            this.paint.setShader(bitmapShader);
            updateThumbnailMatrix();
        } else {
            this.bitmapShader = null;
            this.paint.setShader(null);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i = this.cornerRadius;
        canvas.drawRoundRect(0.0f, 1.0f, getWidth(), getHeight() - 1, i, i, this.backgroundPaint);
        if (this.task == null || this.bitmapShader == null || this.thumbnailData == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        int i2 = this.cornerRadius;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, i2, i2, this.paint);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        updateThumbnailMatrix();
        invalidate();
    }

    public final void updateThumbnailMatrix() {
        ThumbnailData thumbnailData;
        Bitmap thumbnail;
        boolean z;
        float density;
        float fHeight;
        float fHeight2;
        float f;
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        this.previewPositionHelper.setOrientationChanged(false);
        BitmapShader bitmapShader = this.bitmapShader;
        if (bitmapShader == null || (thumbnailData = this.thumbnailData) == null || (thumbnail = thumbnailData.getThumbnail()) == null) {
            return;
        }
        Display display = getContext().getDisplay();
        this.previewRect.set(0, 0, thumbnail.getWidth(), thumbnail.getHeight());
        int rotation = display.getRotation();
        boolean z3 = getLayoutDirection() == 1;
        Context context = getContext();
        boolean zIsLargeScreen = Utilities.isLargeScreen(WindowManagerUtils.getWindowManager(context), context.getResources());
        PreviewPositionHelper previewPositionHelper = this.previewPositionHelper;
        Rect rect = this.previewRect;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int density2 = thumbnail.getDensity();
        previewPositionHelper.getClass();
        int i = thumbnailData.rotation - rotation;
        if (i < 0) {
            i += 4;
        }
        RectF rectF = new RectF();
        float f6 = thumbnailData.scale;
        boolean z4 = thumbnailData.windowingMode == 1 && !zIsLargeScreen;
        boolean z5 = (i == 1 || i == 3) && z4;
        if (measuredWidth == 0 || measuredHeight == 0 || f6 == 0.0f) {
            z = false;
            density = 0.0f;
        } else {
            boolean z6 = i > 0 && z4;
            float fWidth = rect.width() / f6;
            float fHeight3 = rect.height() / f6;
            float f7 = measuredWidth;
            float f8 = measuredHeight;
            float f9 = f7 / f8;
            float f10 = z6 ? fHeight3 / fWidth : fWidth / fHeight3;
            boolean z7 = Math.abs(f9 - f10) / Math.abs((f9 + f10) / 2.0f) > 0.1f;
            if (z6 && z7) {
                z5 = false;
                z2 = false;
            } else {
                z2 = z6;
            }
            if (z7) {
                Rect rect2 = thumbnailData.letterboxInsets;
                f2 = 0.0f;
                float f11 = rect2.left;
                rectF.left = f11;
                float f12 = rect2.right;
                rectF.right = f12;
                float f13 = rect2.top;
                rectF.top = f13;
                float f14 = rect2.bottom;
                rectF.bottom = f14;
                f4 = fWidth - (f11 + f12);
                f3 = fHeight3 - (f13 + f14);
            } else {
                f2 = 0.0f;
                f3 = fHeight3;
                f4 = fWidth;
            }
            if (z5) {
                f8 = f7;
                f7 = f8;
            }
            float f15 = f7 / f8;
            float fMin = f4 / f15;
            if (fMin > f3) {
                fMin = f3 < f8 ? Math.min(f8, fHeight3) : f3;
                float f16 = fMin * f15;
                if (f16 > fWidth) {
                    fMin = fWidth / f15;
                } else {
                    fWidth = f16;
                }
            } else {
                fWidth = f4;
            }
            if (z3) {
                float f17 = (f4 - fWidth) + rectF.left;
                rectF.left = f17;
                float f18 = rectF.right;
                if (f18 < f2) {
                    rectF.left = f17 + f18;
                    f5 = f2;
                    rectF.right = f5;
                } else {
                    f5 = f2;
                }
            } else {
                f5 = f2;
                float f19 = (f4 - fWidth) + rectF.right;
                rectF.right = f19;
                float f20 = rectF.left;
                if (f20 < f5) {
                    rectF.right = f19 + f20;
                    rectF.left = f5;
                }
            }
            float f21 = (f3 - fMin) + rectF.bottom;
            rectF.bottom = f21;
            float f22 = rectF.top;
            if (f22 < f5) {
                rectF.bottom = f21 + f22;
                rectF.top = f5;
            } else if (f21 < f5) {
                rectF.top = f22 + f21;
                rectF.bottom = f5;
            }
            density = f7 / ((fWidth * f6) * ((thumbnailData.getThumbnail() == null || thumbnailData.getThumbnail().getDensity() == 0 || density2 <= 0) ? 1.0f : density2 / thumbnailData.getThumbnail().getDensity()));
            z = z2;
        }
        Matrix matrix = previewPositionHelper.mMatrix;
        if (z) {
            matrix.setRotate(i * 90);
            if (i != 1) {
                if (i == 2) {
                    fHeight = rect.width();
                    fHeight2 = rect.height();
                } else if (i != 3) {
                    fHeight = 0.0f;
                } else {
                    fHeight2 = rect.width();
                    fHeight = 0.0f;
                }
                f = 0.0f;
                previewPositionHelper.mMatrix.postTranslate(fHeight, fHeight2 - f);
            } else {
                fHeight = rect.height();
            }
            f = 0.0f;
            fHeight2 = 0.0f;
            previewPositionHelper.mMatrix.postTranslate(fHeight, fHeight2 - f);
        } else {
            matrix.setTranslate((-rectF.left) * f6, (-rectF.top) * f6);
        }
        previewPositionHelper.mMatrix.postScale(density, density);
        bitmapShader.setLocalMatrix(this.previewPositionHelper.getMatrix());
        this.paint.setShader(bitmapShader);
    }

    public MediaProjectionTaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ MediaProjectionTaskView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public MediaProjectionTaskView(Context context) {
        this(context, null, 0, 6, null);
    }
}
