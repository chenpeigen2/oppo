package com.oplus.keyguard.security.view;

import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdLockdeadMsgViewController$keyguardLockDeadMsgServiceCallback$1$updateLockDeadRemoteView$1 implements Runnable {
    public /* synthetic */ OplusKgdLockdeadMsgViewController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = this.this$0.parentView;
        if (viewGroup != null) {
            this.this$0.showLockDeadView(viewGroup);
        }
    }
}
