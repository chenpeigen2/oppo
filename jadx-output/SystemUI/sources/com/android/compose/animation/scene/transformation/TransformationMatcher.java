package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.transformation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformationMatcher {
    private final Transformation.Factory factory;
    private final ElementMatcher matcher;
    private final TransformationRange range;

    public TransformationMatcher(ElementMatcher elementMatcher, Transformation.Factory factory, TransformationRange transformationRange) {
        this.matcher = elementMatcher;
        this.factory = factory;
        this.range = transformationRange;
    }

    public final Transformation.Factory getFactory() {
        return this.factory;
    }

    public final ElementMatcher getMatcher() {
        return this.matcher;
    }

    public final TransformationRange getRange() {
        return this.range;
    }
}
