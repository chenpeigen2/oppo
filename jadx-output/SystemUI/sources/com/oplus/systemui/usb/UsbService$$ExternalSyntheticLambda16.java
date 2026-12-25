package com.oplus.systemui.usb;

import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UsbService$$ExternalSyntheticLambda16 implements Runnable {
    public /* synthetic */ UsbService f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        UsbService usbService = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        int i2 = this.f$3;
        int i3 = UsbService.$r8$clinit;
        LogUtil.i(LogUtil.TAG_COMMON, "UsbService", "no need authentication or authentication success when change usb mode");
        usbService.mIsSelfFunctionsSet = true;
        usbService.onUsbSelect(i);
        if (usbService.mUsbSelectDialog == null || !usbService.mUsbSelectDialog.isShowing()) {
            usbService.reshowDialog(true);
        } else {
            usbService.delayDismiss();
        }
        if (z) {
            UsbStatistics usbStatistics = UsbStatistics.getInstance();
            UsbService usbService2 = usbService.mContext;
            usbStatistics.getClass();
            UsbStatistics.collectUsbNotificationClickStatistic(usbService2, i2, i);
            return;
        }
        UsbStatistics usbStatistics2 = UsbStatistics.getInstance();
        UsbService usbService3 = usbService.mContext;
        usbStatistics2.getClass();
        HashMap map = new HashMap();
        map.put("usbselect", Integer.toString(i));
        OplusTrackProxyUtil.onCommon(usbService3, "20082005", "usb_insert_event", map);
    }
}
