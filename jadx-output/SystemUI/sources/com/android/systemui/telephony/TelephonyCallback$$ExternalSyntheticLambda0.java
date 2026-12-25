package com.android.systemui.telephony;

import android.telephony.ServiceState;
import android.telephony.TelephonyCallback;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TelephonyCallback$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ServiceState f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ServiceState serviceState = this.f$0;
        int i = TelephonyCallback.$r8$clinit;
        ((TelephonyCallback.ServiceStateListener) obj).onServiceStateChanged(serviceState);
    }
}
