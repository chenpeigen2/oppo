package com.android.systemui.qs.composefragment.ui;

import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.qs.composefragment.SceneKeys;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromQuickQuickSettingsToQuickSettingsKt {
    public static final void quickQuickSettingsToQuickSettings(TransitionBuilder transitionBuilder, Function0 function0) {
        final int i = 0;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.43f), null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    default:
                        propertyTransformationBuilder.fade(SceneKeys.INSTANCE.getQqsTileElementMatcher());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.9f), null, null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    default:
                        propertyTransformationBuilder.fade(SceneKeys.INSTANCE.getQqsTileElementMatcher());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
        transitionBuilder.anchoredTranslate(quickSettings$Elements.getQuickSettingsContent(), quickSettings$Elements.getGridAnchor());
        TransitionBuilder.sharedElement$default(transitionBuilder, quickSettings$Elements.getTileElementMatcher(), ((Boolean) function0.invoke()).booleanValue(), null, 4);
        final int i3 = 2;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.5f), null, new Function1() { // from class: com.android.systemui.qs.composefragment.ui.FromQuickQuickSettingsToQuickSettingsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i3) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    default:
                        propertyTransformationBuilder.fade(SceneKeys.INSTANCE.getQqsTileElementMatcher());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        transitionBuilder.anchoredTranslate(SceneKeys.INSTANCE.getQqsTileElementMatcher(), quickSettings$Elements.getGridAnchor());
    }
}
