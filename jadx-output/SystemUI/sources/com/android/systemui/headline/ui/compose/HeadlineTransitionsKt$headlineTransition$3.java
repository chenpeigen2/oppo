package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineTransition$3 implements Transformation.Factory {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionBuilder $this_headlineTransition;

    public /* synthetic */ HeadlineTransitionsKt$headlineTransition$3(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
    public final Transformation create() {
        switch (this.$r8$classId) {
            case 0:
                TransitionBuilder transitionBuilder = this.$this_headlineTransition;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$this_headlineTransition = transitionBuilder;
                anonymousClass1.property = PropertyTransformation.Property.Offset.INSTANCE;
                VarHandle.storeStoreFence();
                return anonymousClass1;
            default:
                TransitionBuilder transitionBuilder2 = this.$this_headlineTransition;
                HeadlineTransitionsKt$headlineTransition$5$1 headlineTransitionsKt$headlineTransition$5$1 = new HeadlineTransitionsKt$headlineTransition$5$1();
                headlineTransitionsKt$headlineTransition$5$1.$this_headlineTransition = transitionBuilder2;
                headlineTransitionsKt$headlineTransition$5$1.property = PropertyTransformation.Property.Offset.INSTANCE;
                VarHandle.storeStoreFence();
                return headlineTransitionsKt$headlineTransition$5$1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$headlineTransition$3$1, reason: invalid class name */
    public final class AnonymousClass1 implements InterpolatedPropertyTransformation {
        public /* synthetic */ TransitionBuilder $this_headlineTransition;
        public PropertyTransformation.Property.Offset property;

        @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation
        public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, Object obj) {
            long j = ((Offset) obj).packedValue;
            Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(HeadlineTransitionsKt.dotToPill(this.$this_headlineTransition), transition.getFromContent());
            offsetMo4860targetOffsetGcwITfU.getClass();
            return Offset.m2828boximpl(offsetMo4860targetOffsetGcwITfU.packedValue);
        }

        @Override // com.android.compose.animation.scene.transformation.InterpolatedPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
        public PropertyTransformation.Property.Offset getProperty() {
            return this.property;
        }
    }
}
