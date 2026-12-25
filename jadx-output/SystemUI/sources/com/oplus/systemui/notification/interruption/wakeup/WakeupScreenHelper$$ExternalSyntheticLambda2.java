package com.oplus.systemui.notification.interruption.wakeup;

import android.util.Pair;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.systemui.notification.interruption.wakeup.WakeupScreenHelper;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WakeupScreenHelper$$ExternalSyntheticLambda2 implements WakeupScreenHelper.Filter {
    @Override // com.oplus.systemui.notification.interruption.wakeup.WakeupScreenHelper.Filter
    public final Pair shouldWakeup(NotificationEntry notificationEntry) {
        List list = WakeupScreenHelper.ONGOING_WAKEUP_PACKAGE_WHITE_LIST;
        int identifier = notificationEntry.getSbn().getUser().getIdentifier();
        return (identifier == -1 || OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(identifier)) || identifier == KeyguardUpdateMonitor.getCurrentUser()) ? (KeyguardUpdateMonitor.getCurrentUser() == 0 || !OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(notificationEntry.getSbn().getUserId()))) ? Pair.create(Boolean.TRUE, null) : Pair.create(Boolean.FALSE, "not avatar") : Pair.create(Boolean.FALSE, "isNoCurrentUser");
    }
}
