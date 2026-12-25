package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.compose.animation.scene.reveal.ContainerRevealKt;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.qs.ui.composable.QuickSettingsShade;
import com.android.systemui.shade.ui.composable.OverlayShade;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToQuickSettingsShadeTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public static final void toQuickSettingsShadeTransition(TransitionBuilder transitionBuilder, double d, VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        final int i2 = 1;
        ContainerRevealKt.verticalContainerReveal(transitionBuilder, QuickSettingsShade.Elements.INSTANCE.getPanel(), verticalExpandContainerSpec, containerRevealHaptics, true);
        Float fValueOf = Float.valueOf(0.5f);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToQuickSettingsShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(OverlayShade.Elements.INSTANCE.getScrim());
                        break;
                    default:
                        QuickSettingsShade.Elements elements = QuickSettingsShade.Elements.INSTANCE;
                        propertyTransformationBuilder.fade(elements.getStatusBar());
                        propertyTransformationBuilder.fade(elements.getHeader());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToQuickSettingsShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(OverlayShade.Elements.INSTANCE.getScrim());
                        break;
                    default:
                        QuickSettingsShade.Elements elements = QuickSettingsShade.Elements.INSTANCE;
                        propertyTransformationBuilder.fade(elements.getStatusBar());
                        propertyTransformationBuilder.fade(elements.getHeader());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
    }
}
