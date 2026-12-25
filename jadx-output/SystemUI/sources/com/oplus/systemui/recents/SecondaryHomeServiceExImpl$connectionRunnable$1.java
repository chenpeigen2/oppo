package com.oplus.systemui.recents;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecondaryHomeServiceExImpl$connectionRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SecondaryHomeServiceExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.internalConnectToCurrentUser$1("runnable: startConnectionToCurrentUser");
                break;
            default:
                Log.w("SecondaryHomeService", "Binder supposed established connection but actual connection to service timed out, trying again");
                this.this$0.retryConnectionWithBackoff$1();
                break;
        }
    }
}
