package com.oplus.systemui.usb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class UsbstartReceiver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Intent f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f$0;
        Context context = this.f$1;
        Intent intent = this.f$2;
        boolean z2 = this.f$3;
        ComponentName componentName = UsbstartReceiver.SERVER_COMPONENT;
        if (z) {
            if (OplusUsbBackend.getInstance(context).shouldBlockService()) {
                LogUtil.d(LogUtil.TAG_COMMON, "UsbStartReceiver", "configServiceInExecutor: caching service intent, should block");
                OplusUsbBackend.getInstance(context).mCachedServerIntent = intent;
                return;
            } else {
                LogUtil.d(LogUtil.TAG_COMMON, "UsbStartReceiver", "configServiceInExecutor: starting service directly");
                OplusUsbBackend.getInstance(context).setIsServiceRunning(true);
                context.startService(intent);
                return;
            }
        }
        if (z2) {
            return;
        }
        OplusUsbBackend oplusUsbBackend = OplusUsbBackend.getInstance(context);
        oplusUsbBackend.mCachedServerIntent = null;
        oplusUsbBackend.mCurrentBlockedValue.set(-1);
        OplusUsbBackend.getInstance(context).setIsServiceRunning(false);
        context.stopService(intent);
    }
}
