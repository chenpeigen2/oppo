package com.oplus.systemui.notification.aod.notification;

import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplusos.systemui.common.blurability.BlurConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationAodStrokeInnerShadowChanger$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationAodStrokeInnerShadowChanger f$0;
    public /* synthetic */ NotificationBlurMode f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                NotificationBlurMode notificationBlurMode = this.f$1;
                float f = this.f$2;
                BlurConfig blurConfig = (BlurConfig) obj;
                NotificationPlatFormBlurParamsManager.INSTANCE.applyAodProgressToNotificationBlurParams(blurConfig.getGradientStrokeLineParam(), blurConfig.getInnerShadowParams(), f, notificationBlurMode);
                break;
            default:
                NotificationBlurMode notificationBlurMode2 = this.f$1;
                float f2 = this.f$2;
                BlurConfig blurConfig2 = (BlurConfig) obj;
                NotificationPlatFormBlurParamsManager.INSTANCE.applyAodProgressToNotificationBlurParams(blurConfig2.getGradientStrokeLineParam(), blurConfig2.getInnerShadowParams(), f2, notificationBlurMode2);
                break;
        }
        return Unit.INSTANCE;
    }
}
