package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScaleSize implements InterpolatedPropertyTransformation {
    public final float height;
    private final PropertyTransformation.Property.Size property = PropertyTransformation.Property.Size.INSTANCE;
    public final float width;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        public float height;
        public float width;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new ScaleSize(this.width, this.height);
        }
    }

    public ScaleSize(float f, float f2) {
        this.width = f;
        this.height = f2;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* synthetic */ Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return IntSize.m4573boximpl(m4931transformwcYXsJU(propertyTransformationScope, contentKey, elementKey, transition, ((IntSize) obj).packedValue));
    }

    /* renamed from: transform-wcYXsJU, reason: not valid java name */
    public long m4931transformwcYXsJU(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, long j) {
        return (MathKt.roundToInt(((int) (j >> 32)) * this.width) << 32) | (4294967295L & MathKt.roundToInt(((int) (j & 4294967295L)) * this.height));
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Size getProperty() {
        return this.property;
    }
}
