package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.reveal.ContainerRevealHaptics;
import com.android.compose.animation.scene.reveal.ContainerRevealKt;
import com.android.mechanics.behavior.VerticalExpandContainerSpec;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.notifications.ui.composable.NotificationsShade$Elements;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.ui.composable.OverlayShade;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToNotificationsShadeTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(300, DurationUnit.MILLISECONDS);
    }

    public static final void toNotificationsShadeTransition(TransitionBuilder transitionBuilder, double d, boolean z, VerticalExpandContainerSpec verticalExpandContainerSpec, ContainerRevealHaptics containerRevealHaptics) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        MovableElementKey small = LockscreenElementKeys.Clock.INSTANCE.getSmall();
        OverlayKey overlayKey = Overlays.NotificationsShade;
        transitionBuilder.sharedElement(small, z, overlayKey);
        transitionBuilder.sharedElement(LockscreenElementKeys.INSTANCE.getMediaCarousel(), z, overlayKey);
        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
        TransitionBuilder.sharedElement$default(transitionBuilder, notifications$Elements.getStackPlaceholder(), z, null, 4);
        TransitionBuilder.sharedElement$default(transitionBuilder, notifications$Elements.getHeadsUpNotificationPlaceholder(), z, null, 4);
        ContainerRevealKt.verticalContainerReveal(transitionBuilder, NotificationsShade$Elements.INSTANCE.getPanel(), verticalExpandContainerSpec, containerRevealHaptics, false);
        Float fValueOf = Float.valueOf(0.16f);
        Float fValueOf2 = Float.valueOf(0.8f);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, fValueOf2, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToNotificationsShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(NotificationsShade$Elements.INSTANCE.getStatusBar());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                        break;
                    default:
                        propertyTransformationBuilder.fade(OverlayShade.Elements.INSTANCE.getScrim());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 4);
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.33f), fValueOf2, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToNotificationsShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(NotificationsShade$Elements.INSTANCE.getStatusBar());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                        break;
                    default:
                        propertyTransformationBuilder.fade(OverlayShade.Elements.INSTANCE.getScrim());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 4);
        final int i3 = 2;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.5f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToNotificationsShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i3) {
                    case 0:
                        propertyTransformationBuilder.fade(NotificationsShade$Elements.INSTANCE.getStatusBar());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                        break;
                    default:
                        propertyTransformationBuilder.fade(OverlayShade.Elements.INSTANCE.getScrim());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
    }
}
