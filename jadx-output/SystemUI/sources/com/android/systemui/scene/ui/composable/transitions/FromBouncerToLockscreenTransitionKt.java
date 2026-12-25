package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromBouncerToLockscreenTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
    }

    public static final void bouncerToLockscreenTransition(TransitionBuilder transitionBuilder, double d) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        FromBouncerTransitionKt.fromBouncerTransition(transitionBuilder, false);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.95f), null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromBouncerToLockscreenTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getStatusBar());
                        break;
                    default:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getRoot());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.8f), null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromBouncerToLockscreenTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getStatusBar());
                        break;
                    default:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getRoot());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, LockscreenElementKeys.Notifications.INSTANCE.getStack(), 0.0f, Dp.m4514constructorimpl(0.0f), 2);
    }
}
