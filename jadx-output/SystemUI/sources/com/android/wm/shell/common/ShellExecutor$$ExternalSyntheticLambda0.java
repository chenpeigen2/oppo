package com.android.wm.shell.common;

import java.util.concurrent.CountDownLatch;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShellExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object[] f$0;
    public /* synthetic */ Supplier f$1;
    public /* synthetic */ CountDownLatch f$2;

    public /* synthetic */ ShellExecutor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ShellExecutor.lambda$executeBlockingForResultWithTimeout$2(this.f$0, this.f$1, this.f$2);
                break;
            default:
                ShellExecutor.lambda$executeBlockingForResult$1(this.f$0, this.f$1, this.f$2);
                break;
        }
    }
}
