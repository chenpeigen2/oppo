package com.oplus.anim.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.EffectiveImageAsset;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.EffectiveValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImageLayer extends BaseLayer {
    public ValueCallbackKeyframeAnimation colorFilterAnimation;
    public Rect dst;
    public ValueCallbackKeyframeAnimation imageAnimation;
    public EffectiveImageAsset imageAsset;
    public LPaint paint;

    /* renamed from: src, reason: collision with root package name */
    public Rect f132src;

    private Bitmap getBitmap() {
        Bitmap bitmap;
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.imageAnimation;
        if (valueCallbackKeyframeAnimation != null && (bitmap = (Bitmap) valueCallbackKeyframeAnimation.getValue()) != null) {
            return bitmap;
        }
        Bitmap bitmapForId = this.effectiveDrawable.getBitmapForId(this.layerModel.getRefId());
        if (bitmapForId != null) {
            return bitmapForId;
        }
        EffectiveImageAsset effectiveImageAsset = this.imageAsset;
        if (effectiveImageAsset != null) {
            return effectiveImageAsset.getBitmap();
        }
        return null;
    }

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        super.addValueCallback(effectiveValueCallback, obj);
        if (obj == EffectiveAnimationProperty.COLOR_FILTER) {
            if (effectiveValueCallback == null) {
                this.colorFilterAnimation = null;
                return;
            } else {
                this.colorFilterAnimation = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
                return;
            }
        }
        if (obj == EffectiveAnimationProperty.IMAGE) {
            if (effectiveValueCallback == null) {
                this.imageAnimation = null;
            } else {
                this.imageAnimation = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
            }
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public final void drawLayer(Canvas canvas, Matrix matrix, int i) {
        LPaint lPaint = this.paint;
        EffectiveImageAsset effectiveImageAsset = this.imageAsset;
        Bitmap bitmap = getBitmap();
        if (bitmap == null || bitmap.isRecycled() || effectiveImageAsset == null) {
            return;
        }
        float fDpScale = Utils.dpScale();
        lPaint.setAlpha(i);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorFilterAnimation;
        if (valueCallbackKeyframeAnimation != null) {
            lPaint.setColorFilter((ColorFilter) valueCallbackKeyframeAnimation.getValue());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f132src.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        boolean maintainOriginalImageBounds = this.effectiveDrawable.getMaintainOriginalImageBounds();
        Rect rect = this.dst;
        if (maintainOriginalImageBounds) {
            rect.set(0, 0, (int) (effectiveImageAsset.getWidth() * fDpScale), (int) (effectiveImageAsset.getHeight() * fDpScale));
        } else {
            rect.set(0, 0, (int) (bitmap.getWidth() * fDpScale), (int) (bitmap.getHeight() * fDpScale));
        }
        canvas.drawBitmap(bitmap, this.f132src, this.dst, lPaint);
        canvas.restore();
    }

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        if (this.imageAsset != null) {
            float fDpScale = Utils.dpScale();
            rectF.set(0.0f, 0.0f, r3.getWidth() * fDpScale, r3.getHeight() * fDpScale);
            this.boundsMatrix.mapRect(rectF);
        }
    }
}
