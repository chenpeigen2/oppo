package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.shade.ui.composable.Shade$Elements;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ToSplitShadeTransitionKt {
    public static final long DefaultDuration;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.ToSplitShadeTransitionKt$toSplitShadeTransition$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserActionDistance {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // com.android.compose.animation.scene.UserActionDistance
        public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
            if (userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey) != null) {
                return (((int) (r0.packedValue & 4294967295L)) * 2.0f) / 3.0f;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return 0.0f;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
    }

    public static final void toSplitShadeTransition(TransitionBuilder transitionBuilder, double d) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        transitionBuilder.setDistance(AnonymousClass1.INSTANCE);
        Float fValueOf = Float.valueOf(0.33f);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToSplitShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(Shade$Elements.INSTANCE.getBackgroundScrim());
                        break;
                    default:
                        propertyTransformationBuilder.fade(Media.Elements.INSTANCE.getMediaCarousel());
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getPrivacyChip());
                        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(quickSettings$Elements.getSplitShadeQuickSettings());
                        propertyTransformationBuilder.fade(quickSettings$Elements.getFooterActions());
                        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(notifications$Elements.getNotificationScrim());
                        propertyTransformationBuilder.fade(notifications$Elements.getStackPlaceholder());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        final int i2 = 1;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.ToSplitShadeTransitionKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(Shade$Elements.INSTANCE.getBackgroundScrim());
                        break;
                    default:
                        propertyTransformationBuilder.fade(Media.Elements.INSTANCE.getMediaCarousel());
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getClock());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getPrivacyChip());
                        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(quickSettings$Elements.getSplitShadeQuickSettings());
                        propertyTransformationBuilder.fade(quickSettings$Elements.getFooterActions());
                        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(notifications$Elements.getNotificationScrim());
                        propertyTransformationBuilder.fade(notifications$Elements.getStackPlaceholder());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
    }
}
