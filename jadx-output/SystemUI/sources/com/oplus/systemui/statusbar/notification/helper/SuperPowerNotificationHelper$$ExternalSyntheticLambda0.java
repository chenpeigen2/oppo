package com.oplus.systemui.statusbar.notification.helper;

import android.util.ArraySet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SuperPowerNotificationHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SuperPowerNotificationHelper f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = ((ArraySet) this.f$0.mAppEncryptListeners).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
