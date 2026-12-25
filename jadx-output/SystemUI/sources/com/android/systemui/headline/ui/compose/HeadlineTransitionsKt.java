package com.android.systemui.headline.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.util.MathHelpersKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.compose.animation.scene.ElementMatcherKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.TransitionDslKt;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModelKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HeadlineTransitionsKt {
    private static final SceneTransitions HeadlineTransitions = TransitionDslKt.transitions(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(0));

    public static final float access$headlineSwipeTransitionPreview$pillToDotLtrPreviewOffsetDelta(ElementKey elementKey, ElementKey elementKey2, SceneKey sceneKey, SceneKey sceneKey2, PropertyTransformationScope propertyTransformationScope) {
        IntSize intSizeMo4862targetSizeMVAzaBE = propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, sceneKey);
        intSizeMo4862targetSizeMVAzaBE.getClass();
        long j = intSizeMo4862targetSizeMVAzaBE.packedValue;
        IntSize intSizeMo4862targetSizeMVAzaBE2 = propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, sceneKey2);
        intSizeMo4862targetSizeMVAzaBE2.getClass();
        int i = ((int) (j & 4294967295L)) - ((int) (intSizeMo4862targetSizeMVAzaBE2.packedValue & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (headlineSwipeTransitionPreview$dotToPillPreviewTargetOffset(elementKey, elementKey2, sceneKey, sceneKey2, propertyTransformationScope) >> 32));
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey, sceneKey2);
        offsetMo4860targetOffsetGcwITfU.getClass();
        return (fIntBitsToFloat - Float.intBitsToFloat((int) (offsetMo4860targetOffsetGcwITfU.packedValue >> 32))) + i;
    }

    public static final ElementMatcher appearingDot(TransitionBuilder transitionBuilder) {
        return ElementMatcherKt.and(ElementKey.Companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(3)), ElementMatcherKt.inContent(transitionBuilder.getTransition().getToContent()));
    }

    public static final ElementMatcher disappearingDot(TransitionBuilder transitionBuilder) {
        return ElementMatcherKt.and(ElementKey.Companion.withIdentity(new HeadlineTransitionsKt$$ExternalSyntheticLambda0(2)), ElementMatcherKt.inContent(transitionBuilder.getTransition().getFromContent()));
    }

    public static final ElementKey dotToPill(TransitionBuilder transitionBuilder) {
        return m5791toPillElementKey83vuf1w(HeadlineViewModelKt.toHeadlineItemKey((SceneKey) transitionBuilder.getTransition().getToContent()));
    }

    public static final SceneTransitions getHeadlineTransitions() {
        return HeadlineTransitions;
    }

    public static final long headlineSwipeTransitionPreview$dotToPillPreviewTargetOffset(ElementKey elementKey, ElementKey elementKey2, SceneKey sceneKey, SceneKey sceneKey2, PropertyTransformationScope propertyTransformationScope) {
        IntSize intSizeMo4862targetSizeMVAzaBE = propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, sceneKey);
        intSizeMo4862targetSizeMVAzaBE.getClass();
        long j = intSizeMo4862targetSizeMVAzaBE.packedValue;
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, sceneKey2);
        offsetMo4860targetOffsetGcwITfU.getClass();
        long j2 = offsetMo4860targetOffsetGcwITfU.packedValue;
        IntSize intSizeMo4862targetSizeMVAzaBE2 = propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey2, sceneKey2);
        intSizeMo4862targetSizeMVAzaBE2.getClass();
        long j3 = intSizeMo4862targetSizeMVAzaBE2.packedValue;
        if (headlineSwipeTransitionPreview$isSwipingLeftToRight(propertyTransformationScope, elementKey, sceneKey2, elementKey2)) {
            return j2;
        }
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32))) - ((int) (j & 4294967295L));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2));
    }

    public static final boolean headlineSwipeTransitionPreview$isSwipingLeftToRight(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, SceneKey sceneKey, ElementKey elementKey2) {
        Offset offsetMo4860targetOffsetGcwITfU = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey, sceneKey);
        offsetMo4860targetOffsetGcwITfU.getClass();
        long j = offsetMo4860targetOffsetGcwITfU.packedValue;
        Offset offsetMo4860targetOffsetGcwITfU2 = propertyTransformationScope.mo4860targetOffsetGcwITfU(elementKey2, sceneKey);
        offsetMo4860targetOffsetGcwITfU2.getClass();
        return Float.intBitsToFloat((int) (j >> 32)) < Float.intBitsToFloat((int) (offsetMo4860targetOffsetGcwITfU2.packedValue >> 32));
    }

    public static final void interpolatePillSizeAndOffset(TransitionBuilder transitionBuilder, ElementKey elementKey) {
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.element = IntSize.Companion.m4577getZeroYbymL2g();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$lastSize = ref$LongRef;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementKey, anonymousClass1);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.$lastSize = ref$LongRef;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementKey, anonymousClass12);
    }

    public static final boolean isGoneTransition(TransitionState.Transition transition) {
        ContentKey fromContent = transition.getFromContent();
        HeadlineViewModel.Companion companion = HeadlineViewModel.Companion;
        return Intrinsics.areEqual(fromContent, companion.getGoneScene()) || Intrinsics.areEqual(transition.getToContent(), companion.getGoneScene());
    }

    public static final ElementKey pillToDot(TransitionBuilder transitionBuilder) {
        return m5791toPillElementKey83vuf1w(HeadlineViewModelKt.toHeadlineItemKey((SceneKey) transitionBuilder.getTransition().getFromContent()));
    }

    /* renamed from: toEndContentElementKey-83vuf1w, reason: not valid java name */
    public static final ElementKey m5790toEndContentElementKey83vuf1w(Object obj) {
        return new ElementKey(obj + "_end", new EndContentElementIdentity(obj), null, false, 12, null);
    }

    /* renamed from: toPillElementKey-83vuf1w, reason: not valid java name */
    public static final ElementKey m5791toPillElementKey83vuf1w(Object obj) {
        return new ElementKey(obj + "_pill", new SharedPillElementIdentity(obj), SharedPillElementContentPicker.INSTANCE, false, 8, null);
    }

    /* renamed from: toStartContentElementKey-83vuf1w, reason: not valid java name */
    public static final ElementKey m5792toStartContentElementKey83vuf1w(Object obj) {
        return new ElementKey(obj + "_start", new StartContentElementIdentity(obj), null, false, 12, null);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$interpolatePillSizeAndOffset$1, reason: invalid class name */
    public final class AnonymousClass1 implements Transformation.Factory {
        public /* synthetic */ Ref$LongRef $lastSize;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            switch (this.$r8$classId) {
                case 0:
                    Ref$LongRef ref$LongRef = this.$lastSize;
                    C01941 c01941 = new C01941();
                    c01941.$lastSize = ref$LongRef;
                    c01941.property = PropertyTransformation.Property.Size.INSTANCE;
                    VarHandle.storeStoreFence();
                    return c01941;
                default:
                    Ref$LongRef ref$LongRef2 = this.$lastSize;
                    HeadlineTransitionsKt$interpolatePillSizeAndOffset$2$1 headlineTransitionsKt$interpolatePillSizeAndOffset$2$1 = new HeadlineTransitionsKt$interpolatePillSizeAndOffset$2$1();
                    headlineTransitionsKt$interpolatePillSizeAndOffset$2$1.$lastSize = ref$LongRef2;
                    headlineTransitionsKt$interpolatePillSizeAndOffset$2$1.property = PropertyTransformation.Property.Offset.INSTANCE;
                    VarHandle.storeStoreFence();
                    return headlineTransitionsKt$interpolatePillSizeAndOffset$2$1;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.headline.ui.compose.HeadlineTransitionsKt$interpolatePillSizeAndOffset$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01941 implements CustomSharedPropertyTransformation {
            public /* synthetic */ Ref$LongRef $lastSize;
            public PropertyTransformation.Property.Size property;

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation
            public final Object transform(PropertyTransformationScope propertyTransformationScope, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope, Object obj, Object obj2) {
                long jLerp = (MathHelpersKt.lerp(transition.getProgress(), (int) (((IntSize) obj).packedValue >> 32), (int) (((IntSize) obj2).packedValue >> 32)) << 32) | (Math.min(r6, Math.max((int) (r4 & 4294967295L), (int) (r7 & 4294967295L))) & 4294967295L);
                this.$lastSize.element = jLerp;
                return IntSize.m4573boximpl(jLerp);
            }

            @Override // com.android.compose.animation.scene.transformation.CustomSharedPropertyTransformation, com.android.compose.animation.scene.transformation.SharedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
            public PropertyTransformation.Property.Size getProperty() {
                return this.property;
            }
        }
    }
}
