package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.CompositingStrategy;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BundleHeaderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 4;
        switch (this.$r8$classId) {
            case 0:
                BundleHeader$Scenes bundleHeader$Scenes = BundleHeader$Scenes.INSTANCE;
                SceneTransitionsBuilder.from$default((SceneTransitionsBuilder) obj, bundleHeader$Scenes.getCollapsed(), bundleHeader$Scenes.getExpanded(), null, null, null, null, new BundleHeaderKt$$ExternalSyntheticLambda0(10), 124);
                break;
            case 1:
                ((PropertyTransformationBuilder) obj).mo4863scaleDrawmoWRBKg(BundleHeader$Elements.INSTANCE.getPreviewIcon1(), 0.6f, 0.6f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 2:
                ((PropertyTransformationBuilder) obj).fade(BundleHeader$Elements.INSTANCE.getPreviewIcon1());
                break;
            case 3:
                ((PropertyTransformationBuilder) obj).fade(NotificationRowPrimitives$Elements.INSTANCE.getExpandedNumber());
                break;
            case 4:
                PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
                BundleHeader$Elements bundleHeader$Elements = BundleHeader$Elements.INSTANCE;
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, bundleHeader$Elements.getPreviewIcon2(), Dp.m4514constructorimpl(16.0f), 0.0f, 4);
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(bundleHeader$Elements.getPreviewIcon2(), 0.6f, 0.6f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 5:
                ((PropertyTransformationBuilder) obj).fade(BundleHeader$Elements.INSTANCE.getPreviewIcon2());
                break;
            case 6:
                PropertyTransformationBuilder propertyTransformationBuilder2 = (PropertyTransformationBuilder) obj;
                BundleHeader$Elements bundleHeader$Elements2 = BundleHeader$Elements.INSTANCE;
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder2, bundleHeader$Elements2.getPreviewIcon3(), Dp.m4514constructorimpl(32.0f), 0.0f, 4);
                propertyTransformationBuilder2.mo4863scaleDrawmoWRBKg(bundleHeader$Elements2.getPreviewIcon3(), 0.6f, 0.6f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                break;
            case 7:
                ((PropertyTransformationBuilder) obj).fade(BundleHeader$Elements.INSTANCE.getPreviewIcon3());
                break;
            case 8:
                ((ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj)).mo3075setCompositingStrategyaDBOjCE(CompositingStrategy.Companion.m3053getOffscreenNrFUSI());
                break;
            case 9:
                break;
            case 10:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                transitionBuilder.setSpec(AnimationSpecKt.tween$default(350, 0, EasingKt.getFastOutSlowInEasing(), 2));
                Easing fastOutSlowInEasing = EasingKt.getFastOutSlowInEasing();
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda0 = new BundleHeaderKt$$ExternalSyntheticLambda0(1);
                VarHandle.storeStoreFence();
                TransitionBuilder.timestampRange$default(transitionBuilder, null, 250, fastOutSlowInEasing, bundleHeaderKt$$ExternalSyntheticLambda0, 1);
                transitionBuilder.timestampRange(150, 250, EasingKt.getLinearEasing(), new BundleHeaderKt$$ExternalSyntheticLambda0(2));
                transitionBuilder.timestampRange(150, 250, EasingKt.getLinearEasing(), new BundleHeaderKt$$ExternalSyntheticLambda0(3));
                Easing fastOutSlowInEasing2 = EasingKt.getFastOutSlowInEasing();
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda02 = new BundleHeaderKt$$ExternalSyntheticLambda0(i);
                VarHandle.storeStoreFence();
                transitionBuilder.timestampRange(50, 300, fastOutSlowInEasing2, bundleHeaderKt$$ExternalSyntheticLambda02);
                transitionBuilder.timestampRange(150, 300, EasingKt.getLinearEasing(), new BundleHeaderKt$$ExternalSyntheticLambda0(5));
                Easing fastOutSlowInEasing3 = EasingKt.getFastOutSlowInEasing();
                BundleHeaderKt$$ExternalSyntheticLambda0 bundleHeaderKt$$ExternalSyntheticLambda03 = new BundleHeaderKt$$ExternalSyntheticLambda0(6);
                VarHandle.storeStoreFence();
                TransitionBuilder.timestampRange$default(transitionBuilder, 100, null, fastOutSlowInEasing3, bundleHeaderKt$$ExternalSyntheticLambda03, 2);
                transitionBuilder.timestampRange(200, 350, EasingKt.getLinearEasing(), new BundleHeaderKt$$ExternalSyntheticLambda0(7));
                break;
            default:
                break;
        }
        return Unit.INSTANCE;
    }
}
