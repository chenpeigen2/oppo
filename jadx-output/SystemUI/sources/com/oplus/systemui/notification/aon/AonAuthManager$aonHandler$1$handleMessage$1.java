package com.oplus.systemui.notification.aon;

import com.aiunit.aon.common.ConnectionCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AonAuthManager$aonHandler$1$handleMessage$1 implements ConnectionCallback {
    public /* synthetic */ Object $bindResult;

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceConnect() {
        Object obj = this.$bindResult;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // com.aiunit.aon.common.ConnectionCallback
    public final void onServiceDisconnect() {
    }
}
