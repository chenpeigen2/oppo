package com.oplus.anim.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.L;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.content.ContentGroup;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ColorKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.animation.keyframe.TextKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.animatable.AnimatableColorValue;
import com.oplus.anim.model.animatable.AnimatableFloatValue;
import com.oplus.anim.model.animatable.AnimatableTextProperties;
import com.oplus.anim.model.content.ShapeGroup;
import com.oplus.anim.model.layer.TextLayer;
import com.oplus.anim.utils.Logger;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CompositionLayer extends BaseLayer {
    public boolean clipToCompositionBounds;
    public final Paint layerPaint;
    public final List layers;
    public final RectF newClipRect;
    public final RectF rect;
    public BaseKeyframeAnimation timeRemapping;

    public CompositionLayer(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer, List list, EffectiveAnimationComposition effectiveAnimationComposition) {
        int i;
        BaseLayer baseLayer;
        BaseLayer compositionLayer;
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(effectiveAnimationDrawable, layer);
        this.layers = new ArrayList();
        this.rect = new RectF();
        this.newClipRect = new RectF();
        this.layerPaint = new Paint();
        this.clipToCompositionBounds = true;
        AnimatableFloatValue timeRemapping = layer.getTimeRemapping();
        if (timeRemapping != null) {
            BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = timeRemapping.createAnimation();
            this.timeRemapping = baseKeyframeAnimationCreateAnimation;
            addAnimation(baseKeyframeAnimationCreateAnimation);
            this.timeRemapping.addUpdateListener(this);
        } else {
            this.timeRemapping = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(effectiveAnimationComposition.getLayers().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            int iOrdinal = layer2.getLayerType().ordinal();
            if (iOrdinal == 0) {
                compositionLayer = new CompositionLayer(effectiveAnimationDrawable, layer2, (List) effectiveAnimationComposition.precomps.get(layer2.getRefId()), effectiveAnimationComposition);
            } else if (iOrdinal == 1) {
                SolidLayer solidLayer = new SolidLayer(effectiveAnimationDrawable, layer2);
                solidLayer.rect = new RectF();
                LPaint lPaint = new LPaint();
                solidLayer.paint = lPaint;
                solidLayer.points = new float[8];
                solidLayer.path = new Path();
                solidLayer.layerModel = layer2;
                lPaint.setAlpha(0);
                lPaint.setStyle(Paint.Style.FILL);
                lPaint.setColor(layer2.getSolidColor());
                VarHandle.storeStoreFence();
                compositionLayer = solidLayer;
            } else if (iOrdinal == 2) {
                ImageLayer imageLayer = new ImageLayer(effectiveAnimationDrawable, layer2);
                imageLayer.paint = new LPaint(3);
                imageLayer.f132src = new Rect();
                imageLayer.dst = new Rect();
                String refId = layer2.getRefId();
                EffectiveAnimationComposition effectiveAnimationComposition2 = effectiveAnimationDrawable.composition;
                imageLayer.imageAsset = effectiveAnimationComposition2 == null ? null : effectiveAnimationComposition2.getImages().get(refId);
                VarHandle.storeStoreFence();
                compositionLayer = imageLayer;
            } else if (iOrdinal == 3) {
                compositionLayer = new NullLayer(effectiveAnimationDrawable, layer2);
            } else if (iOrdinal == 4) {
                ShapeLayer shapeLayer = new ShapeLayer(effectiveAnimationDrawable, layer2);
                shapeLayer.compositionLayer = this;
                ContentGroup contentGroup = new ContentGroup(effectiveAnimationDrawable, shapeLayer, new ShapeGroup("__container", false, layer2.getShapes()), effectiveAnimationComposition);
                shapeLayer.contentGroup = contentGroup;
                List list2 = Collections.EMPTY_LIST;
                contentGroup.setContents(list2, list2);
                VarHandle.storeStoreFence();
                compositionLayer = shapeLayer;
            } else if (iOrdinal != 5) {
                Logger.warning("Unknown layer type " + layer2.getLayerType());
                compositionLayer = null;
            } else {
                TextLayer textLayer = new TextLayer(effectiveAnimationDrawable, layer2);
                textLayer.stringBuilder = new StringBuilder(2);
                textLayer.rectF = new RectF();
                textLayer.matrix = new Matrix();
                TextLayer.AnonymousClass1 anonymousClass1 = new TextLayer.AnonymousClass1(1);
                anonymousClass1.setStyle(Paint.Style.FILL);
                textLayer.fillPaint = anonymousClass1;
                TextLayer.AnonymousClass1 anonymousClass12 = new TextLayer.AnonymousClass1(1);
                anonymousClass12.setStyle(Paint.Style.STROKE);
                textLayer.strokePaint = anonymousClass12;
                textLayer.contentsForCharacter = new HashMap();
                textLayer.codePointCache = new LongSparseArray((Object) null);
                textLayer.textSubLines = new ArrayList();
                textLayer.effectiveDrawable = effectiveAnimationDrawable;
                textLayer.composition = layer2.getComposition();
                TextKeyframeAnimation textKeyframeAnimation = new TextKeyframeAnimation(layer2.getText().keyframes);
                textLayer.textAnimation = textKeyframeAnimation;
                textKeyframeAnimation.addUpdateListener(textLayer);
                textLayer.addAnimation(textKeyframeAnimation);
                AnimatableTextProperties textProperties = layer2.getTextProperties();
                if (textProperties != null && (animatableColorValue2 = textProperties.color) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = animatableColorValue2.createAnimation();
                    textLayer.colorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
                    baseKeyframeAnimationCreateAnimation2.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
                }
                if (textProperties != null && (animatableColorValue = textProperties.stroke) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = animatableColorValue.createAnimation();
                    textLayer.strokeColorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
                    baseKeyframeAnimationCreateAnimation3.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
                }
                if (textProperties != null && (animatableFloatValue2 = textProperties.strokeWidth) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = animatableFloatValue2.createAnimation();
                    textLayer.strokeWidthAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
                    baseKeyframeAnimationCreateAnimation4.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
                }
                if (textProperties != null && (animatableFloatValue = textProperties.tracking) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation5 = animatableFloatValue.createAnimation();
                    textLayer.trackingAnimation = (FloatKeyframeAnimation) baseKeyframeAnimationCreateAnimation5;
                    baseKeyframeAnimationCreateAnimation5.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation5);
                }
                VarHandle.storeStoreFence();
                compositionLayer = textLayer;
            }
            if (compositionLayer != null) {
                longSparseArray.put(compositionLayer.getLayerModel().getId(), compositionLayer);
                if (baseLayer2 != null) {
                    baseLayer2.setMatteLayer(compositionLayer);
                    baseLayer2 = null;
                } else {
                    this.layers.add(0, compositionLayer);
                    int iOrdinal2 = layer2.getMatteType().ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        baseLayer2 = compositionLayer;
                    }
                }
            }
            size--;
            baseLayer2 = baseLayer2;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            BaseLayer baseLayer3 = (BaseLayer) longSparseArray.get(longSparseArray.keyAt(i));
            if (baseLayer3 != null && (baseLayer = (BaseLayer) longSparseArray.get(baseLayer3.getLayerModel().getParentId())) != null) {
                baseLayer3.setParentLayer(baseLayer);
            }
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        super.addValueCallback(effectiveValueCallback, obj);
        if (obj == EffectiveAnimationProperty.TIME_REMAP) {
            if (effectiveValueCallback == null) {
                BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.setValueCallback(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(effectiveValueCallback, null);
            this.timeRemapping = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.addUpdateListener(this);
            addAnimation(this.timeRemapping);
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public final void drawLayer(Canvas canvas, Matrix matrix, int i) {
        L.beginSection("CompositionLayer#draw");
        RectF rectF = this.newClipRect;
        Layer layer = this.layerModel;
        rectF.set(0.0f, 0.0f, layer.getPreCompWidth(), layer.getPreCompHeight());
        matrix.mapRect(this.newClipRect);
        boolean z = this.effectiveDrawable.isApplyingOpacityToLayersEnabled && ((ArrayList) this.layers).size() > 1 && i != 255;
        if (z) {
            this.layerPaint.setAlpha(i);
            Utils.saveLayerCompat(canvas, this.newClipRect, this.layerPaint);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            if (((this.clipToCompositionBounds || !"__container".equals(layer.getName())) && !this.newClipRect.isEmpty()) ? canvas.clipRect(this.newClipRect) : true) {
                ((BaseLayer) ((ArrayList) this.layers).get(size)).draw(canvas, matrix, i);
            }
        }
        canvas.restore();
        L.endSection("CompositionLayer#draw");
    }

    @Override // com.oplus.anim.model.layer.BaseLayer, com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((BaseLayer) ((ArrayList) this.layers).get(size)).getBounds(this.rect, this.boundsMatrix, true);
            rectF.union(this.rect);
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public final void resolveChildKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        for (int i2 = 0; i2 < ((ArrayList) this.layers).size(); i2++) {
            ((BaseLayer) ((ArrayList) this.layers).get(i2)).resolveKeyPath(keyPath, i, list, keyPath2);
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        this.clipToCompositionBounds = z;
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public void setOutlineMasksAndMattes(boolean z) {
        super.setOutlineMasksAndMattes(z);
        Iterator it = this.layers.iterator();
        while (it.hasNext()) {
            ((BaseLayer) it.next()).setOutlineMasksAndMattes(z);
        }
    }

    @Override // com.oplus.anim.model.layer.BaseLayer
    public void setProgress(float f) {
        super.setProgress(f);
        BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
        Layer layer = this.layerModel;
        if (baseKeyframeAnimation != null) {
            f = ((layer.getComposition().getFrameRate() * ((Float) this.timeRemapping.getValue()).floatValue()) - layer.getComposition().getStartFrame()) / (this.effectiveDrawable.getComposition().getDurationFrames() + 0.01f);
        }
        if (this.timeRemapping == null) {
            f -= layer.getStartProgress();
        }
        if (layer.getTimeStretch() != 0.0f && !"__container".equals(layer.getName())) {
            f /= layer.getTimeStretch();
        }
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            ((BaseLayer) ((ArrayList) this.layers).get(size)).setProgress(f);
        }
    }
}
