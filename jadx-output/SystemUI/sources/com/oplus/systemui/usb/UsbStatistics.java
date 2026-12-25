package com.oplus.systemui.usb;

import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UsbStatistics {
    public static volatile UsbStatistics sInstance;

    public static void collectUsbNotificationClickStatistic(UsbService usbService, int i, int i2) {
        HashMap map = new HashMap();
        map.put("usb_select_before", Integer.toString(i));
        map.put("usb_select_after", Integer.toString(i2));
        OplusTrackProxyUtil.onCommon(usbService, "20082005", "usb_notification_click_event", map);
    }

    public static UsbStatistics getInstance() {
        if (sInstance == null) {
            synchronized (UsbStatistics.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new UsbStatistics();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }
}
