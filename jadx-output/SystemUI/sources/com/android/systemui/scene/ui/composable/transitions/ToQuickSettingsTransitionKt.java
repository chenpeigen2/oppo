package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.brightness.ui.compose.BrightnessSliderDimensions;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.qs.ui.composable.QuickSettingsScene;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import com.android.systemui.shade.ui.composable.ShadeHeader$Dimensions;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToQuickSettingsTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
    }

    public static final void toQuickSettingsSceneTransition(TransitionBuilder transitionBuilder, double d) {
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        ShadeHeader$Dimensions shadeHeader$Dimensions = ShadeHeader$Dimensions.INSTANCE;
        float fM6674getCollapsedHeightForTransitionsD9Ej5fM = shadeHeader$Dimensions.m6674getCollapsedHeightForTransitionsD9Ej5fM();
        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getExpandedContent(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(shadeHeader$Dimensions.m6675getExpandedHeightD9Ej5fM() - fM6674getCollapsedHeightForTransitionsD9Ej5fM)), 2);
        float f = -fM6674getCollapsedHeightForTransitionsD9Ej5fM;
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getClock(), 0.0f, Dp.m4514constructorimpl(f), 2);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getShadeCarrierGroup(), 0.0f, Dp.m4514constructorimpl(f), 2);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.58f), null, null, new ToQuickSettingsTransitionKt$$ExternalSyntheticLambda0(), 6);
        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
        transitionBuilder.fade(notifications$Elements.getHeadsUpNotificationPlaceholder());
        transitionBuilder.fade(Shade$Elements.INSTANCE.getBackgroundScrim());
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, QuickSettings$Elements.INSTANCE.getQuickSettingsContent(), 0.0f, Dp.m4514constructorimpl(Dp.m4514constructorimpl(-shadeHeader$Dimensions.m6675getExpandedHeightD9Ej5fM()) - BrightnessSliderDimensions.Companion.getDefault().m5543getThumbHeightD9Ej5fM()), 2);
        ElementKey notificationScrim = notifications$Elements.getNotificationScrim();
        Edge edge = Edge.Top;
        transitionBuilder.translate(notificationScrim, edge, false);
        transitionBuilder.translate(QuickSettingsScene.Companion.InternalScenes.INSTANCE.getEdit().getRootElementKey(), edge, true);
    }
}
