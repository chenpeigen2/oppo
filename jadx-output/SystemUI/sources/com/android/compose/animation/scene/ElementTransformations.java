package com.android.compose.animation.scene;

import com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation;
import com.android.compose.animation.scene.transformation.SharedElementTransformation;
import com.android.compose.animation.scene.transformation.TransformationWithRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ElementTransformations {
    private final TransformationWithRange alpha;
    private final TransformationWithRange offset;
    private final TransformationWithRange scale;
    private final SharedElementTransformation shared;
    private final SharedElementPropertyTransformation sharedAlpha;
    private final SharedElementPropertyTransformation sharedDrawScale;
    private final SharedElementPropertyTransformation sharedOffset;
    private final SharedElementPropertyTransformation sharedSize;
    private final TransformationWithRange size;

    public ElementTransformations(SharedElementTransformation sharedElementTransformation, TransformationWithRange transformationWithRange, TransformationWithRange transformationWithRange2, TransformationWithRange transformationWithRange3, TransformationWithRange transformationWithRange4, SharedElementPropertyTransformation sharedElementPropertyTransformation, SharedElementPropertyTransformation sharedElementPropertyTransformation2, SharedElementPropertyTransformation sharedElementPropertyTransformation3, SharedElementPropertyTransformation sharedElementPropertyTransformation4) {
        this.shared = sharedElementTransformation;
        this.offset = transformationWithRange;
        this.size = transformationWithRange2;
        this.scale = transformationWithRange3;
        this.alpha = transformationWithRange4;
        this.sharedOffset = sharedElementPropertyTransformation;
        this.sharedSize = sharedElementPropertyTransformation2;
        this.sharedDrawScale = sharedElementPropertyTransformation3;
        this.sharedAlpha = sharedElementPropertyTransformation4;
    }

    public final TransformationWithRange getAlpha() {
        return this.alpha;
    }

    public final TransformationWithRange getOffset() {
        return this.offset;
    }

    public final TransformationWithRange getScale() {
        return this.scale;
    }

    public final SharedElementTransformation getShared() {
        return this.shared;
    }

    public final SharedElementPropertyTransformation getSharedAlpha() {
        return this.sharedAlpha;
    }

    public final SharedElementPropertyTransformation getSharedDrawScale() {
        return this.sharedDrawScale;
    }

    public final SharedElementPropertyTransformation getSharedOffset() {
        return this.sharedOffset;
    }

    public final SharedElementPropertyTransformation getSharedSize() {
        return this.sharedSize;
    }

    public final TransformationWithRange getSize() {
        return this.size;
    }
}
