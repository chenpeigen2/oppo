package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.geometry.Offset;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.bouncer.ui.composable.Bouncer$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromBouncerTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                propertyTransformationBuilder.fade(Bouncer$Elements.INSTANCE.getContent());
                break;
            case 1:
                propertyTransformationBuilder.fade(Bouncer$Elements.INSTANCE.getBackground());
                break;
            default:
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(Bouncer$Elements.INSTANCE.getContent(), 0.8f, 0.8f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
        }
        return Unit.INSTANCE;
    }
}
