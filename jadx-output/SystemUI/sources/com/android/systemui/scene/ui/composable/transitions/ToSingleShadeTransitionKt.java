package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.Easings;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt;
import com.android.compose.animation.scene.transformation.SeekSharedElementToValueUntilReleaseKt$$ExternalSyntheticLambda0;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToSingleShadeTransitionKt {
    public static final long DefaultDuration;

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
    }

    public static final void toSingleShadeTransition(TransitionBuilder transitionBuilder, float f, double d, boolean z) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        final int i2 = 1;
        boolean z2 = f > 0.0f;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.5f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToSingleShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getPrivacyChip());
                        break;
                    default:
                        propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        Float fValueOf = Float.valueOf(0.58f);
        ToSingleShadeTransitionKt$$ExternalSyntheticLambda1 toSingleShadeTransitionKt$$ExternalSyntheticLambda1 = new ToSingleShadeTransitionKt$$ExternalSyntheticLambda1();
        toSingleShadeTransitionKt$$ExternalSyntheticLambda1.f$0 = z2;
        VarHandle.storeStoreFence();
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, toSingleShadeTransitionKt$$ExternalSyntheticLambda1, 6);
        transitionBuilder.fade(Shade$Elements.INSTANCE.getBackgroundScrim());
        if (!z2) {
            transitionBuilder.translate(Notifications$Elements.INSTANCE.getNotificationScrim(), Edge.Top, false);
            BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.42f), null, Easings.INSTANCE.getLegacy(), new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToSingleShadeTransitionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                    switch (i2) {
                        case 0:
                            ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                            propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
                            propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                            propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                            propertyTransformationBuilder.fade(shadeHeader$Elements.getPrivacyChip());
                            break;
                        default:
                            propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }, 2);
        }
        if (z) {
            SeekSharedElementToValueUntilReleaseKt.seekSharedElementToOffsetUntilRelease(transitionBuilder, Notifications$Elements.INSTANCE.getStackPlaceholder(), new SeekSharedElementToValueUntilReleaseKt$$ExternalSyntheticLambda0(), new ToSingleShadeTransitionKt$$ExternalSyntheticLambda3());
        }
    }

    public static /* synthetic */ void toSingleShadeTransition$default(TransitionBuilder transitionBuilder, float f, double d, int i) {
        if ((i & 2) != 0) {
            d = 1.0d;
        }
        toSingleShadeTransition(transitionBuilder, f, d, false);
    }
}
