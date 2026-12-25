package com.android.systemui.reardisplay;

import android.hardware.devicestate.DeviceStateManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RearDisplayCoreStartable$start$2$2$delegate$1 implements Runnable {
    public /* synthetic */ DeviceStateManager $tmp0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$tmp0.cancelStateRequest();
    }
}
