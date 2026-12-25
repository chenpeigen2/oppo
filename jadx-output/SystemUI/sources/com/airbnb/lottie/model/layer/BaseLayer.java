package com.airbnb.lottie.model.layer;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.PerformanceTracker;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.DropShadowEffect;
import com.airbnb.lottie.utils.MeanCalculator;
import com.airbnb.lottie.value.LottieValueCallback;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    public final List animations;
    public BlurMaskFilter blurMaskFilter;
    public float blurMaskFilterRadius;
    public final Matrix boundsMatrix;
    public final RectF canvasBounds;
    public final LPaint clearPaint;
    public final String drawTraceName;
    public final LPaint dstInPaint;
    public final LPaint dstOutPaint;
    public final FloatKeyframeAnimation inOutAnimation;
    public final Layer layerModel;
    public final LottieDrawable lottieDrawable;
    public final MaskKeyframeAnimation mask;
    public final RectF maskBoundsRect;
    public final RectF matteBoundsRect;
    public BaseLayer matteLayer;
    public final LPaint mattePaint;
    public boolean outlineMasksAndMattes;
    public LPaint outlineMasksAndMattesPaint;
    public BaseLayer parentLayer;
    public List parentLayers;
    public final RectF rect;
    public LPaint solidWhitePaint;
    public final RectF tempMaskBoundsRect;
    public final TransformKeyframeAnimation transform;
    public boolean visible;
    public final Path path = new Path();
    public final Matrix matrix = new Matrix();
    public final Matrix canvasMatrix = new Matrix();
    public final LPaint contentPaint = new LPaint(1);

    public BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dstInPaint = new LPaint(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.dstOutPaint = new LPaint(mode2);
        LPaint lPaint = new LPaint(1);
        this.mattePaint = lPaint;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        LPaint lPaint2 = new LPaint();
        lPaint2.setXfermode(new PorterDuffXfermode(mode3));
        this.clearPaint = lPaint2;
        this.rect = new RectF();
        this.canvasBounds = new RectF();
        this.maskBoundsRect = new RectF();
        this.matteBoundsRect = new RectF();
        this.tempMaskBoundsRect = new RectF();
        this.boundsMatrix = new Matrix();
        this.animations = new ArrayList();
        this.visible = true;
        this.blurMaskFilterRadius = 0.0f;
        this.lottieDrawable = lottieDrawable;
        this.layerModel = layer;
        this.drawTraceName = layer.getName() + "#draw";
        if (layer.getMatteType() == Layer.MatteType.INVERT) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = layer.getTransform().createAnimation();
        this.transform = transformKeyframeAnimationCreateAnimation;
        transformKeyframeAnimationCreateAnimation.addListener(this);
        if (layer.getMasks() != null && !layer.getMasks().isEmpty()) {
            List<Mask> masks = layer.getMasks();
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation();
            maskKeyframeAnimation.masks = masks;
            maskKeyframeAnimation.maskAnimations = new ArrayList(masks.size());
            maskKeyframeAnimation.opacityAnimations = new ArrayList(masks.size());
            for (int i = 0; i < masks.size(); i++) {
                maskKeyframeAnimation.maskAnimations.add(masks.get(i).getMaskPath().createAnimation());
                maskKeyframeAnimation.opacityAnimations.add(masks.get(i).getOpacity().createAnimation());
            }
            VarHandle.storeStoreFence();
            this.mask = maskKeyframeAnimation;
            Iterator<BaseKeyframeAnimation> it = maskKeyframeAnimation.getMaskAnimations().iterator();
            while (it.hasNext()) {
                it.next().addUpdateListener(this);
            }
            for (BaseKeyframeAnimation baseKeyframeAnimation : this.mask.getOpacityAnimations()) {
                addAnimation(baseKeyframeAnimation);
                baseKeyframeAnimation.addUpdateListener(this);
            }
        }
        Layer layer2 = this.layerModel;
        if (layer2.getInOutKeyframes().isEmpty()) {
            setVisible(true);
            return;
        }
        FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(layer2.getInOutKeyframes());
        this.inOutAnimation = floatKeyframeAnimation;
        floatKeyframeAnimation.isDiscrete = true;
        BaseLayer$$ExternalSyntheticLambda0 baseLayer$$ExternalSyntheticLambda0 = new BaseLayer$$ExternalSyntheticLambda0();
        baseLayer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        floatKeyframeAnimation.addUpdateListener(baseLayer$$ExternalSyntheticLambda0);
        setVisible(((Float) this.inOutAnimation.getValue()).floatValue() == 1.0f);
        addAnimation(this.inOutAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisible(boolean z) {
        if (z != this.visible) {
            this.visible = z;
            this.lottieDrawable.invalidateSelf();
        }
    }

    public final void addAnimation(BaseKeyframeAnimation baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.animations.add(baseKeyframeAnimation);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public void addValueCallback(LottieValueCallback lottieValueCallback, Object obj) {
        this.transform.applyValueCallback(lottieValueCallback, obj);
    }

    public final void buildParentLayerListIfNeeded() {
        if (this.parentLayers != null) {
            return;
        }
        if (this.parentLayer == null) {
            this.parentLayers = Collections.EMPTY_LIST;
            return;
        }
        this.parentLayers = new ArrayList();
        for (BaseLayer baseLayer = this.parentLayer; baseLayer != null; baseLayer = baseLayer.parentLayer) {
            this.parentLayers.add(baseLayer);
        }
    }

    public final void clearCanvas(Canvas canvas) {
        if (L.traceEnabled) {
            L.beginSection("Layer#clearLayer");
        }
        RectF rectF = this.rect;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.clearPaint);
        if (L.traceEnabled) {
            L.endSection("Layer#clearLayer");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r21, android.graphics.Matrix r22, int r23) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.BaseLayer.draw(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    public abstract void drawLayer(Canvas canvas, Matrix matrix, int i);

    public LBlendMode getBlendMode() {
        return this.layerModel.getBlendMode();
    }

    public BlurEffect getBlurEffect() {
        return this.layerModel.getBlurEffect();
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        buildParentLayerListIfNeeded();
        this.boundsMatrix.set(matrix);
        if (z) {
            List list = this.parentLayers;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.boundsMatrix.preConcat(((BaseLayer) this.parentLayers.get(size)).transform.getMatrix());
                }
            } else {
                BaseLayer baseLayer = this.parentLayer;
                if (baseLayer != null) {
                    this.boundsMatrix.preConcat(baseLayer.transform.getMatrix());
                }
            }
        }
        this.boundsMatrix.preConcat(this.transform.getMatrix());
    }

    public DropShadowEffect getDropShadowEffect() {
        return this.layerModel.getDropShadowEffect();
    }

    public Layer getLayerModel() {
        return this.layerModel;
    }

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public String getName() {
        return this.layerModel.getName();
    }

    public final boolean hasMasksOnThisLayer() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.mask;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.getMaskAnimations().isEmpty()) ? false : true;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public final void recordRenderTime(float f) {
        PerformanceTracker performanceTracker = this.lottieDrawable.getComposition().getPerformanceTracker();
        String name = this.layerModel.getName();
        if (performanceTracker.enabled) {
            MeanCalculator meanCalculator = (MeanCalculator) performanceTracker.layerRenderTimes.get(name);
            if (meanCalculator == null) {
                meanCalculator = new MeanCalculator();
                performanceTracker.layerRenderTimes.put(name, meanCalculator);
            }
            float f2 = meanCalculator.sum + f;
            meanCalculator.sum = f2;
            int i = meanCalculator.n + 1;
            meanCalculator.n = i;
            if (i == Integer.MAX_VALUE) {
                meanCalculator.sum = f2 / 2.0f;
                meanCalculator.n = i / 2;
            }
            if (name.equals("__container")) {
                Iterator it = performanceTracker.frameListeners.iterator();
                if (it.hasNext()) {
                    throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
                }
            }
        }
    }

    public final void removeAnimation(BaseKeyframeAnimation baseKeyframeAnimation) {
        this.animations.remove(baseKeyframeAnimation);
    }

    public void resolveChildKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        BaseLayer baseLayer = this.matteLayer;
        if (baseLayer != null) {
            String name = baseLayer.getName();
            KeyPath keyPath3 = new KeyPath(keyPath2);
            keyPath3.keys.add(name);
            if (keyPath.fullyResolvesTo(i, this.matteLayer.getName())) {
                BaseLayer baseLayer2 = this.matteLayer;
                KeyPath keyPath4 = new KeyPath(keyPath3);
                keyPath4.resolvedElement = baseLayer2;
                list.add(keyPath4);
            }
            if (keyPath.propagateToChildren(i, getName())) {
                this.matteLayer.resolveChildKeyPath(keyPath, keyPath.incrementDepthBy(i, this.matteLayer.getName()) + i, list, keyPath3);
            }
        }
        if (keyPath.matches(i, getName())) {
            if (!"__container".equals(getName())) {
                String name2 = getName();
                KeyPath keyPath5 = new KeyPath(keyPath2);
                keyPath5.keys.add(name2);
                if (keyPath.fullyResolvesTo(i, getName())) {
                    KeyPath keyPath6 = new KeyPath(keyPath5);
                    keyPath6.resolvedElement = this;
                    list.add(keyPath6);
                }
                keyPath2 = keyPath5;
            }
            if (keyPath.propagateToChildren(i, getName())) {
                resolveChildKeyPath(keyPath, keyPath.incrementDepthBy(i, getName()) + i, list, keyPath2);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void setContents(List list, List list2) {
    }

    public void setMatteLayer(BaseLayer baseLayer) {
        this.matteLayer = baseLayer;
    }

    public void setOutlineMasksAndMattes(boolean z) {
        if (z && this.outlineMasksAndMattesPaint == null) {
            this.outlineMasksAndMattesPaint = new LPaint();
        }
        this.outlineMasksAndMattes = z;
    }

    public void setParentLayer(BaseLayer baseLayer) {
        this.parentLayer = baseLayer;
    }

    public void setProgress(float f) {
        if (L.traceEnabled) {
            L.beginSection("BaseLayer#setProgress");
            L.beginSection("BaseLayer#setProgress.transform");
        }
        this.transform.setProgress(f);
        if (L.traceEnabled) {
            L.endSection("BaseLayer#setProgress.transform");
        }
        MaskKeyframeAnimation maskKeyframeAnimation = this.mask;
        if (maskKeyframeAnimation != null) {
            if (L.traceEnabled) {
                L.beginSection("BaseLayer#setProgress.mask");
            }
            for (int i = 0; i < maskKeyframeAnimation.getMaskAnimations().size(); i++) {
                maskKeyframeAnimation.getMaskAnimations().get(i).setProgress(f);
            }
            if (L.traceEnabled) {
                L.endSection("BaseLayer#setProgress.mask");
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.inOutAnimation;
        if (floatKeyframeAnimation != null) {
            if (L.traceEnabled) {
                L.beginSection("BaseLayer#setProgress.inout");
            }
            floatKeyframeAnimation.setProgress(f);
            if (L.traceEnabled) {
                L.endSection("BaseLayer#setProgress.inout");
            }
        }
        if (this.matteLayer != null) {
            if (L.traceEnabled) {
                L.beginSection("BaseLayer#setProgress.matte");
            }
            this.matteLayer.setProgress(f);
            if (L.traceEnabled) {
                L.endSection("BaseLayer#setProgress.matte");
            }
        }
        if (L.traceEnabled) {
            L.beginSection("BaseLayer#setProgress.animations." + ((ArrayList) this.animations).size());
        }
        for (int i2 = 0; i2 < ((ArrayList) this.animations).size(); i2++) {
            ((BaseKeyframeAnimation) ((ArrayList) this.animations).get(i2)).setProgress(f);
        }
        if (L.traceEnabled) {
            L.endSection("BaseLayer#setProgress.animations." + ((ArrayList) this.animations).size());
            L.endSection("BaseLayer#setProgress");
        }
    }
}
