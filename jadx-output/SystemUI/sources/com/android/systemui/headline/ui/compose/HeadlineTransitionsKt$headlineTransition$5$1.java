package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineTransition$5$1 implements InterpolatedPropertyTransformation {
    public /* synthetic */ TransitionBuilder $this_headlineTransition;
    public PropertyTransformation.Property.Offset property;

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
    public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
        long j = ((Offset) obj).packedValue;
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(HeadlineTransitionsKt.pillToDot(this.$this_headlineTransition), transition.getToContent());
        offsetMo4860targetOffsetGcwITfU.getClass();
        return Offset.m2828boximpl(offsetMo4860targetOffsetGcwITfU.packedValue);
    }

    @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
    public PropertyTransformation.Property.Offset getProperty() {
        return this.property;
    }
}
