package com.oplus.flashback.receivers;

import android.content.Context;
import com.oplus.flashback.manager.RusManager;
import com.oplus.flashback.receivers.RusReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RusReceiver$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Context f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f$0;
        RusReceiver.Companion companion = RusReceiver.Companion;
        RusManager.INSTANCE.updateConfigFromProvider(context);
    }
}
