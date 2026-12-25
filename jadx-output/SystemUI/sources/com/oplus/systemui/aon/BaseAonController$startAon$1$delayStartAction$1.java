package com.oplus.systemui.aon;

import com.oplus.systemui.aon.IAonController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BaseAonController$startAon$1$delayStartAction$1 implements Runnable {
    public /* synthetic */ IAonController.EventCallback $it;
    public /* synthetic */ String $reason;
    public /* synthetic */ BaseAonController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.delayStartActionMap.containsKey(this.$it)) {
            this.this$0.delayStartActionMap.remove(this.$it);
            this.this$0.startAon(this.$it, this.$reason);
        }
    }
}
