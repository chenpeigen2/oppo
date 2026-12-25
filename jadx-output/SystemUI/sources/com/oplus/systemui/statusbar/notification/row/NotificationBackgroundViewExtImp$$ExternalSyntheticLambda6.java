package com.oplus.systemui.statusbar.notification.row;

import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.systemui.notification.blur.NotificationPlatFormBlurParamsManager;
import com.oplus.systemui.notification.row.material.NotificationBlurMode;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplusos.systemui.common.blurability.BlurConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Ref$BooleanRef f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ NotificationBlurMode f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$BooleanRef ref$BooleanRef = this.f$0;
        float f = this.f$1;
        NotificationBlurMode notificationBlurMode = this.f$2;
        BlurConfig blurConfig = (BlurConfig) obj;
        NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
        GradientStrokeLineParams gradientStrokeLineParam = blurConfig.getGradientStrokeLineParam();
        InnerShadowParams innerShadowParams = blurConfig.getInnerShadowParams();
        if ((gradientStrokeLineParam != null ? gradientStrokeLineParam.getStrokeLineAlphaNear() : 0.0f) <= 0.0f) {
            if ((gradientStrokeLineParam != null ? gradientStrokeLineParam.getStrokeLineAlphaFar() : 0.0f) <= 0.0f) {
                if ((innerShadowParams != null ? innerShadowParams.getOffsetShadowMaxAlpha() : 0.0f) <= 0.0f) {
                    if ((innerShadowParams != null ? innerShadowParams.getOffsetShadowMinAlpha() : 0.0f) <= 0.0f) {
                        if ((innerShadowParams != null ? innerShadowParams.getNoOffsetShadowAlpha() : 0.0f) <= 0.0f) {
                            return Unit.INSTANCE;
                        }
                    }
                }
            }
        }
        ref$BooleanRef.element = true;
        NotificationPlatFormBlurParamsManager.INSTANCE.applyAodProgressToNotificationBlurParams(gradientStrokeLineParam, innerShadowParams, f, notificationBlurMode);
        return Unit.INSTANCE;
    }
}
