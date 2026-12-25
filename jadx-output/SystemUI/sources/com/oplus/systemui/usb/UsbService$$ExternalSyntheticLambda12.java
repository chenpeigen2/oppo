package com.oplus.systemui.usb;

import android.window.OnBackInvokedCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UsbService$$ExternalSyntheticLambda12 implements OnBackInvokedCallback {
    public /* synthetic */ UsbService f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.f$0.mUsbSelectDialog.dismiss();
        LogUtil.i(LogUtil.TAG_COMMON, "UsbService", "onBackInvoked from OnBackInvokedDispatcher");
    }
}
