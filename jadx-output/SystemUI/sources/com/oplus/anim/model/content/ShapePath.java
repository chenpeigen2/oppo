package com.oplus.anim.model.content;

import android.graphics.Path;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.oplus.anim.EffectiveAnimationComposition;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.content.CompoundTrimPathContent;
import com.oplus.anim.animation.content.Content;
import com.oplus.anim.animation.content.ShapeContent;
import com.oplus.anim.animation.keyframe.ShapeKeyframeAnimation;
import com.oplus.anim.model.animatable.AnimatableShapeValue;
import com.oplus.anim.model.layer.BaseLayer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShapePath implements ContentModel {
    public boolean hidden;
    public int index;
    public String name;
    public AnimatableShapeValue shapePath;

    public String getName() {
        return this.name;
    }

    public AnimatableShapeValue getShapePath() {
        return this.shapePath;
    }

    @Override // com.oplus.anim.model.content.ContentModel
    public final Content toContent(EffectiveAnimationDrawable effectiveAnimationDrawable, EffectiveAnimationComposition effectiveAnimationComposition, BaseLayer baseLayer) {
        ShapeContent shapeContent = new ShapeContent();
        shapeContent.path = new Path();
        shapeContent.trimPaths = new CompoundTrimPathContent();
        shapeContent.name = getName();
        shapeContent.hidden = this.hidden;
        shapeContent.effectiveDrawable = effectiveAnimationDrawable;
        ShapeKeyframeAnimation shapeKeyframeAnimationCreateAnimation = getShapePath().createAnimation();
        shapeContent.shapeAnimation = shapeKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(shapeKeyframeAnimationCreateAnimation);
        shapeKeyframeAnimationCreateAnimation.addUpdateListener(shapeContent);
        VarHandle.storeStoreFence();
        return shapeContent;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.name);
        sb.append(", index=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.index, '}');
    }
}
