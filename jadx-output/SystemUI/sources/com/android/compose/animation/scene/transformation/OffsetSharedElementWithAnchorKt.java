package com.android.compose.animation.scene.transformation;

import androidx.compose.ui.geometry.Offset;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.Transformation;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OffsetSharedElementWithAnchorKt {
    private static final String TAG = "OffsetSharedElementWithAnchor";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.transformation.OffsetSharedElementWithAnchorKt$offsetSharedElementWithAnchor$1, reason: invalid class name */
    public final class AnonymousClass1 implements Transformation.Factory {
        public /* synthetic */ ElementKey $anchor;
        public /* synthetic */ Function5 $offset;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.animation.scene.transformation.OffsetSharedElementWithAnchorKt$offsetSharedElementWithAnchor$1$1, reason: invalid class name and collision with other inner class name */
        public final class C00591 implements CustomSharedPropertyTransformation {
            public /* synthetic */ ElementKey $anchor;
            public /* synthetic */ Function5 $offset;
            public PropertyTransformation.Property.Offset property;

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
            public PropertyTransformation.Property getProperty() {
                return this.property;
            }

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation
            public final Object transform(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope, Object obj, Object obj2) {
                long j = ((Offset) obj).packedValue;
                long j2 = ((Offset) obj2).packedValue;
                ElementKey elementKey2 = this.$anchor;
                Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, transition.getFromContent());
                if (offsetMo4860targetOffsetGcwITfU != null) {
                    long j3 = offsetMo4860targetOffsetGcwITfU.packedValue;
                    Offset offsetMo4860targetOffsetGcwITfU2 = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, transition.getToContent());
                    if (offsetMo4860targetOffsetGcwITfU2 != null) {
                        j = ((Offset) this.$offset.invoke(propertyTransformationScope, Offset.m2828boximpl(j), Offset.m2828boximpl(j2), Offset.m2828boximpl(j3), Offset.m2828boximpl(offsetMo4860targetOffsetGcwITfU2.packedValue))).packedValue;
                    } else {
                        ConstraintSet$$ExternalSyntheticOutline0.m("Anchor ", elementKey2.getDebugName(), " is missing from the target content.", OffsetSharedElementWithAnchorKt.TAG);
                        j = j2;
                    }
                } else {
                    ConstraintSet$$ExternalSyntheticOutline0.m("Anchor ", elementKey2.getDebugName(), " is missing from the starting content.", OffsetSharedElementWithAnchorKt.TAG);
                }
                return Offset.m2828boximpl(j);
            }
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            ElementKey elementKey = this.$anchor;
            Function5 function5 = this.$offset;
            C00591 c00591 = new C00591();
            c00591.$anchor = elementKey;
            c00591.$offset = function5;
            c00591.property = PropertyTransformation.Property.Offset.INSTANCE;
            VarHandle.storeStoreFence();
            return c00591;
        }
    }

    public static final void offsetSharedElementWithAnchor(TransitionBuilder transitionBuilder, ElementKey elementKey, ElementKey elementKey2, Function5 function5) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$anchor = elementKey2;
        anonymousClass1.$offset = function5;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementKey, anonymousClass1);
    }
}
