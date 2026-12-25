package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromQuickSettingsToAlwaysOnDisplayTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
        propertyTransformationBuilder.fade(shadeHeader$Elements.getExpandedContent());
        propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
        propertyTransformationBuilder.fade(shadeHeader$Elements.getShadeCarrierGroup());
        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
        propertyTransformationBuilder.fade(quickSettings$Elements.getBrightnessSlider());
        propertyTransformationBuilder.fade(quickSettings$Elements.getQuickSettingsContent());
        propertyTransformationBuilder.fade(quickSettings$Elements.getFooterActions());
        propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getHeadsUpNotificationPlaceholder());
        propertyTransformationBuilder.fade(Shade$Elements.INSTANCE.getBackgroundScrim());
        return Unit.INSTANCE;
    }
}
