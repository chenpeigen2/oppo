package com.android.compose.animation.scene.transformation;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.Scale;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawScale implements InterpolatedPropertyTransformation {
    public final long pivot;
    private final PropertyTransformation.Property.Scale property = PropertyTransformation.Property.Scale.INSTANCE;
    public final float scaleX;
    public final float scaleY;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        public long pivot;
        public float scaleX;
        public float scaleY;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new DrawScale(this.scaleX, this.scaleY, this.pivot);
        }
    }

    public DrawScale(float f, float f2, long j) {
        this.scaleX = f;
        this.scaleY = f2;
        this.pivot = j;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public Scale transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Scale scale) {
        return new Scale(this.scaleX, this.scaleY, this.pivot);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Scale getProperty() {
        return this.property;
    }
}
