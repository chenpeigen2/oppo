package com.android.systemui.inputmethod.data.repository;

import com.android.internal.inputmethod.IImeSwitcherMenuListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$registerListener$1 implements Runnable {
    public /* synthetic */ IImeSwitcherMenuListener $listener;
    public /* synthetic */ ImeSwitcherMenuRepositoryImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.systemServerListener = this.$listener;
    }
}
