package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$interpolatePillSizeAndOffset$2$1 implements CustomSharedPropertyTransformation {
    public /* synthetic */ Ref$LongRef $lastSize;
    public PropertyTransformation.Property.Offset property;

    @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation
    public final Object transform(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope, Object obj, Object obj2) {
        long j = ((Offset) obj).packedValue;
        long j2 = ((Offset) obj2).packedValue;
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey, transition.getFromContent());
        offsetMo4860targetOffsetGcwITfU.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (offsetMo4860targetOffsetGcwITfU.packedValue & 4294967295L));
        propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, transition.getFromContent()).getClass();
        float fLerp = MathHelpersKt.lerp(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 >> 32)), transition.getProgress());
        float f = (fIntBitsToFloat + (((int) (r7.packedValue & 4294967295L)) / 2)) - (((int) (this.$lastSize.element & 4294967295L)) / 2.0f);
        return Offset.m2828boximpl((Float.floatToRawIntBits(fLerp) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
    }

    @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
