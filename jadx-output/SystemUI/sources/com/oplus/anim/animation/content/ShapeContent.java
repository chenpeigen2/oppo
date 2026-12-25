package com.oplus.anim.animation.content;

import android.graphics.Path;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.animation.keyframe.BaseKeyframeAnimation;
import com.oplus.anim.animation.keyframe.ShapeKeyframeAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShapeContent implements PathContent, BaseKeyframeAnimation.AnimationListener {
    public EffectiveAnimationDrawable effectiveDrawable;
    public boolean hidden;
    public boolean isPathValid;
    public String name;
    public Path path;
    public ShapeKeyframeAnimation shapeAnimation;
    public CompoundTrimPathContent trimPaths;

    @Override // com.oplus.anim.animation.content.PathContent, com.oplus.anim.animation.content.Content, com.oplus.anim.animation.content.DrawingContent
    public String getName() {
        return this.name;
    }

    @Override // com.oplus.anim.animation.content.PathContent
    public Path getPath() {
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
        Path path2 = (Path) this.shapeAnimation.getValue();
        Path path3 = this.path;
        if (path2 == null) {
            return path3;
        }
        path3.set(path2);
        this.path.setFillType(Path.FillType.EVEN_ODD);
        this.trimPaths.apply(this.path);
        this.isPathValid = true;
        return this.path;
    }

    @Override // com.oplus.anim.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.isPathValid = false;
        this.effectiveDrawable.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @Override // com.oplus.anim.animation.content.Content
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setContents(java.util.List r6, java.util.List r7) {
        /*
            r5 = this;
            r7 = 0
            r0 = 0
        L2:
            r1 = r6
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r2 = r1.size()
            if (r0 >= r2) goto L3e
            java.lang.Object r1 = r1.get(r0)
            com.oplus.anim.animation.content.Content r1 = (com.oplus.anim.animation.content.Content) r1
            boolean r2 = r1 instanceof com.oplus.anim.animation.content.TrimPathContent
            if (r2 == 0) goto L2b
            r2 = r1
            com.oplus.anim.animation.content.TrimPathContent r2 = (com.oplus.anim.animation.content.TrimPathContent) r2
            com.oplus.anim.model.content.ShapeTrimPath$Type r3 = r2.getType()
            com.oplus.anim.model.content.ShapeTrimPath$Type r4 = com.oplus.anim.model.content.ShapeTrimPath.Type.SIMULTANEOUSLY
            if (r3 != r4) goto L2b
            com.oplus.anim.animation.content.CompoundTrimPathContent r1 = r5.trimPaths
            java.util.List r1 = r1.contents
            r1.add(r2)
            r2.addListener(r5)
            goto L3b
        L2b:
            boolean r2 = r1 instanceof com.oplus.anim.animation.content.ShapeModifierContent
            if (r2 == 0) goto L3b
            if (r7 != 0) goto L36
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L36:
            com.oplus.anim.animation.content.ShapeModifierContent r1 = (com.oplus.anim.animation.content.ShapeModifierContent) r1
            r7.add(r1)
        L3b:
            int r0 = r0 + 1
            goto L2
        L3e:
            com.oplus.anim.animation.keyframe.ShapeKeyframeAnimation r5 = r5.shapeAnimation
            r5.setShapeModifiers(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.animation.content.ShapeContent.setContents(java.util.List, java.util.List):void");
    }
}
