package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScope;
import com.android.compose.animation.scene.transformation.OffsetSharedElementWithAnchorKt;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.composable.ShadeHeader$Dimensions;
import com.android.systemui.shade.ui.composable.ShadeHeader$Elements;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FromShadeToQuickSettingsTransitionKt {
    public static final long DefaultDuration;
    private static final FromShadeToQuickSettingsTransitionKt$QqsTileElementMatcher$1 QqsTileElementMatcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$shadeToQuickSettingsTransition$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserActionDistance {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // com.android.compose.animation.scene.UserActionDistance
        public final float absoluteDistance(UserActionDistanceScope userActionDistanceScope, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
            Offset offsetMo4860targetOffsetGcwITfU = userActionDistanceScope.mo4860targetOffsetGcwITfU(Notifications$Elements.INSTANCE.getNotificationScrim(), Scenes.Shade);
            if (offsetMo4860targetOffsetGcwITfU != null) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (offsetMo4860targetOffsetGcwITfU.packedValue & 4294967295L));
                if (userActionDistanceScope.mo4861targetSizeGG5KONw(contentKey) != null) {
                    return ((int) (r5.packedValue & 4294967295L)) - fIntBitsToFloat;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            }
            return 0.0f;
        }
    }

    public static Unit $r8$lambda$NvrwnJPn4O0bTtYzQytZPsctFUY(PropertyTransformationBuilder propertyTransformationBuilder) {
        propertyTransformationBuilder.fade(QqsTileElementMatcher);
        return Unit.INSTANCE;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DefaultDuration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        QqsTileElementMatcher = new FromShadeToQuickSettingsTransitionKt$QqsTileElementMatcher$1();
    }

    public static final void quickSettingsToShadeTransition(TransitionBuilder transitionBuilder, double d, Function0 function0) {
        FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0 fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0 = new FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0();
        fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0.f$0 = d;
        fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0.f$1 = function0;
        VarHandle.storeStoreFence();
        transitionBuilder.reversed(fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda0);
        Notifications$Elements notifications$Elements = Notifications$Elements.INSTANCE;
        ElementKey headsUpNotificationPlaceholder = notifications$Elements.getHeadsUpNotificationPlaceholder();
        ElementKey stackPlaceholder = notifications$Elements.getStackPlaceholder();
        FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1 fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1 = new FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1();
        fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1.f$0 = transitionBuilder;
        VarHandle.storeStoreFence();
        OffsetSharedElementWithAnchorKt.offsetSharedElementWithAnchor(transitionBuilder, headsUpNotificationPlaceholder, stackPlaceholder, fromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda1);
    }

    public static final void shadeToQuickSettingsTransition(TransitionBuilder transitionBuilder, double d, Function0 function0) {
        final int i = 0;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default((int) Duration.m11083getInWholeMillisecondsimpl(Duration.m11096timesUwyO8pc(DefaultDuration, d)), 0, null, 6));
        transitionBuilder.setDistance(AnonymousClass2.INSTANCE);
        final int i2 = 1;
        transitionBuilder.translate(Notifications$Elements.INSTANCE.getNotificationScrim(), Edge.Bottom, true);
        TransitionBuilder.timestampRange$default(transitionBuilder, null, 83, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 2:
                        break;
                    case 3:
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        break;
                    default:
                        ShadeHeader$Elements shadeHeader$Elements2 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getExpandedContent());
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getShadeCarrierGroup());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.43f), Float.valueOf(0.95f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i2) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 2:
                        break;
                    case 3:
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        break;
                    default:
                        ShadeHeader$Elements shadeHeader$Elements2 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getExpandedContent());
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getShadeCarrierGroup());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 4);
        QuickSettings$Elements quickSettings$Elements = QuickSettings$Elements.INSTANCE;
        transitionBuilder.anchoredTranslate(quickSettings$Elements.getQuickSettingsContent(), quickSettings$Elements.getGridAnchor());
        final int i3 = 4;
        TransitionBuilder.sharedElement$default(transitionBuilder, quickSettings$Elements.getTileElementMatcher(), ((Boolean) function0.invoke()).booleanValue(), null, 4);
        final int i4 = 2;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.5f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i4) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 2:
                        break;
                    case 3:
                        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements.getCollapsedContentEnd());
                        break;
                    default:
                        ShadeHeader$Elements shadeHeader$Elements2 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getExpandedContent());
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getShadeCarrierGroup());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        transitionBuilder.anchoredTranslate(QqsTileElementMatcher, quickSettings$Elements.getGridAnchor());
        transitionBuilder.fade(Media.Elements.INSTANCE.getMediaCarousel());
        ShadeHeader$Dimensions shadeHeader$Dimensions = ShadeHeader$Dimensions.INSTANCE;
        float fM6674getCollapsedHeightForTransitionsD9Ej5fM = shadeHeader$Dimensions.m6674getCollapsedHeightForTransitionsD9Ej5fM();
        ShadeHeader$Elements shadeHeader$Elements = ShadeHeader$Elements.INSTANCE;
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getCollapsedContentStart(), 0.0f, fM6674getCollapsedHeightForTransitionsD9Ej5fM, 2);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getCollapsedContentEnd(), 0.0f, fM6674getCollapsedHeightForTransitionsD9Ej5fM, 2);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getExpandedContent(), 0.0f, Dp.m4514constructorimpl(-Dp.m4514constructorimpl(shadeHeader$Dimensions.m6675getExpandedHeightD9Ej5fM() - fM6674getCollapsedHeightForTransitionsD9Ej5fM)), 2);
        PropertyTransformationBuilder.m4900translateVpY3zN4$default(transitionBuilder, shadeHeader$Elements.getShadeCarrierGroup(), 0.0f, Dp.m4514constructorimpl(-fM6674getCollapsedHeightForTransitionsD9Ej5fM), 2);
        final int i5 = 3;
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, Float.valueOf(0.14f), null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i5) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 2:
                        break;
                    case 3:
                        ShadeHeader$Elements shadeHeader$Elements2 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getCollapsedContentEnd());
                        break;
                    default:
                        ShadeHeader$Elements shadeHeader$Elements22 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements22.getExpandedContent());
                        propertyTransformationBuilder.fade(shadeHeader$Elements22.getShadeCarrierGroup());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 5);
        BaseTransitionBuilder.fractionRange$default(transitionBuilder, Float.valueOf(0.58f), null, null, new Function1() { // from class: com.android.systemui.scene.ui.composable.transitions.FromShadeToQuickSettingsTransitionKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                switch (i3) {
                    case 0:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getFooterActions());
                        break;
                    case 1:
                        propertyTransformationBuilder.fade(QuickSettings$Elements.INSTANCE.getQuickSettingsContent());
                        break;
                    case 2:
                        break;
                    case 3:
                        ShadeHeader$Elements shadeHeader$Elements2 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getCollapsedContentStart());
                        propertyTransformationBuilder.fade(shadeHeader$Elements2.getCollapsedContentEnd());
                        break;
                    default:
                        ShadeHeader$Elements shadeHeader$Elements22 = ShadeHeader$Elements.INSTANCE;
                        propertyTransformationBuilder.fade(shadeHeader$Elements22.getExpandedContent());
                        propertyTransformationBuilder.fade(shadeHeader$Elements22.getShadeCarrierGroup());
                        break;
                }
                return Unit.INSTANCE;
            }
        }, 6);
    }
}
