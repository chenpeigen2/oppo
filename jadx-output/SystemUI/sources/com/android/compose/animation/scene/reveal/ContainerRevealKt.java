package com.android.compose.animation.scene.reveal;

import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.compose.animation.scene.mechanics.TransitionScopedMechanicsAdapter;
import com.android.compose.animation.scene.transformation.CustomPropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformation;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.compose.animation.scene.transformation.Transformation;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ContainerRevealKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.reveal.ContainerRevealKt$verticalContainerReveal$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserActionDistance {
        public /* synthetic */ ElementKey $container;

        /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[RETURN] */
        @Override // com.android.compose.animation.scene.UserActionDistance
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final float absoluteDistance(com.android.compose.animation.scene.UserActionDistanceScope r3, com.android.compose.animation.scene.ContentKey r4, com.android.compose.animation.scene.ContentKey r5, androidx.compose.foundation.gestures.Orientation r6) {
            /*
                r2 = this;
                com.android.compose.animation.scene.ElementKey r2 = r2.$container
                androidx.compose.ui.unit.IntSize r6 = r3.mo4862targetSizeMVAzaBE(r2, r4)
                androidx.compose.ui.unit.IntSize r3 = r3.mo4862targetSizeMVAzaBE(r2, r5)
                if (r6 == 0) goto L37
                if (r3 != 0) goto Lf
                goto L37
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r2 = r2.getDebugName()
                java.lang.String r4 = r4.getDebugName()
                java.lang.String r5 = r5.getDebugName()
                java.lang.String r6 = " is in both "
                java.lang.String r0 = " and "
                java.lang.String r1 = "verticalContainerReveal should not be used with shared elements, but "
                java.lang.StringBuilder r2 = androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1.m(r1, r2, r6, r4, r0)
                r2.append(r5)
                java.lang.String r2 = r2.toString()
                java.lang.String r2 = r2.toString()
                r3.<init>(r2)
                throw r3
            L37:
                r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
                if (r3 == 0) goto L47
                long r2 = r3.packedValue
            L40:
                long r2 = r2 & r4
                int r2 = (int) r2
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                goto L4d
            L47:
                if (r6 == 0) goto L4c
                long r2 = r6.packedValue
                goto L40
            L4c:
                r2 = 0
            L4d:
                if (r2 == 0) goto L55
                int r2 = r2.intValue()
                float r2 = (float) r2
                return r2
            L55:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.reveal.ContainerRevealKt.AnonymousClass1.absoluteDistance(com.android.compose.animation.scene.UserActionDistanceScope, com.android.compose.animation.scene.ContentKey, com.android.compose.animation.scene.ContentKey, androidx.compose.foundation.gestures.Orientation):float");
        }
    }

    public static final void verticalContainerReveal(TransitionBuilder transitionBuilder, ElementKey elementKey, VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics, boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$container = elementKey;
        VarHandle.storeStoreFence();
        transitionBuilder.setDistance(anonymousClass1);
        if (!z) {
            transitionBuilder.scaleSize(elementKey, 1.0f, 0.0f);
            return;
        }
        ContainerRevealKt$$ExternalSyntheticLambda0 containerRevealKt$$ExternalSyntheticLambda0 = new ContainerRevealKt$$ExternalSyntheticLambda0();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$heightInput = containerRevealKt$$ExternalSyntheticLambda0;
        anonymousClass2.$motionSpec = verticalExpandContainerSpec;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementKey, anonymousClass2);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$heightInput = containerRevealKt$$ExternalSyntheticLambda0;
        anonymousClass22.$motionSpec = verticalExpandContainerSpec;
        VarHandle.storeStoreFence();
        transitionBuilder.transformation(elementKey, anonymousClass22);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.reveal.ContainerRevealKt$verticalContainerReveal$2, reason: invalid class name */
    public final class AnonymousClass2 implements Transformation.Factory {
        public /* synthetic */ ContainerRevealKt$$ExternalSyntheticLambda0 $heightInput;
        public /* synthetic */ VerticalExpandContainerSpec $motionSpec;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.compose.animation.scene.transformation.Transformation.Factory
        public final Transformation create() {
            switch (this.$r8$classId) {
                case 0:
                    ContainerRevealKt$$ExternalSyntheticLambda0 containerRevealKt$$ExternalSyntheticLambda0 = this.$heightInput;
                    VerticalExpandContainerSpec verticalExpandContainerSpec = this.$motionSpec;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.property = PropertyTransformation.Property.Size.INSTANCE;
                    ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0 containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0 = new ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0(0);
                    containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0.f$0 = verticalExpandContainerSpec;
                    VarHandle.storeStoreFence();
                    anonymousClass1.heightValue = new TransitionScopedMechanicsAdapter(containerRevealKt$$ExternalSyntheticLambda0, 1.0f, "verticalContainerReveal::height", containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0);
                    ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0 containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda02 = new ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0(1);
                    containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda02.f$0 = verticalExpandContainerSpec;
                    VarHandle.storeStoreFence();
                    anonymousClass1.widthValue = new TransitionScopedMechanicsAdapter(containerRevealKt$$ExternalSyntheticLambda0, 1.0f, "verticalContainerReveal::width", containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda02);
                    VarHandle.storeStoreFence();
                    return anonymousClass1;
                default:
                    ContainerRevealKt$$ExternalSyntheticLambda0 containerRevealKt$$ExternalSyntheticLambda02 = this.$heightInput;
                    VerticalExpandContainerSpec verticalExpandContainerSpec2 = this.$motionSpec;
                    ContainerRevealKt$verticalContainerReveal$3$1 containerRevealKt$verticalContainerReveal$3$1 = new ContainerRevealKt$verticalContainerReveal$3$1();
                    containerRevealKt$verticalContainerReveal$3$1.property = PropertyTransformation.Property.Alpha.INSTANCE;
                    ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0 containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda03 = new ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0(2);
                    containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda03.f$0 = verticalExpandContainerSpec2;
                    VarHandle.storeStoreFence();
                    containerRevealKt$verticalContainerReveal$3$1.alphaValue = new TransitionScopedMechanicsAdapter(containerRevealKt$$ExternalSyntheticLambda02, 0.01f, "verticalContainerReveal::alpha", containerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda03);
                    VarHandle.storeStoreFence();
                    return containerRevealKt$verticalContainerReveal$3$1;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.compose.animation.scene.reveal.ContainerRevealKt$verticalContainerReveal$2$1, reason: invalid class name */
        public final class AnonymousClass1 implements CustomPropertyTransformation {
            public TransitionScopedMechanicsAdapter heightValue;
            public PropertyTransformation.Property.Size property;
            public TransitionScopedMechanicsAdapter widthValue;

            public final TransitionScopedMechanicsAdapter getHeightValue() {
                return this.heightValue;
            }

            public final TransitionScopedMechanicsAdapter getWidthValue() {
                return this.widthValue;
            }

            @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation
            public final Object transform(PropertyTransformationScope propertyTransformationScope, ContentKey contentKey, ElementKey elementKey, TransitionState.Transition transition, CoroutineScope coroutineScope) {
                float fUpdate = this.heightValue.update(propertyTransformationScope, contentKey, elementKey, transition, coroutineScope);
                return IntSize.m4573boximpl((((int) fUpdate) & 4294967295L) | (((int) this.widthValue.update(propertyTransformationScope, contentKey, elementKey, transition, coroutineScope)) << 32));
            }

            @Override // com.android.compose.animation.scene.transformation.CustomPropertyTransformation, com.android.compose.animation.scene.transformation.TransformedElementPropertyTransformation, com.android.compose.animation.scene.transformation.PropertyTransformation
            public PropertyTransformation.Property.Size getProperty() {
                return this.property;
            }
        }
    }
}
