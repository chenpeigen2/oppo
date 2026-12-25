package com.oplus.flashback.monitor;

import android.content.Context;
import android.os.Bundle;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MessageCompat$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ Bundle f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f$0;
        try {
            context.getContentResolver().call("com.coloros.health.common.provider", "flashback_send", (String) null, this.f$1);
        } catch (Exception e) {
            ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("callHealth get an exception : "), "MessageCompat");
        }
    }
}
