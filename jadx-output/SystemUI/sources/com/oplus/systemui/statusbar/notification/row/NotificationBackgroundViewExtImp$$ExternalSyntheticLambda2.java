package com.oplus.systemui.statusbar.notification.row;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotificationBackgroundViewExtImp$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return NotificationBackgroundViewExtImp.m10585$r8$lambda$BlTDWmetZMMJD5VgreLhtr3q4((NotificationBackgroundViewExtImp) obj);
            default:
                NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
                return SmoothRoundExKt.getSmoothDrawable((Context) obj, R.color.notification_material_background_color_compass);
        }
    }
}
