package com.oplus.systemui.notification.row.overlay;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationOverlayBackgroundView$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        int i = NotificationOverlayBackgroundView.$r8$clinit;
        return SmoothRoundExKt.getSmoothDrawable(context, R.color.notification_material_background_color_compass);
    }
}
