package com.android.compose.animation.scene.transformation;

import android.util.Log;
import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredTranslate implements InterpolatedPropertyTransformation {
    private final ElementKey anchor;
    private final PropertyTransformation.Property.Offset property = PropertyTransformation.Property.Offset.INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements Transformation.Factory {
        private final ElementKey anchor;

        public Factory(ElementKey elementKey) {
            this.anchor = elementKey;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public Transformation create() {
            return new AnchoredTranslate(this.anchor);
        }
    }

    public AnchoredTranslate(ElementKey elementKey) {
        this.anchor = elementKey;
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final /* synthetic */ Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        return Offset.m2828boximpl(m4929transformahi2Abc(propertyTransformationScope, contentKey, elementKey, transition, ((Offset) obj).packedValue));
    }

    /* renamed from: transform-ahi2Abc, reason: not valid java name */
    public long m4929transformahi2Abc(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, long j) {
        long jFloatToRawIntBits;
        long j2;
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(this.anchor, transition.getFromContent());
        if (offsetMo4860targetOffsetGcwITfU == null) {
            Log.w("AnchoredTranslate", AnchoredTranslateKt.missingAnchorMessage("AnchoredTranslate", this.anchor, transition.getFromContent()));
            return j;
        }
        long j3 = offsetMo4860targetOffsetGcwITfU.packedValue;
        Offset offsetMo4860targetOffsetGcwITfU2 = propertyTransformationScope.mo4860targetOffsetGcwITfU(this.anchor, transition.getToContent());
        if (offsetMo4860targetOffsetGcwITfU2 == null) {
            Log.w("AnchoredTranslate", AnchoredTranslateKt.missingAnchorMessage("AnchoredTranslate", this.anchor, transition.getToContent()));
            return j;
        }
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(offsetMo4860targetOffsetGcwITfU2.packedValue, j3);
        if (Intrinsics.areEqual(contentKey, transition.getToContent())) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L));
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat2);
            j2 = jFloatToRawIntBits2 << 32;
        } else {
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32)) + Float.intBitsToFloat((int) (j >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM2834minusMKHz9U & 4294967295L)) + Float.intBitsToFloat((int) (j & 4294967295L));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat3);
            jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat4);
            j2 = jFloatToRawIntBits3 << 32;
        }
        return j2 | (jFloatToRawIntBits & 4294967295L);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
