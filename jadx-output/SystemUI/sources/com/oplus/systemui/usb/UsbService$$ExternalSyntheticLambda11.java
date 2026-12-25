package com.oplus.systemui.usb;

import android.content.DialogInterface;
import android.os.Handler;
import com.oplus.systemui.qs.utils.QsOperatorUtils;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UsbService$$ExternalSyntheticLambda11 implements DialogInterface.OnDismissListener {
    public /* synthetic */ UsbService f$0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        UsbService usbService = this.f$0;
        int i = UsbService.$r8$clinit;
        QsOperatorUtils qsOperatorUtils = QsOperatorUtils.INSTANCE;
        if (CustomizeFeatureOption.sIsShowSprintHotSpotDia) {
            QsOperatorUtils.dismissTetheringErrorDialog();
        }
        int i2 = usbService.mDefaultDataPhoneId;
        if (!CustomizeFeatureOption.checkSlotIdValid(i2) ? false : CustomizeFeatureOption.sVZWTethering[i2]) {
            QsOperatorUtils.dismissMhsProgressDialog();
        }
        Handler mainThreadHandler = usbService.getMainThreadHandler();
        UsbService$$ExternalSyntheticLambda0 usbService$$ExternalSyntheticLambda0 = new UsbService$$ExternalSyntheticLambda0(3);
        usbService$$ExternalSyntheticLambda0.f$0 = usbService;
        VarHandle.storeStoreFence();
        mainThreadHandler.post(usbService$$ExternalSyntheticLambda0);
    }
}
