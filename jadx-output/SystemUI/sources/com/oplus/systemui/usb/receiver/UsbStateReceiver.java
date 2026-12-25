package com.oplus.systemui.usb.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UsbStateReceiver extends AbstractReceiver {
    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"com.oplus.test.show.usbselector.dialog", "com.oplus.test.file.transmit", "com.oplus.test.image.transmit", "com.oplus.test.only.charge", "com.oplus.test.usb.tethering", "com.oplus.test.midi", "android.intent.action.TIME_SET", "android.intent.action.CLOSE_SYSTEM_DIALOGS"};
    }
}
