package com.oplus.systemui.usb;

import com.oplus.systemui.usb.UsbService;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UsbService$VzAuthResult$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UsbService.VzAuthResult f$0;

    public /* synthetic */ UsbService$VzAuthResult$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        UsbService.VzAuthResult vzAuthResult = this.f$0;
        switch (i) {
            case 0:
                UsbService usbService = vzAuthResult.this$0;
                usbService.onUsbSelect(3);
                usbService.delayDismiss();
                int remeberSelectType = usbService.getRemeberSelectType();
                if (!usbService.mForceShow) {
                    UsbStatistics usbStatistics = UsbStatistics.getInstance();
                    UsbService usbService2 = usbService.mContext;
                    usbStatistics.getClass();
                    HashMap map = new HashMap();
                    map.put("usbselect", Integer.toString(3));
                    OplusTrackProxyUtil.onCommon(usbService2, "20082005", "usb_insert_event", map);
                    break;
                } else {
                    UsbStatistics usbStatistics2 = UsbStatistics.getInstance();
                    UsbService usbService3 = usbService.mContext;
                    usbStatistics2.getClass();
                    UsbStatistics.collectUsbNotificationClickStatistic(usbService3, remeberSelectType, 3);
                    break;
                }
            default:
                UsbService usbService4 = vzAuthResult.this$0;
                int i2 = UsbService.$r8$clinit;
                usbService4.performUsbDialogAction(1003);
                break;
        }
    }
}
