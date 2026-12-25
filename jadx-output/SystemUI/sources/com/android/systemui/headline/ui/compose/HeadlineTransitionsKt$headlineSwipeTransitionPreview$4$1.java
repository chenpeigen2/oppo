package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineSwipeTransitionPreview$4$1 implements InterpolatedSharedPropertyTransformation {
    public /* synthetic */ ElementKey $dotToPill;
    public /* synthetic */ SceneKey $fromContent;
    public /* synthetic */ ElementKey $pillToDot;
    public /* synthetic */ SceneKey $toContent;
    public PropertyTransformation.Property.Offset property;

    @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation
    public final Object targetPreviewValue(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, Object obj, Object obj2) {
        long j = ((Offset) obj).packedValue;
        long j2 = ((Offset) obj2).packedValue;
        ElementKey elementKey2 = this.$pillToDot;
        SceneKey sceneKey = this.$fromContent;
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, sceneKey);
        offsetMo4860targetOffsetGcwITfU.getClass();
        long jM2829copydBAh8RU$default = offsetMo4860targetOffsetGcwITfU.packedValue;
        ElementKey elementKey3 = this.$dotToPill;
        if (HeadlineTransitionsKt.headlineSwipeTransitionPreview$isSwipingLeftToRight(propertyTransformationScope, elementKey3, sceneKey, elementKey2)) {
            jM2829copydBAh8RU$default = Offset.m2829copydBAh8RU$default(2, HeadlineTransitionsKt.access$headlineSwipeTransitionPreview$pillToDotLtrPreviewOffsetDelta(elementKey3, elementKey2, this.$toContent, sceneKey, propertyTransformationScope) + Float.intBitsToFloat((int) (jM2829copydBAh8RU$default >> 32)), 0.0f, jM2829copydBAh8RU$default);
        }
        return Offset.m2828boximpl(jM2829copydBAh8RU$default);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
