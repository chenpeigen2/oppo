package com.oplus.systemui.statusbar.notification.row;

import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import com.oplusos.systemui.common.blurability.BlurConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        BlurConfig blurConfig = (BlurConfig) obj;
        NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
        blurConfig.setLeftTopCornerRadius(f);
        blurConfig.setRightTopCornerRadius(f);
        blurConfig.setLeftBottomCornerRadius(f2);
        blurConfig.setRightBottomCornerRadius(f2);
        blurConfig.getGradientStrokeCornerParam().setRadius(f);
        return Unit.INSTANCE;
    }
}
