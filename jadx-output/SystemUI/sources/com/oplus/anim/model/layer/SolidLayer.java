package com.oplus.anim.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.value.EffectiveValueCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SolidLayer extends BaseLayer {
    public ValueCallbackKeyframeAnimation colorFilterAnimation;
    public Layer layerModel;
    public LPaint paint;
    public Path path;
    public float[] points;
    public RectF rect;

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        super.addValueCallback(effectiveValueCallback, obj);
        if (obj == EffectiveAnimationProperty.COLOR_FILTER) {
            if (effectiveValueCallback == null) {
                this.colorFilterAnimation = null;
            } else {
                this.colorFilterAnimation = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
            }
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public final void drawLayer(Canvas canvas, Matrix matrix, int i) {
        LPaint lPaint = this.paint;
        float[] fArr = this.points;
        int iAlpha = Color.alpha(this.layerModel.getSolidColor());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((((iAlpha / 255.0f) * (this.transform.getOpacity() == null ? 100 : ((Integer) r4.getOpacity().getValue()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        lPaint.setAlpha(iIntValue);
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.colorFilterAnimation;
        if (valueCallbackKeyframeAnimation != null) {
            lPaint.setColorFilter((ColorFilter) valueCallbackKeyframeAnimation.getValue());
        }
        if (iIntValue > 0) {
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = r2.getSolidWidth();
            fArr[3] = 0.0f;
            fArr[4] = r2.getSolidWidth();
            fArr[5] = r2.getSolidHeight();
            fArr[6] = 0.0f;
            fArr[7] = r2.getSolidHeight();
            matrix.mapPoints(fArr);
            this.path.reset();
            this.path.moveTo(fArr[0], fArr[1]);
            this.path.lineTo(fArr[2], fArr[3]);
            this.path.lineTo(fArr[4], fArr[5]);
            this.path.lineTo(fArr[6], fArr[7]);
            this.path.lineTo(fArr[0], fArr[1]);
            this.path.close();
            canvas.drawPath(this.path, lPaint);
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        RectF rectF2 = this.rect;
        Layer layer = this.layerModel;
        rectF2.set(0.0f, 0.0f, layer.getSolidWidth(), layer.getSolidHeight());
        this.boundsMatrix.mapRect(this.rect);
        rectF.set(this.rect);
    }
}
