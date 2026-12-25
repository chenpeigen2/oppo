package com.android.systemui.broadcast;

import android.content.Context;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionReceiver$onReceive$1$1$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ int $id;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ ReceiverData $it;
    public /* synthetic */ ActionReceiver this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.getReceiver().setPendingResult(this.this$0.getPendingResult());
        this.$it.getReceiver().onReceive(this.$context, this.$intent);
        this.this$0.logger.logBroadcastDispatched(this.$id, this.this$0.action, this.$it.getReceiver());
    }
}
