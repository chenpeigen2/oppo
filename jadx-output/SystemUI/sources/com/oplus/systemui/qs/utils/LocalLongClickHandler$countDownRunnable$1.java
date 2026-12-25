package com.oplus.systemui.qs.utils;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LocalLongClickHandler$countDownRunnable$1 implements Runnable {
    public /* synthetic */ LocalLongClickHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        View.OnLongClickListener longClickListener;
        if (!this.this$0.mIsRelease.compareAndSet(false, true) || (longClickListener = this.this$0.getLongClickListener()) == null) {
            return;
        }
        longClickListener.onLongClick(null);
    }
}
