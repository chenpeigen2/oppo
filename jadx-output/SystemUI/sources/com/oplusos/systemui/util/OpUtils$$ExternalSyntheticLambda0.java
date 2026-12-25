package com.oplusos.systemui.util;

import android.content.IntentFilter;
import android.os.UserHandle;
import android.util.Log;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OpUtils$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ IntentFilter f$0;

    @Override // java.lang.Runnable
    public final void run() {
        IntentFilter intentFilter = this.f$0;
        synchronized (OpUtils.RECEIVER_REGISTRATION_LOCK) {
            if (OpUtils.sPkgReceiverRegistered || OpUtils.sContext == null || OpUtils.sPkgReceiver == null) {
                return;
            }
            try {
                OpUtils.sContext.registerReceiverAsUser(OpUtils.sPkgReceiver, UserHandle.ALL, intentFilter, null, SystemUIThreadUtil.getWorkHandler(), 2);
                OpUtils.sPkgReceiverRegistered = true;
            } catch (IllegalStateException unused) {
                Log.e("OpUtils", "Failed to register package broadcast receiver.");
            }
        }
    }
}
