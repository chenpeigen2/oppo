package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromLockscreenToOccludedTransitionKt {
    public static final void lockscreenToOccludedTransition(TransitionBuilder transitionBuilder, double d) {
        Easings easings = Easings.INSTANCE;
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(633, 0, easings.getLinear(), 2));
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.52f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromLockscreenToOccludedTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getRoot());
                        propertyTransformationBuilder.fade(LockscreenElementKeys.Notifications.INSTANCE.getStack());
                        break;
                    default:
                        PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Region.INSTANCE.getUpper(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(40.0f)), 2);
                        PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Notifications.INSTANCE.getStack(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(40.0f)), 2);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        Easing emphasizedDecelerate = easings.getEmphasizedDecelerate();
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, null, emphasizedDecelerate, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromLockscreenToOccludedTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getRoot());
                        propertyTransformationBuilder.fade(LockscreenElementKeys.Notifications.INSTANCE.getStack());
                        break;
                    default:
                        PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Region.INSTANCE.getUpper(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(40.0f)), 2);
                        PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Notifications.INSTANCE.getStack(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(40.0f)), 2);
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 3);
    }
}
