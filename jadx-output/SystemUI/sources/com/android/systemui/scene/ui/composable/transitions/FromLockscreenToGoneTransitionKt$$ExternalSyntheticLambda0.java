package com.android.systemui.scene.ui.composable.transitions;

import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FromLockscreenToGoneTransitionKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PropertyTransformationBuilder propertyTransformationBuilder = (PropertyTransformationBuilder) obj;
        switch (this.$r8$classId) {
            case 0:
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Region.INSTANCE.getUpper(), 0.0f, Dp.m4514constructorimpl(-48.0f), 2);
                PropertyTransformationBuilder.m4900translateVpY3zN4$default(propertyTransformationBuilder, LockscreenElementKeys.Notifications.INSTANCE.getStack(), 0.0f, Dp.m4514constructorimpl(-72.0f), 2);
                break;
            case 1:
                LockscreenElementKeys.Region region = LockscreenElementKeys.Region.INSTANCE;
                propertyTransformationBuilder.fade(region.getUpper());
                LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                propertyTransformationBuilder.fade(lockscreenElementKeys.getLockIcon());
                propertyTransformationBuilder.fade(lockscreenElementKeys.getAmbientIndicationArea());
                propertyTransformationBuilder.fade(region.getLower());
                propertyTransformationBuilder.fade(lockscreenElementKeys.getSettingsMenu());
                propertyTransformationBuilder.fade(lockscreenElementKeys.getBehindScrim());
                break;
            default:
                propertyTransformationBuilder.fade(LockscreenElementKeys.INSTANCE.getRoot());
                break;
        }
        return Unit.INSTANCE;
    }
}
