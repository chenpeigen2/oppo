package com.oplus.systemui.qs.base.dialog;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusOptimizedListAdapter$internalSubmitList$internalCallback$1 implements Runnable {
    public /* synthetic */ Runnable $commitCallback;
    public /* synthetic */ OplusOptimizedListAdapter this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.mCanSubmit.set(true);
        Runnable runnable = this.$commitCallback;
        if (runnable != null) {
            runnable.run();
        }
        if (this.this$0.mNeedRefresh.compareAndSet(true, false)) {
            OplusOptimizedListAdapter oplusOptimizedListAdapter = this.this$0;
            oplusOptimizedListAdapter.internalSubmitList((List) oplusOptimizedListAdapter.mCacheList.getAndSet(null), (Runnable) this.this$0.mCachedCallBack.getAndSet(null));
        }
    }
}
