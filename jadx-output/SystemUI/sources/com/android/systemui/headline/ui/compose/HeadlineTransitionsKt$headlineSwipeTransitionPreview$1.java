package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class HeadlineTransitionsKt$headlineSwipeTransitionPreview$1 implements Transformation.Factory {
    public static final HeadlineTransitionsKt$headlineSwipeTransitionPreview$1 INSTANCE = new HeadlineTransitionsKt$headlineSwipeTransitionPreview$1();

    @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
    public final Transformation create() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.property = PropertyTransformation.Property.Size.INSTANCE;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$headlineSwipeTransitionPreview$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements InterpolatedSharedPropertyTransformation {
        public PropertyTransformation.Property.Size property;

        @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation
        public final Object targetPreviewValue(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, Object obj, Object obj2) {
            long j = ((IntSize) obj).packedValue;
            long j2 = (int) (((IntSize) obj2).packedValue & 4294967295L);
            return IntSize.m4573boximpl((j2 & 4294967295L) | (j2 << 32));
        }

        @Override // com.android.compose.animation.scene.transformation.InterpolatedSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
        public PropertyTransformation.Property.Size getProperty() {
            return this.property;
        }
    }
}
