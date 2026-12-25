package com.oplus.systemui.notification.notificationcenter;

import android.content.Context;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.systemui.notification.notificationcenter.NotificationCenterProxy;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationCenterProxy$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationCenterProxy f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ NotificationCenterProxy.ProxyBroadcastReceiver f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Context context = this.f$1;
                NotificationCenterProxy.ProxyBroadcastReceiver proxyBroadcastReceiver = this.f$2;
                NotificationCenterProxy.Companion companion = NotificationCenterProxy.Companion;
                try {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationCenterProxy-->registerMediaProviderReceiver: unRegister");
                    }
                    context.unregisterReceiver(proxyBroadcastReceiver);
                } catch (IllegalArgumentException e) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "NotificationCenterProxy", FileProvider$$ExternalSyntheticOutline0.m("runCatchIllegalArgumentException: ", e.getMessage()), null, 8);
                }
                break;
            case 1:
                Context context2 = this.f$1;
                NotificationCenterProxy.ProxyBroadcastReceiver proxyBroadcastReceiver2 = this.f$2;
                NotificationCenterProxy.Companion companion2 = NotificationCenterProxy.Companion;
                try {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationCenterProxy-->registerPkgBroadcastReceiver: unRegister");
                    }
                    context2.unregisterReceiver(proxyBroadcastReceiver2);
                } catch (IllegalArgumentException e2) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "NotificationCenterProxy", FileProvider$$ExternalSyntheticOutline0.m("runCatchIllegalArgumentException: ", e2.getMessage()), null, 8);
                }
                break;
            case 2:
                Context context3 = this.f$1;
                NotificationCenterProxy.ProxyBroadcastReceiver proxyBroadcastReceiver3 = this.f$2;
                NotificationCenterProxy.Companion companion3 = NotificationCenterProxy.Companion;
                try {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationCenterProxy-->registerNormal: unRegister");
                    }
                    context3.unregisterReceiver(proxyBroadcastReceiver3);
                } catch (IllegalArgumentException e3) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "NotificationCenterProxy", FileProvider$$ExternalSyntheticOutline0.m("runCatchIllegalArgumentException: ", e3.getMessage()), null, 8);
                }
                break;
            default:
                Context context4 = this.f$1;
                NotificationCenterProxy.ProxyBroadcastReceiver proxyBroadcastReceiver4 = this.f$2;
                NotificationCenterProxy.Companion companion4 = NotificationCenterProxy.Companion;
                try {
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                        Log.d("SystemUi--Notification", "NotificationCenterProxy-->registerNormalForAllUser: unRegister");
                    }
                    context4.unregisterReceiver(proxyBroadcastReceiver4);
                } catch (IllegalArgumentException e4) {
                    LogUtil.w$default(LogUtil.TAG_NOTIFICATION, "NotificationCenterProxy", FileProvider$$ExternalSyntheticOutline0.m("runCatchIllegalArgumentException: ", e4.getMessage()), null, 8);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
