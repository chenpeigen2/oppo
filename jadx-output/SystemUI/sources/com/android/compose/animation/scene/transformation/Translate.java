package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Translate implements InterpolatedPropertyTransformation {
    private final PropertyTransformation.Property.Offset property = PropertyTransformation.Property.Offset.INSTANCE;
    public final float x;
    public final float y;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        public float x;
        public float y;

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new Translate(this.x, this.y);
        }
    }

    public Translate(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* synthetic */ Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return Offset.m2828boximpl(m4932transformahi2Abc(propertyTransformationScope, contentKey, elementKey, transition, ((Offset) obj).packedValue));
    }

    /* renamed from: transform-ahi2Abc, reason: not valid java name */
    public long m4932transformahi2Abc(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, long j) {
        float density = (propertyTransformationScope.getDensity() * this.x) + Float.intBitsToFloat((int) (j >> 32));
        float density2 = (propertyTransformationScope.getDensity() * this.y) + Float.intBitsToFloat((int) (j & 4294967295L));
        return (Float.floatToRawIntBits(density2) & 4294967295L) | (Float.floatToRawIntBits(density) << 32);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
