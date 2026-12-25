package com.oplus.systemui.notification.notificationcenter;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterProxy;
import com.oplus.systemui.receiver.RomUpdateReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationCenterProxy$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ NotificationCenterProxy f$0;
    public /* synthetic */ NotificationCenterProxy$registerRusBroadcastForAllUser$receiver$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationCenterProxy$registerRusBroadcastForAllUser$receiver$1 notificationCenterProxy$registerRusBroadcastForAllUser$receiver$1 = this.f$1;
        NotificationCenterProxy.Companion companion = NotificationCenterProxy.Companion;
        try {
            NotificationCenterProxy.Companion companion2 = NotificationCenterProxy.Companion;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationCenterProxy-->registerRusBroadcastForAllUser: unRegister");
            }
            RomUpdateReceiver companion3 = RomUpdateReceiver.Companion.getInstance();
            if (companion3 != null) {
                companion3.removeListener(notificationCenterProxy$registerRusBroadcastForAllUser$receiver$1);
            }
        } catch (IllegalArgumentException e) {
            LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "NotificationCenterProxy", FileProvider$$ExternalSyntheticOutline0.m("runCatchIllegalArgumentException: ", e.getMessage()), null, 8);
        }
        return Unit.INSTANCE;
    }
}
