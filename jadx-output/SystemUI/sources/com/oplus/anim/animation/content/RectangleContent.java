package com.oplus.anim.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.FloatKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RectangleContent implements BaseKeyframeAnimation.AnimationListener, KeyPathElementContent, PathContent {
    public FloatKeyframeAnimation cornerRadiusAnimation;
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean hidden;
    public boolean isPathValid;
    public String name;
    public Path path;
    public BaseKeyframeAnimation positionAnimation;
    public RectF rect;
    public BaseKeyframeAnimation roundedCornersAnimation;
    public BaseKeyframeAnimation sizeAnimation;
    public CompoundTrimPathContent trimPaths;

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        if (obj == EffectiveAnimationProperty.RECTANGLE_SIZE) {
            this.sizeAnimation.setValueCallback(effectiveValueCallback);
        } else if (obj == EffectiveAnimationProperty.POSITION) {
            this.positionAnimation.setValueCallback(effectiveValueCallback);
        } else if (obj == EffectiveAnimationProperty.CORNER_RADIUS) {
            this.cornerRadiusAnimation.setValueCallback(effectiveValueCallback);
        }
    }

    @Override // com.oplus.anim.animation.content.KeyPathElementContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
        BaseKeyframeAnimation baseKeyframeAnimation;
        boolean z = this.isPathValid;
        Path path = this.path;
        if (z) {
            return path;
        }
        path.reset();
        if (this.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        PointF pointF = (PointF) this.sizeAnimation.getValue();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        FloatKeyframeAnimation floatKeyframeAnimation = this.cornerRadiusAnimation;
        float floatValue = floatKeyframeAnimation == null ? 0.0f : floatKeyframeAnimation.getFloatValue();
        if (floatValue == 0.0f && (baseKeyframeAnimation = this.roundedCornersAnimation) != null) {
            floatValue = Math.min(((Float) baseKeyframeAnimation.getValue()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (floatValue > fMin) {
            floatValue = fMin;
        }
        PointF pointF2 = (PointF) this.positionAnimation.getValue();
        this.path.moveTo(pointF2.x + f, (pointF2.y - f2) + floatValue);
        this.path.lineTo(pointF2.x + f, (pointF2.y + f2) - floatValue);
        if (floatValue > 0.0f) {
            RectF rectF = this.rect;
            float f3 = pointF2.x + f;
            float f4 = floatValue * 2.0f;
            float f5 = pointF2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            this.path.arcTo(this.rect, 0.0f, 90.0f, false);
        }
        this.path.lineTo((pointF2.x - f) + floatValue, pointF2.y + f2);
        if (floatValue > 0.0f) {
            RectF rectF2 = this.rect;
            float f6 = pointF2.x - f;
            float f7 = pointF2.y + f2;
            float f8 = floatValue * 2.0f;
            rectF2.set(f6, f7 - f8, f8 + f6, f7);
            this.path.arcTo(this.rect, 90.0f, 90.0f, false);
        }
        this.path.lineTo(pointF2.x - f, (pointF2.y - f2) + floatValue);
        if (floatValue > 0.0f) {
            RectF rectF3 = this.rect;
            float f9 = pointF2.x - f;
            float f10 = pointF2.y - f2;
            float f11 = floatValue * 2.0f;
            rectF3.set(f9, f10, f9 + f11, f11 + f10);
            this.path.arcTo(this.rect, 180.0f, 90.0f, false);
        }
        this.path.lineTo((pointF2.x + f) - floatValue, pointF2.y - f2);
        if (floatValue > 0.0f) {
            RectF rectF4 = this.rect;
            float f12 = pointF2.x + f;
            float f13 = floatValue * 2.0f;
            float f14 = pointF2.y - f2;
            rectF4.set(f12 - f13, f14, f12, f13 + f14);
            this.path.arcTo(this.rect, 270.0f, 90.0f, false);
        }
        this.path.close();
        this.trimPaths.apply(this.path);
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.isPathValid = false;
        this.effectiveDrawable.invalidateSelf();
    }

    @Override // com.oplus.anim.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i, List list, KeyPath keyPath2) {
        MiscUtils.resolveKeyPath(keyPath, i, list, keyPath2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    @Override // com.oplus.anim.animation.content.Content
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContents(java.util.List r5, java.util.List r6) {
        /*
            r4 = this;
            r6 = 0
        L1:
            r0 = r5
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            if (r6 >= r1) goto L39
            java.lang.Object r0 = r0.get(r6)
            com.oplus.anim.animation.content.Content r0 = (com.oplus.anim.animation.content.Content) r0
            boolean r1 = r0 instanceof com.oplus.anim.animation.content.TrimPathContent
            if (r1 == 0) goto L2a
            r1 = r0
            com.oplus.anim.animation.content.TrimPathContent r1 = (com.oplus.anim.animation.content.TrimPathContent) r1
            com.oplus.anim.model.content.ShapeTrimPath$Type r2 = r1.getType()
            com.oplus.anim.model.content.ShapeTrimPath$Type r3 = com.oplus.anim.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r2 != r3) goto L2a
            com.oplus.anim.animation.content.CompoundTrimPathContent r0 = r4.trimPaths
            java.util.List r0 = r0.contents
            r0.add(r1)
            r1.addListener(r4)
            goto L36
        L2a:
            boolean r1 = r0 instanceof com.oplus.anim.animation.content.RoundedCornersContent
            if (r1 == 0) goto L36
            com.oplus.anim.animation.content.RoundedCornersContent r0 = (com.oplus.anim.animation.content.RoundedCornersContent) r0
            com.oplus.anim.animation.keyframe.BaseKeyframeAnimation r0 = r0.getRoundedCorners()
            r4.roundedCornersAnimation = r0
        L36:
            int r6 = r6 + 1
            goto L1
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.animation.content.RectangleContent.setContents(java.util.List, java.util.List):void");
    }
}
