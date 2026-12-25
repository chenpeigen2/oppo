package com.oplus.synergynotificationsdk.util;

import com.oplus.synergynotificationsdk.bean.CrossDeviceSynergyNotification;
import com.oplus.systemui.statusbar.notification.icdf.IcdfNotificationManagerOuterClass$IcdfMessage;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class SynergyNotificationUtils {
    public static CrossDeviceSynergyNotification.IcdfMessage transfromIcdfMessage(IcdfNotificationManagerOuterClass$IcdfMessage icdfNotificationManagerOuterClass$IcdfMessage) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < icdfNotificationManagerOuterClass$IcdfMessage.getMessagingMessageCount(); i++) {
            arrayList.add(new CrossDeviceSynergyNotification.IcdfMessagingMessage(icdfNotificationManagerOuterClass$IcdfMessage.getMessagingMessage(i).getText().getValue(), ""));
        }
        return new CrossDeviceSynergyNotification.IcdfMessage(arrayList, new CrossDeviceSynergyNotification.IcdfPerson(icdfNotificationManagerOuterClass$IcdfMessage.getPerson().getName().getValue(), ""));
    }
}
