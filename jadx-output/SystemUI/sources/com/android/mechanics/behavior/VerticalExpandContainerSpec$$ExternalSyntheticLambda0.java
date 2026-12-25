package com.android.mechanics.behavior;

import androidx.compose.ui.unit.Density;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.mechanics.spec.builder.DirectionalBuilderScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class VerticalExpandContainerSpec$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Density f$0;
    public /* synthetic */ VerticalExpandContainerSpec f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DirectionalBuilderScope.m5227fixedValueyRiQpYE$default((DirectionalBuilderScope) obj, this.f$0.mo239toPx0680j_4(this.f$1.visibleHeight), 1.0f, null, 124);
            case 1:
                VerticalExpandContainerSpec verticalExpandContainerSpec = this.f$1;
                Density density = this.f$0;
                DirectionalBuilderScope directionalBuilderScope = (DirectionalBuilderScope) obj;
                VerticalExpandContainerSpec.Companion.Breakpoints breakpoints = VerticalExpandContainerSpec.Companion.Breakpoints.INSTANCE;
                DirectionalBuilderScope.m5229fractionalInputFromCurrentAc4XoU$default(directionalBuilderScope, 0.0f, verticalExpandContainerSpec.preDetachRatio, 0.0f, breakpoints.getAttach(), null, 188);
                return DirectionalBuilderScope.m5230identityyRiQpYE$default(directionalBuilderScope, density.mo239toPx0680j_4(verticalExpandContainerSpec.detachHeight), verticalExpandContainerSpec.detachSpring, breakpoints.getDetach(), null, 86);
            default:
                Density density2 = this.f$0;
                VerticalExpandContainerSpec verticalExpandContainerSpec2 = this.f$1;
                return DirectionalBuilderScope.m5230identityyRiQpYE$default((DirectionalBuilderScope) obj, density2.mo239toPx0680j_4(verticalExpandContainerSpec2.attachHeight), verticalExpandContainerSpec2.attachSpring, VerticalExpandContainerSpec.Companion.Breakpoints.INSTANCE.getDetach(), null, 86);
        }
    }
}
