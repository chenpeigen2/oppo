package com.oplus.keyguard.security.view;

import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimInputViewController$CheckSimThread$run$2 implements Runnable {
    public /* synthetic */ boolean $isSuccess;
    public /* synthetic */ int[] $result;
    public /* synthetic */ OplusKeyguardSimInputViewController.CheckSimThread this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.onSimCheckResponse(this.$result[1], this.$isSuccess);
    }
}
