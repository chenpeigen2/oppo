package com.android.compose.animation.scene.reveal;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.transformation.PropertyTransformationScope;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VerticalExpandContainerSpec f$0;

    public /* synthetic */ ContainerRevealKt$verticalContainerReveal$2$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$0;
        PropertyTransformationScope propertyTransformationScope = (PropertyTransformationScope) obj;
        ContentKey contentKey = (ContentKey) obj2;
        ElementKey elementKey = (ElementKey) obj3;
        switch (i) {
            case 0:
                return verticalExpandContainerSpec.createHeightSpec(propertyTransformationScope.getMotionScheme(), propertyTransformationScope);
            case 1:
                if (propertyTransformationScope.mo4862targetSizeMVAzaBE(elementKey, contentKey) != null) {
                    return verticalExpandContainerSpec.createWidthSpec((int) (r3.packedValue >> 32), propertyTransformationScope.getMotionScheme(), propertyTransformationScope);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return null;
            default:
                return verticalExpandContainerSpec.createAlphaSpec(propertyTransformationScope.getMotionScheme(), propertyTransformationScope);
        }
    }
}
