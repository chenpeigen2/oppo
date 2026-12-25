package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ToQuickSettingsTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
        propertyTransformationBuilder.fade(shadeHeader$Elements.getExpandedContent());
        propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
        propertyTransformationBuilder.fade(shadeHeader$Elements.getShadeCarrierGroup());
        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getBrightnessSlider());
        return Unit.INSTANCE;
    }
}
