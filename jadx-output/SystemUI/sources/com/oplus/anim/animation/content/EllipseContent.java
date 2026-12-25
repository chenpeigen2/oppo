package com.oplus.anim.animation.content;

import android.graphics.Path;
import android.graphics.PointF;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.EffectiveAnimationProperty;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.PointKeyframeAnimation;
import com.oplus.anim.model.KeyPath;
import com.oplus.anim.model.content.CircleShape;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.utils.MiscUtils;
import com.oplus.anim.value.EffectiveValueCallback;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EllipseContent implements PathContent, BaseKeyframeAnimation.AnimationListener, KeyPathElementContent {
    public CircleShape circleShape;
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean isPathValid;
    public String name;
    public Path path;
    public BaseKeyframeAnimation positionAnimation;
    public PointKeyframeAnimation sizeAnimation;
    public CompoundTrimPathContent trimPaths;

    @Override // com.oplus.anim.model.KeyPathElement
    public final void addValueCallback(EffectiveValueCallback effectiveValueCallback, Object obj) {
        if (obj == EffectiveAnimationProperty.ELLIPSE_SIZE) {
            this.sizeAnimation.setValueCallback(effectiveValueCallback);
        } else if (obj == EffectiveAnimationProperty.POSITION) {
            this.positionAnimation.setValueCallback(effectiveValueCallback);
        }
    }

    @Override // com.oplus.anim.animation.content.PathContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
        CircleShape circleShape = this.circleShape;
        boolean z = this.isPathValid;
        Path path = this.path;
        if (z) {
            return path;
        }
        path.reset();
        if (circleShape.hidden) {
            this.isPathValid = true;
            return this.path;
        }
        PointF pointF = (PointF) this.sizeAnimation.getValue();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.path.reset();
        boolean z2 = circleShape.isReversed;
        Path path2 = this.path;
        if (z2) {
            float f5 = -f2;
            path2.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.path.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path2.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.positionAnimation.getValue();
        this.path.offset(pointF2.x, pointF2.y);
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

    @Override // com.oplus.anim.animation.content.Content
    public final void setContents(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            Content content = (Content) arrayList.get(i);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent = (TrimPathContent) content;
                if (trimPathContent.getType() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.trimPaths.contents.add(trimPathContent);
                    trimPathContent.addListener(this);
                }
            }
            i++;
        }
    }
}
