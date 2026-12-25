package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineSwipeTransitionAfterRelease$1 implements Transformation.Factory {
    public /* synthetic */ ElementKey $dotToPill;
    public /* synthetic */ SceneKey $fromContent;

    @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
    public final Transformation create() {
        ElementKey elementKey = this.$dotToPill;
        SceneKey sceneKey = this.$fromContent;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$dotToPill = elementKey;
        anonymousClass1.$fromContent = sceneKey;
        anonymousClass1.property = PropertyTransformation.Property.Offset.INSTANCE;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$headlineSwipeTransitionAfterRelease$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements InterpolatedPropertyTransformation {
        public /* synthetic */ ElementKey $dotToPill;
        public /* synthetic */ SceneKey $fromContent;
        public PropertyTransformation.Property.Offset property;

        @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
        public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
            long j = ((Offset) obj).packedValue;
            Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(this.$dotToPill, this.$fromContent);
            offsetMo4860targetOffsetGcwITfU.getClass();
            return Offset.m2828boximpl(offsetMo4860targetOffsetGcwITfU.packedValue);
        }

        @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
        public PropertyTransformation.Property.Offset getProperty() {
            return this.property;
        }
    }
}
