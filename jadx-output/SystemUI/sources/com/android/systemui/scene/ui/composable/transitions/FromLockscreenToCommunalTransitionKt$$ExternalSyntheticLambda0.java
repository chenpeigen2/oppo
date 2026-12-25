package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.Edge;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.communal.ui.compose.Communal$Elements;
import com.android.systemui.notifications.ui.composable.Notifications$Elements;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromLockscreenToCommunalTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(lockscreenElementKeys.getRoot(), 0.9f, 0.9f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                propertyTransformationBuilder.mo4863scaleDrawmoWRBKg(Notifications$Elements.INSTANCE.getStackPlaceholder(), 0.9f, 0.9f, Offset.Companion.m2842getUnspecifiedF1C5BW0());
                propertyTransformationBuilder.fade(lockscreenElementKeys.getRoot());
                propertyTransformationBuilder.fade(lockscreenElementKeys.getBehindScrim());
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, lockscreenElementKeys.getIndicationArea(), 0.0f, Dp.m4514constructorimpl(-10.0f), 2);
                break;
            case 1:
                propertyTransformationBuilder.fade(Notifications$Elements.INSTANCE.getStackPlaceholder());
                break;
            case 2:
                propertyTransformationBuilder.fade(Communal$Elements.INSTANCE.getScrim());
                break;
            default:
                propertyTransformationBuilder.translate(Communal$Elements.INSTANCE.getGrid(), Edge.End, true);
                break;
        }
        return Unit.INSTANCE;
    }
}
