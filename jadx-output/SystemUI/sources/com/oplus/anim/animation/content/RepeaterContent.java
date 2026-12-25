package com.oplus.anim.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.animation.keyframe.TransformKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.layer.BaseLayer;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RepeaterContent implements DrawingContent, PathContent, GreedyContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    public ContentGroup contentGroup;
    public FloatKeyframeAnimation copies;
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean hidden;
    public BaseLayer layer;
    public Matrix matrix;
    public String name;
    public FloatKeyframeAnimation offset;
    public Path path;
    public TransformKeyframeAnimation transform;

    @Override // com.oplus.anim.animation.content.GreedyContent
    public final void absorbContent(ListIterator listIterator) {
        if (this.contentGroup != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add((Content) listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.contentGroup = new ContentGroup(this.effectiveDrawable, this.layer, "Repeater", this.hidden, arrayList, null);
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        if (this.transform.applyValueCallback(effectiveValueCallback, obj)) {
            return;
        }
        if (obj == EffectiveAnimationProperty.REPEATER_COPIES) {
            this.copies.setValueCallback(effectiveValueCallback);
        } else if (obj == EffectiveAnimationProperty.REPEATER_OFFSET) {
            this.offset.setValueCallback(effectiveValueCallback);
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i) {
        float fFloatValue = ((Float) this.copies.getValue()).floatValue();
        float fFloatValue2 = ((Float) this.offset.getValue()).floatValue();
        TransformKeyframeAnimation transformKeyframeAnimation = this.transform;
        float fFloatValue3 = ((Float) transformKeyframeAnimation.getStartOpacity().getValue()).floatValue() / 100.0f;
        float fFloatValue4 = ((Float) transformKeyframeAnimation.getEndOpacity().getValue()).floatValue() / 100.0f;
        for (int i2 = ((int) fFloatValue) - 1; i2 >= 0; i2--) {
            this.matrix.set(matrix);
            float f = i2;
            this.matrix.preConcat(transformKeyframeAnimation.getMatrixForRepeater(f + fFloatValue2));
            this.contentGroup.draw(canvas, this.matrix, (int) (MiscUtils.lerp(fFloatValue3, fFloatValue4, f / fFloatValue) * i));
        }
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public final void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.contentGroup.getBounds(rectF, matrix, z);
    }

    @Override // com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
        Path path = this.contentGroup.getPath();
        this.path.reset();
        float fFloatValue = ((Float) this.copies.getValue()).floatValue();
        float fFloatValue2 = ((Float) this.offset.getValue()).floatValue();
        for (int i = ((int) fFloatValue) - 1; i >= 0; i--) {
            this.matrix.set(this.transform.getMatrixForRepeater(i + fFloatValue2));
            this.path.addPath(path, this.matrix);
        }
        return this.path;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
        for (int i2 = 0; i2 < this.contentGroup.getContents().size(); i2++) {
            Content content = this.contentGroup.getContents().get(i2);
            if (content instanceof KeyPathElementContent) {
                MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, (KeyPathElementContent) content);
            }
        }
    }

    @Override // com.oplus.anim.animation.content.Content
    public final void setContents(List list, List list2) {
        this.contentGroup.setContents(list, list2);
    }
}
