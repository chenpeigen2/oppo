package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ColorKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.DropShadowKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.IntegerKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableIntegerValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTextRangeSelector;
import com.airbnb.lottie.model.animatable.AnimatableTextStyle;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.model.content.TextRangeUnits;
import com.airbnb.lottie.model.layer.TextLayer;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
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
    public Boolean hasMasks;
    public Boolean hasMatte;
    public final Paint layerPaint;
    public final List layers;
    public final RectF newClipRect;
    public float progress;
    public final RectF rect;
    public BaseKeyframeAnimation timeRemapping;

    public CompositionLayer(LottieDrawable lottieDrawable, Layer layer, List list, LottieComposition lottieComposition) {
        int i;
        BaseLayer baseLayer;
        BaseLayer compositionLayer;
        AnimatableTextRangeSelector animatableTextRangeSelector;
        AnimatableTextRangeSelector animatableTextRangeSelector2;
        AnimatableIntegerValue animatableIntegerValue;
        AnimatableTextRangeSelector animatableTextRangeSelector3;
        AnimatableIntegerValue animatableIntegerValue2;
        AnimatableTextRangeSelector animatableTextRangeSelector4;
        AnimatableIntegerValue animatableIntegerValue3;
        AnimatableTextStyle animatableTextStyle;
        AnimatableIntegerValue animatableIntegerValue4;
        AnimatableTextStyle animatableTextStyle2;
        AnimatableFloatValue animatableFloatValue;
        AnimatableTextStyle animatableTextStyle3;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableTextStyle animatableTextStyle4;
        AnimatableColorValue animatableColorValue;
        AnimatableTextStyle animatableTextStyle5;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.layers = new ArrayList();
        this.rect = new RectF();
        this.newClipRect = new RectF();
        this.layerPaint = new Paint();
        this.clipToCompositionBounds = true;
        AnimatableFloatValue timeRemapping = layer.getTimeRemapping();
        if (timeRemapping != null) {
            FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation = timeRemapping.createAnimation();
            this.timeRemapping = floatKeyframeAnimationCreateAnimation;
            addAnimation(floatKeyframeAnimationCreateAnimation);
            this.timeRemapping.addUpdateListener(this);
        } else {
            this.timeRemapping = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(lottieComposition.getLayers().size());
        int size = list.size() - 1;
        BaseLayer baseLayer2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            Layer layer2 = (Layer) list.get(size);
            int iOrdinal = layer2.getLayerType().ordinal();
            if (iOrdinal == 0) {
                compositionLayer = new CompositionLayer(lottieDrawable, layer2, (List) lottieComposition.precomps.get(layer2.getRefId()), lottieComposition);
            } else if (iOrdinal == 1) {
                SolidLayer solidLayer = new SolidLayer(lottieDrawable, layer2);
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
                ImageLayer imageLayer = new ImageLayer(lottieDrawable, layer2);
                imageLayer.paint = new LPaint(3);
                imageLayer.f129src = new Rect();
                imageLayer.dst = new Rect();
                String refId = layer2.getRefId();
                LottieComposition lottieComposition2 = lottieDrawable.composition;
                imageLayer.lottieImageAsset = lottieComposition2 == null ? null : lottieComposition2.getImages().get(refId);
                if (imageLayer.getDropShadowEffect() != null) {
                    imageLayer.dropShadowAnimation = new DropShadowKeyframeAnimation(imageLayer, imageLayer, imageLayer.getDropShadowEffect());
                }
                VarHandle.storeStoreFence();
                compositionLayer = imageLayer;
            } else if (iOrdinal == 3) {
                compositionLayer = new NullLayer(lottieDrawable, layer2);
            } else if (iOrdinal == 4) {
                ShapeLayer shapeLayer = new ShapeLayer(lottieDrawable, layer2);
                shapeLayer.compositionLayer = this;
                ContentGroup contentGroup = new ContentGroup(lottieDrawable, shapeLayer, new ShapeGroup("__container", false, layer2.getShapes()), lottieComposition);
                shapeLayer.contentGroup = contentGroup;
                List list2 = Collections.EMPTY_LIST;
                contentGroup.setContents(list2, list2);
                VarHandle.storeStoreFence();
                compositionLayer = shapeLayer;
            } else if (iOrdinal != 5) {
                Logger.warning("Unknown layer type " + layer2.getLayerType());
                compositionLayer = null;
            } else {
                TextLayer textLayer = new TextLayer(lottieDrawable, layer2);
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
                textLayer.textRangeUnits = TextRangeUnits.INDEX;
                textLayer.lottieDrawable = lottieDrawable;
                textLayer.composition = layer2.getComposition();
                TextKeyframeAnimation textKeyframeAnimation = new TextKeyframeAnimation(layer2.getText().keyframes);
                textLayer.textAnimation = textKeyframeAnimation;
                textKeyframeAnimation.addUpdateListener(textLayer);
                textLayer.addAnimation(textKeyframeAnimation);
                AnimatableTextProperties textProperties = layer2.getTextProperties();
                if (textProperties != null && (animatableTextStyle5 = textProperties.textStyle) != null && (animatableColorValue2 = animatableTextStyle5.color) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation = animatableColorValue2.createAnimation();
                    textLayer.colorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation;
                    baseKeyframeAnimationCreateAnimation.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
                }
                if (textProperties != null && (animatableTextStyle4 = textProperties.textStyle) != null && (animatableColorValue = animatableTextStyle4.stroke) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation2 = animatableColorValue.createAnimation();
                    textLayer.strokeColorAnimation = (ColorKeyframeAnimation) baseKeyframeAnimationCreateAnimation2;
                    baseKeyframeAnimationCreateAnimation2.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation2);
                }
                if (textProperties != null && (animatableTextStyle3 = textProperties.textStyle) != null && (animatableFloatValue2 = animatableTextStyle3.strokeWidth) != null) {
                    FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation2 = animatableFloatValue2.createAnimation();
                    textLayer.strokeWidthAnimation = floatKeyframeAnimationCreateAnimation2;
                    floatKeyframeAnimationCreateAnimation2.addUpdateListener(textLayer);
                    textLayer.addAnimation(floatKeyframeAnimationCreateAnimation2);
                }
                if (textProperties != null && (animatableTextStyle2 = textProperties.textStyle) != null && (animatableFloatValue = animatableTextStyle2.tracking) != null) {
                    FloatKeyframeAnimation floatKeyframeAnimationCreateAnimation3 = animatableFloatValue.createAnimation();
                    textLayer.trackingAnimation = floatKeyframeAnimationCreateAnimation3;
                    floatKeyframeAnimationCreateAnimation3.addUpdateListener(textLayer);
                    textLayer.addAnimation(floatKeyframeAnimationCreateAnimation3);
                }
                if (textProperties != null && (animatableTextStyle = textProperties.textStyle) != null && (animatableIntegerValue4 = animatableTextStyle.opacity) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation3 = animatableIntegerValue4.createAnimation();
                    textLayer.opacityAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation3;
                    baseKeyframeAnimationCreateAnimation3.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation3);
                }
                if (textProperties != null && (animatableTextRangeSelector4 = textProperties.rangeSelector) != null && (animatableIntegerValue3 = animatableTextRangeSelector4.start) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation4 = animatableIntegerValue3.createAnimation();
                    textLayer.textRangeStartAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation4;
                    baseKeyframeAnimationCreateAnimation4.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation4);
                }
                if (textProperties != null && (animatableTextRangeSelector3 = textProperties.rangeSelector) != null && (animatableIntegerValue2 = animatableTextRangeSelector3.end) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation5 = animatableIntegerValue2.createAnimation();
                    textLayer.textRangeEndAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation5;
                    baseKeyframeAnimationCreateAnimation5.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation5);
                }
                if (textProperties != null && (animatableTextRangeSelector2 = textProperties.rangeSelector) != null && (animatableIntegerValue = animatableTextRangeSelector2.offset) != null) {
                    BaseKeyframeAnimation baseKeyframeAnimationCreateAnimation6 = animatableIntegerValue.createAnimation();
                    textLayer.textRangeOffsetAnimation = (IntegerKeyframeAnimation) baseKeyframeAnimationCreateAnimation6;
                    baseKeyframeAnimationCreateAnimation6.addUpdateListener(textLayer);
                    textLayer.addAnimation(baseKeyframeAnimationCreateAnimation6);
                }
                if (textProperties != null && (animatableTextRangeSelector = textProperties.rangeSelector) != null) {
                    textLayer.textRangeUnits = animatableTextRangeSelector.units;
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

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public final void addValueCallback(LottieValueCallback lottieValueCallback, Object obj) {
        super.addValueCallback(lottieValueCallback, obj);
        if (obj == LottieProperty.TIME_REMAP) {
            if (lottieValueCallback == null) {
                BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
                if (baseKeyframeAnimation != null) {
                    baseKeyframeAnimation.setValueCallback(null);
                    return;
                }
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback, null);
            this.timeRemapping = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.addUpdateListener(this);
            addAnimation(this.timeRemapping);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void drawLayer(Canvas canvas, Matrix matrix, int i) {
        if (L.traceEnabled) {
            L.beginSection("CompositionLayer#draw");
        }
        RectF rectF = this.newClipRect;
        Layer layer = this.layerModel;
        rectF.set(0.0f, 0.0f, layer.getPreCompWidth(), layer.getPreCompHeight());
        matrix.mapRect(this.newClipRect);
        boolean z = this.lottieDrawable.isApplyingOpacityToLayersEnabled && ((ArrayList) this.layers).size() > 1 && i != 255;
        if (z) {
            this.layerPaint.setAlpha(i);
            Utils.saveLayerCompat$1(canvas, this.newClipRect, this.layerPaint);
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
        if (L.traceEnabled) {
            L.endSection("CompositionLayer#draw");
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
            this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((BaseLayer) ((ArrayList) this.layers).get(size)).getBounds(this.rect, this.boundsMatrix, true);
            rectF.union(this.rect);
        }
    }

    public float getProgress() {
        return this.progress;
    }

    public final boolean hasMasks() {
        if (this.hasMasks == null) {
            for (int size = ((ArrayList) this.layers).size() - 1; size >= 0; size--) {
                BaseLayer baseLayer = (BaseLayer) ((ArrayList) this.layers).get(size);
                if (baseLayer instanceof ShapeLayer) {
                    if (baseLayer.hasMasksOnThisLayer()) {
                        this.hasMasks = Boolean.TRUE;
                        return true;
                    }
                } else if ((baseLayer instanceof CompositionLayer) && ((CompositionLayer) baseLayer).hasMasks()) {
                    this.hasMasks = Boolean.TRUE;
                    return true;
                }
            }
            this.hasMasks = Boolean.FALSE;
        }
        return this.hasMasks.booleanValue();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public final void resolveChildKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        for (int i2 = 0; i2 < ((ArrayList) this.layers).size(); i2++) {
            ((BaseLayer) ((ArrayList) this.layers).get(i2)).resolveKeyPath(keyPath, i, list, keyPath2);
        }
    }

    public void setClipToCompositionBounds(boolean z) {
        this.clipToCompositionBounds = z;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void setOutlineMasksAndMattes(boolean z) {
        super.setOutlineMasksAndMattes(z);
        Iterator it = this.layers.iterator();
        while (it.hasNext()) {
            ((BaseLayer) it.next()).setOutlineMasksAndMattes(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void setProgress(float f) {
        if (L.traceEnabled) {
            L.beginSection("CompositionLayer#setProgress");
        }
        this.progress = f;
        super.setProgress(f);
        BaseKeyframeAnimation baseKeyframeAnimation = this.timeRemapping;
        Layer layer = this.layerModel;
        if (baseKeyframeAnimation != null) {
            f = ((layer.getComposition().getFrameRate() * ((Float) this.timeRemapping.getValue()).floatValue()) - layer.getComposition().getStartFrame()) / (this.lottieDrawable.getComposition().getDurationFrames() + 0.01f);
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
        if (L.traceEnabled) {
            L.endSection("CompositionLayer#setProgress");
        }
    }
}
