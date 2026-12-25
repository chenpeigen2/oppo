package com.android.systemui.statusbar.connectivity;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CallbackHandler$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ CallbackHandler f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        CallbackHandler callbackHandler = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        boolean z3 = this.f$3;
        ArrayList arrayList = callbackHandler.mSignalCallbacks;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((SignalCallback) obj).setConnectivityStatus(z, z2, z3);
        }
    }
}
