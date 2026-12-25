package com.oplus.systemui.statusbar.policy;

import com.android.systemui.DependencyEx;
import com.android.systemui.qs.brightness.BrightnessMirrorController;
import com.android.systemui.qs.brightness.BrightnessSliderController;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.policy.BrightnessMirrorControllerEx;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BrightnessMirrorControllerExImpl extends BrightnessMirrorControllerEx {
    @Override // com.android.systemui.statusbar.policy.BrightnessMirrorControllerEx
    public BrightnessMirrorController createBrightnessMirrorController(NotificationShadeWindowView notificationShadeWindowView, ShadeViewController shadeViewController, NotificationShadeDepthController notificationShadeDepthController, BrightnessSliderController.Factory factory, Consumer<Boolean> consumer) {
        QSFeatureOption.INSTANCE.getClass();
        return (QSFeatureOption.isSupportVolumeSeekBar() || ((OplusSeparateNotificationAndQSEx) DependencyEx.sDependency.getDependency(OplusSeparateNotificationAndQSEx.class)).enableSeparateNotificationAndQS()) ? new OplusQsBrightnessSliderMirrorController(notificationShadeWindowView, shadeViewController, notificationShadeDepthController, factory, consumer) : new OplusBrightnessMirrorController(notificationShadeWindowView, shadeViewController, notificationShadeDepthController, factory, consumer);
    }
}
