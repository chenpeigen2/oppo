package com.oplus.systemui.usb;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class UsbService$1$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ UsbService$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                UsbService usbService = UsbService.this;
                int i2 = UsbService.$r8$clinit;
                usbService.performUsbDialogAction(1001);
                break;
            case 1:
                UsbService usbService2 = UsbService.this;
                int i3 = UsbService.$r8$clinit;
                usbService2.performUsbDialogAction(1003);
                break;
            case 2:
                ((UsbService$$ExternalSyntheticLambda16) obj).run();
                break;
            default:
                ((UsbService$$ExternalSyntheticLambda15) obj).run();
                break;
        }
    }
}
