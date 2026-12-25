package com.android.systemui.privacy;

import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyItemController$updateListAndNotifyChanges$1 implements Runnable {
    public /* synthetic */ DelayableExecutor $uiExecutor;
    public /* synthetic */ PrivacyItemController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        PrivacyItemController.access$updatePrivacyList(this.this$0);
        ((ExecutorImpl) this.$uiExecutor).execute(this.this$0.notifyChanges);
    }
}
