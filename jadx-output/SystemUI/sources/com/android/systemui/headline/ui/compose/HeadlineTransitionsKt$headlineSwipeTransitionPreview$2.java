package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineSwipeTransitionPreview$2 implements Transformation.Factory {
    public /* synthetic */ ElementKey $dotToPill;
    public /* synthetic */ SceneKey $fromContent;
    public /* synthetic */ ElementKey $pillToDot;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneKey $toContent;

    public /* synthetic */ HeadlineTransitionsKt$headlineSwipeTransitionPreview$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
    public final Transformation create() {
        switch (this.$r8$classId) {
            case 0:
                ElementKey elementKey = this.$dotToPill;
                SceneKey sceneKey = this.$toContent;
                ElementKey elementKey2 = this.$pillToDot;
                SceneKey sceneKey2 = this.$fromContent;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.$dotToPill = elementKey;
                anonymousClass1.$toContent = sceneKey;
                anonymousClass1.$pillToDot = elementKey2;
                anonymousClass1.$fromContent = sceneKey2;
                anonymousClass1.property = PropertyTransformation.Property.Offset.INSTANCE;
                VarHandle.storeStoreFence();
                return anonymousClass1;
            case 1:
                ElementKey elementKey3 = this.$dotToPill;
                SceneKey sceneKey3 = this.$toContent;
                ElementKey elementKey4 = this.$pillToDot;
                SceneKey sceneKey4 = this.$fromContent;
                HeadlineTransitionsKt$headlineSwipeTransitionPreview$3$1 headlineTransitionsKt$headlineSwipeTransitionPreview$3$1 = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$3$1();
                headlineTransitionsKt$headlineSwipeTransitionPreview$3$1.$dotToPill = elementKey3;
                headlineTransitionsKt$headlineSwipeTransitionPreview$3$1.$fromContent = sceneKey3;
                headlineTransitionsKt$headlineSwipeTransitionPreview$3$1.$pillToDot = elementKey4;
                headlineTransitionsKt$headlineSwipeTransitionPreview$3$1.$toContent = sceneKey4;
                headlineTransitionsKt$headlineSwipeTransitionPreview$3$1.property = PropertyTransformation.Property.Size.INSTANCE;
                VarHandle.storeStoreFence();
                return headlineTransitionsKt$headlineSwipeTransitionPreview$3$1;
            default:
                ElementKey elementKey5 = this.$dotToPill;
                SceneKey sceneKey5 = this.$toContent;
                ElementKey elementKey6 = this.$pillToDot;
                SceneKey sceneKey6 = this.$fromContent;
                HeadlineTransitionsKt$headlineSwipeTransitionPreview$4$1 headlineTransitionsKt$headlineSwipeTransitionPreview$4$1 = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$4$1();
                headlineTransitionsKt$headlineSwipeTransitionPreview$4$1.$pillToDot = elementKey5;
                headlineTransitionsKt$headlineSwipeTransitionPreview$4$1.$fromContent = sceneKey5;
                headlineTransitionsKt$headlineSwipeTransitionPreview$4$1.$dotToPill = elementKey6;
                headlineTransitionsKt$headlineSwipeTransitionPreview$4$1.$toContent = sceneKey6;
                headlineTransitionsKt$headlineSwipeTransitionPreview$4$1.property = PropertyTransformation.Property.Offset.INSTANCE;
                VarHandle.storeStoreFence();
                return headlineTransitionsKt$headlineSwipeTransitionPreview$4$1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$headlineSwipeTransitionPreview$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements InterpolatedSharedPropertyTransformation {
        public /* synthetic */ ElementKey $dotToPill;
        public /* synthetic */ SceneKey $fromContent;
        public /* synthetic */ ElementKey $pillToDot;
        public /* synthetic */ SceneKey $toContent;
        public PropertyTransformation.Property.Offset property;

        @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation
        public final Object targetPreviewValue(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, Object obj, Object obj2) {
            long j = ((Offset) obj).packedValue;
            long j2 = ((Offset) obj2).packedValue;
            return Offset.m2828boximpl(HeadlineTransitionsKt.headlineSwipeTransitionPreview$dotToPillPreviewTargetOffset(this.$dotToPill, this.$pillToDot, this.$toContent, this.$fromContent, propertyTransformationScope));
        }

        @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
        public PropertyTransformation.Property.Offset getProperty() {
            return this.property;
        }
    }
}
