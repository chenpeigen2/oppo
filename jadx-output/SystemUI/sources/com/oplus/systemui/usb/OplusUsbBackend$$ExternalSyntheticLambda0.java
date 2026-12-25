package com.oplus.systemui.usb;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusUsbBackend$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OplusUsbBackend f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusUsbBackend oplusUsbBackend = this.f$0;
        if (oplusUsbBackend.shouldBlockService()) {
            return;
        }
        LogUtil.d(LogUtil.TAG_COMMON, "OplusUsbBackend_SystemUi", "tryStartCachedServiceIfUnblocked: starting cached service");
        if (oplusUsbBackend.mCachedServerIntent != null) {
            oplusUsbBackend.mContext.startService(oplusUsbBackend.mCachedServerIntent);
        }
        oplusUsbBackend.setIsServiceRunning(true);
    }
}
