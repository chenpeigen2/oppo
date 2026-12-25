package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineSwipeTransitionPreview$3$1 implements InterpolatedSharedPropertyTransformation {
    public /* synthetic */ ElementKey $dotToPill;
    public /* synthetic */ SceneKey $fromContent;
    public /* synthetic */ ElementKey $pillToDot;
    public /* synthetic */ SceneKey $toContent;
    public PropertyTransformation.Property.Size property;

    @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation
    public final Object targetPreviewValue(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, Object obj, Object obj2) {
        int i;
        int iAbs;
        long j = ((IntSize) obj).packedValue;
        long j2 = ((IntSize) obj2).packedValue;
        SceneKey sceneKey = this.$toContent;
        ElementKey elementKey2 = this.$dotToPill;
        SceneKey sceneKey2 = this.$fromContent;
        ElementKey elementKey3 = this.$pillToDot;
        if (HeadlineTransitionsKt.headlineSwipeTransitionPreview$isSwipingLeftToRight(propertyTransformationScope, elementKey2, sceneKey2, elementKey3)) {
            i = (int) (j >> 32);
            iAbs = MathKt.roundToInt(HeadlineTransitionsKt.access$headlineSwipeTransitionPreview$pillToDotLtrPreviewOffsetDelta(elementKey2, elementKey3, sceneKey, sceneKey2, propertyTransformationScope));
        } else {
            i = (int) (j >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (HeadlineTransitionsKt.headlineSwipeTransitionPreview$dotToPillPreviewTargetOffset(elementKey2, elementKey3, sceneKey, sceneKey2, propertyTransformationScope) >> 32));
            Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, sceneKey2);
            offsetMo4860targetOffsetGcwITfU.getClass();
            iAbs = Math.abs(MathKt.roundToInt(fIntBitsToFloat - Float.intBitsToFloat((int) (offsetMo4860targetOffsetGcwITfU.packedValue >> 32))));
        }
        return IntSize.m4573boximpl((4294967295L & ((int) (j & 4294967295L))) | ((i - iAbs) << 32));
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Size getProperty() {
        return this.property;
    }
}
