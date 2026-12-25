package com.oplus.systemui.notification.row.click;

import com.oplusos.systemui.common.multiuser.IMultiUserListener;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationClickEffectControllerImpl$multiUserListener$1 implements IMultiUserListener {
    public /* synthetic */ NotificationClickEffectControllerImpl this$0;

    @Override // com.oplusos.systemui.common.multiuser.IMultiUserListener
    public final void onSwitched(int i) {
        OplusNotificationLogger.logNotificationClickEffect(NotificationClickEffectControllerImpl.TAG, "REGION_LOG_TAG-->onSwitched currentUserId: " + i);
        this.this$0.initTalkBackState(i);
    }
}
