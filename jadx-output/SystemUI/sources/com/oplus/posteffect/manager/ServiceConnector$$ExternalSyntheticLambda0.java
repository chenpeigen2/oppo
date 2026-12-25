package com.oplus.posteffect.manager;

import java.util.concurrent.CountDownLatch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ServiceConnector$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ServiceConnector$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ServiceConnector.$r8$lambda$veiL7OtY8xuuoWYBHSIVktObIMI((ServiceConnector) obj);
                break;
            case 1:
                ((ServiceConnector) obj).bindService();
                break;
            case 2:
                ServiceConnector.$r8$lambda$2dNcFnixs0AYzl3gfPTwRyWorag((ServiceConnector) obj);
                break;
            default:
                ((CountDownLatch) obj).countDown();
                break;
        }
    }
}
