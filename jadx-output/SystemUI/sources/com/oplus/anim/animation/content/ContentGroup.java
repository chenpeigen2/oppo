package com.oplus.anim.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.animation.content.BaseStrokeContent$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.LPaint;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.TransformKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.KeyPathElement;
import com.oplus.anim.model.animatable.AnimatableTransform;
import com.oplus.anim.model.content.ContentModel;
import com.oplus.anim.model.content.ShapeGroup;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.utils.Utils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ContentGroup implements DrawingContent, PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    public final List contents;
    public final EffectiveAnimationDrawable effectiveDrawable;
    public final boolean hidden;
    public final Matrix matrix;
    public final String name;
    public final LPaint offScreenPaint;
    public final RectF offScreenRectF;
    public final Path path;
    public List pathContents;
    public final RectF rect;
    public final TransformKeyframeAnimation transformAnimation;

    public ContentGroup(EffectiveAnimationDrawable effectiveAnimationDrawable, BaseLayer baseLayer, String str, boolean z, List list, AnimatableTransform animatableTransform) {
        this.offScreenPaint = new LPaint();
        this.offScreenRectF = new RectF();
        this.matrix = new Matrix();
        this.path = new Path();
        this.rect = new RectF();
        this.name = str;
        this.effectiveDrawable = effectiveAnimationDrawable;
        this.hidden = z;
        this.contents = list;
        if (animatableTransform != null) {
            TransformKeyframeAnimation transformKeyframeAnimationCreateAnimation = animatableTransform.createAnimation();
            this.transformAnimation = transformKeyframeAnimationCreateAnimation;
            transformKeyframeAnimationCreateAnimation.addAnimationsToLayer(baseLayer);
            transformKeyframeAnimationCreateAnimation.addListener(this);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            Content content = (Content) arrayList2.get(size);
            if (content instanceof GreedyContent) {
                arrayList.add((GreedyContent) content);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((GreedyContent) arrayList.get(size2)).absorbContent(list.listIterator(arrayList2.size()));
        }
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            transformKeyframeAnimation.applyValueCallback(effectiveValueCallback, obj);
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.hidden) {
            return;
        }
        this.matrix.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.preConcat(transformKeyframeAnimation.getMatrix());
            i = (int) BaseStrokeContent$$ExternalSyntheticOutline0.m((transformKeyframeAnimation.getOpacity() == null ? 100 : ((Integer) transformKeyframeAnimation.getOpacity().getValue()).intValue()) / 100.0f, i, 255.0f, 255.0f);
        }
        boolean z = false;
        if (this.effectiveDrawable.isApplyingOpacityToLayersEnabled) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= ((ArrayList) this.contents).size()) {
                    break;
                }
                if (!(((ArrayList) this.contents).get(i2) instanceof DrawingContent) || (i3 = i3 + 1) < 2) {
                    i2++;
                } else if (i != 255) {
                    z = true;
                }
            }
        }
        if (z) {
            this.offScreenRectF.set(0.0f, 0.0f, 0.0f, 0.0f);
            getBounds(this.offScreenRectF, this.matrix, true);
            LPaint lPaint = this.offScreenPaint;
            lPaint.setAlpha(i);
            Utils.saveLayerCompat(canvas, this.offScreenRectF, lPaint);
        }
        if (z) {
            i = 255;
        }
        for (int size = ((ArrayList) this.contents).size() - 1; size >= 0; size--) {
            Object obj = ((ArrayList) this.contents).get(size);
            if (obj instanceof DrawingContent) {
                ((DrawingContent) obj).draw(canvas, this.matrix, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.matrix.set(matrix);
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.preConcat(transformKeyframeAnimation.getMatrix());
        }
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = ((ArrayList) this.contents).size() - 1; size >= 0; size--) {
            Content content = (Content) ((ArrayList) this.contents).get(size);
            if (content instanceof DrawingContent) {
                ((DrawingContent) content).getBounds(this.rect, this.matrix, z);
                rectF.union(this.rect);
            }
        }
    }

    public List<Content> getContents() {
        return this.contents;
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
        this.matrix.reset();
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            this.matrix.set(transformKeyframeAnimation.getMatrix());
        }
        this.path.reset();
        if (this.hidden) {
            return this.path;
        }
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            Content content = (Content) this.contents.get(size);
            if (content instanceof PathContent) {
                this.path.addPath(((PathContent) content).getPath(), this.matrix);
            }
        }
        return this.path;
    }

    public List<PathContent> getPathList() {
        if (this.pathContents == null) {
            this.pathContents = new ArrayList();
            for (int i = 0; i < this.contents.size(); i++) {
                Content content = (Content) this.contents.get(i);
                if (content instanceof PathContent) {
                    this.pathContents.add((PathContent) content);
                }
            }
        }
        return this.pathContents;
    }

    public Matrix getTransformationMatrix() {
        TransformKeyframeAnimation transformKeyframeAnimation = this.transformAnimation;
        if (transformKeyframeAnimation != null) {
            return transformKeyframeAnimation.getMatrix();
        }
        this.matrix.reset();
        return this.matrix;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        if (keyPath.matches(i, getName()) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                String name = getName();
                KeyPath keyPath3 = new KeyPath(keyPath2);
                keyPath3.keys.add(name);
                if (keyPath.fullyResolvesTo(i, getName())) {
                    KeyPath keyPath4 = new KeyPath(keyPath3);
                    keyPath4.resolvedElement = this;
                    list.add(keyPath4);
                }
                keyPath2 = keyPath3;
            }
            if (keyPath.propagateToChildren(i, getName())) {
                int iIncrementDepthBy = keyPath.incrementDepthBy(i, getName()) + i;
                for (int i2 = 0; i2 < ((ArrayList) this.contents).size(); i2++) {
                    Content content = (Content) ((ArrayList) this.contents).get(i2);
                    if (content instanceof KeyPathElement) {
                        ((KeyPathElement) content).resolveKeyPath(keyPath, iIncrementDepthBy, list, keyPath2);
                    }
                }
            }
        }
    }

    @Override // com.oplus.anim.animation.content.Content
    public final void setContents(List list, List list2) {
        ArrayList arrayList = new ArrayList(((ArrayList) this.contents).size() + list.size());
        arrayList.addAll(list);
        for (int size = ((ArrayList) this.contents).size() - 1; size >= 0; size--) {
            Content content = (Content) ((ArrayList) this.contents).get(size);
            content.setContents(arrayList, this.contents.subList(0, size));
            arrayList.add(content);
        }
    }

    public ContentGroup(EffectiveAnimationDrawable effectiveAnimationDrawable, BaseLayer baseLayer, ShapeGroup shapeGroup, EffectiveAnimationComposition effectiveAnimationComposition) {
        AnimatableTransform animatableTransform;
        String name = shapeGroup.getName();
        boolean z = shapeGroup.hidden;
        List<ContentModel> items = shapeGroup.getItems();
        ArrayList arrayList = new ArrayList(items.size());
        int i = 0;
        for (int i2 = 0; i2 < items.size(); i2++) {
            Content content = items.get(i2).toContent(effectiveAnimationDrawable, effectiveAnimationComposition, baseLayer);
            if (content != null) {
                arrayList.add(content);
            }
        }
        List<ContentModel> items2 = shapeGroup.getItems();
        while (true) {
            if (i >= items2.size()) {
                animatableTransform = null;
                break;
            }
            ContentModel contentModel = items2.get(i);
            if (contentModel instanceof AnimatableTransform) {
                animatableTransform = (AnimatableTransform) contentModel;
                break;
            }
            i++;
        }
        this(effectiveAnimationDrawable, baseLayer, name, z, arrayList, animatableTransform);
    }
}
