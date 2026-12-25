package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.mechanics.impl.Computations$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EdgeTranslate implements InterpolatedPropertyTransformation {
    private final Edge edge;
    private final PropertyTransformation.Property.Offset property = PropertyTransformation.Property.Offset.INSTANCE;
    public final boolean startsOutsideLayoutBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        private final Edge edge;
        public final boolean startsOutsideLayoutBounds;

        public Factory(Edge edge, boolean z) {
            this.edge = edge;
            this.startsOutsideLayoutBounds = z;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new EdgeTranslate(this.edge, this.startsOutsideLayoutBounds);
        }
    }

    public EdgeTranslate(Edge edge, boolean z) {
        this.edge = edge;
        this.startsOutsideLayoutBounds = z;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* synthetic */ Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return Offset.m2828boximpl(m4930transformahi2Abc(propertyTransformationScope, contentKey, elementKey, transition, ((Offset) obj).packedValue));
    }

    /* renamed from: transform-ahi2Abc, reason: not valid java name */
    public long m4930transformahi2Abc(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, long j) {
        IntSize intSizeMo4861targetSizeGG5KONw = propertyTransformationScope.mo4861targetSizeGG5KONw(contentKey);
        if (intSizeMo4861targetSizeGG5KONw == null) {
            Computations$$ExternalSyntheticBUOutline0.m("Content ", contentKey.getDebugName(), " does not have a target size");
            return 0L;
        }
        long j2 = intSizeMo4861targetSizeGG5KONw.packedValue;
        IntSize intSizeMo4862targetSizeMVAzaBE = propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, contentKey);
        if (intSizeMo4862targetSizeMVAzaBE == null) {
            return j;
        }
        long j3 = intSizeMo4862targetSizeMVAzaBE.packedValue;
        int iOrdinal = this.edge.resolve(propertyTransformationScope.getLayoutDirection()).ordinal();
        boolean z = this.startsOutsideLayoutBounds;
        if (iOrdinal == 0) {
            if (z) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
                return (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(-((int) (j3 >> 32))) << 32);
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        }
        if (iOrdinal == 1) {
            if (z) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j & 4294967295L));
                return (Float.floatToRawIntBits(fIntBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
            }
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
            return (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(((int) (j2 >> 32)) - ((int) (j3 >> 32))) << 32);
        }
        if (iOrdinal == 2) {
            if (!z) {
                return (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
            }
            float f = -((int) (j3 & 4294967295L));
            return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32);
        }
        if (iOrdinal != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        if (z) {
            return (Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32);
        }
        float f2 = ((int) (j2 & 4294967295L)) - ((int) (j3 & 4294967295L));
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
