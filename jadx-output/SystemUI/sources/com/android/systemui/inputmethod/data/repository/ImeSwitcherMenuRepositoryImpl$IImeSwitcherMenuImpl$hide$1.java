package com.android.systemui.inputmethod.data.repository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ImeSwitcherMenuRepositoryImpl$IImeSwitcherMenuImpl$hide$1 implements Runnable {
    public /* synthetic */ int $userId;
    public /* synthetic */ ImeSwitcherMenuRepositoryImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.updateModel(this.$userId, null);
    }
}
