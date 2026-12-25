package com.oplus.systemui.statusbar.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatisticUtil$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;

    public /* synthetic */ NotificationStatisticUtil$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NumberFormatException {
        switch (this.$r8$classId) {
            case 0:
                long j = this.f$0;
                NotificationStatisticUtil.sLastClearAllClickTimeMs = j;
                NotificationStatisticUtil.updateNearestEventForActiveNotifications(j, "nearest_clear_all_epoch", "nearest_clear_all_click_to_post_time");
                break;
            case 1:
                long j2 = this.f$0;
                NotificationStatisticUtil.sLastPanelCollapseTimeMs = j2;
                NotificationStatisticUtil.updateNearestEventForActiveNotifications(j2, "nearest_panel_collapse_epoch", "nearest_panel_collapse_to_post_time");
                break;
            case 2:
                long j3 = this.f$0;
                NotificationStatisticUtil.sLastScreenOffTimeMs = j3;
                NotificationStatisticUtil.updateNearestEventForActiveNotifications(j3, "nearest_screen_off_epoch", "nearest_screen_off_to_post_time");
                break;
            default:
                long j4 = this.f$0;
                NotificationStatisticUtil.sLastPanelBroadcastTimeMs = j4;
                NotificationStatisticUtil.updateNearestEventForActiveNotifications(j4, "nearest_panel_broadcast_epoch", "nearest_panel_broadcast_to_post_time");
                break;
        }
        return Unit.INSTANCE;
    }
}
