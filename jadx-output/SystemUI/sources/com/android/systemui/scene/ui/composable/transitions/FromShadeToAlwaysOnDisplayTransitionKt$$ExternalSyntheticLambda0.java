package com.android.systemui.scene.ui.composable.transitions;

import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromShadeToAlwaysOnDisplayTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        Shade$Elements shade$Elements = Shade$Elements.INSTANCE;
        propertyTransformationBuilder.fade(shade$Elements.getShadeHeader());
        propertyTransformationBuilder.fade(shade$Elements.getBackgroundScrim());
        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
        propertyTransformationBuilder.fade(notifications$Elements.getStackPlaceholder());
        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
        propertyTransformationBuilder.fade(quickSettings$Elements.getQuickQuickSettingsAndMedia());
        propertyTransformationBuilder.fade(quickSettings$Elements.getSplitShadeQuickSettings());
        propertyTransformationBuilder.fade(quickSettings$Elements.getFooterActions());
        propertyTransformationBuilder.fade(notifications$Elements.getNotificationScrim());
        return Unit.INSTANCE;
    }
}
