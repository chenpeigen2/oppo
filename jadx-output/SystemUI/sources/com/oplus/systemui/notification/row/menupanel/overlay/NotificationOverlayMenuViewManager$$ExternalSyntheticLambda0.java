package com.oplus.systemui.notification.row.menupanel.overlay;

import android.content.Context;
import com.oplus.systemui.statusbar.notification.row.menupanel.NotificationViewCloner;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ NotificationOverlayMenuViewManager f$1;

    public /* synthetic */ NotificationOverlayMenuViewManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Context context = this.f$0;
                NotificationOverlayMenuViewManager notificationOverlayMenuViewManager = this.f$1;
                return NotificationViewCloner.Companion.newInstance(context, notificationOverlayMenuViewManager.getWindowManager(), notificationOverlayMenuViewManager.viewBlurManager);
            case 1:
                return NotificationOverlayMenuViewManager.$r8$lambda$7Ejj6gw_Y0OlAtROMEetlnYWs6k(this.f$0, this.f$1);
            default:
                return NotificationOverlayMenuViewManager.$r8$lambda$MaNIpNFZ274JMkgxsj3wuQMq1DQ(this.f$0, this.f$1);
        }
    }
}
