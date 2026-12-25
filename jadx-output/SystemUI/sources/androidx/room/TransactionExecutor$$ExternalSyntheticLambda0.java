package androidx.room;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class TransactionExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Runnable f$0;
    public /* synthetic */ TransactionExecutor f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f$0;
        TransactionExecutor transactionExecutor = this.f$1;
        try {
            runnable.run();
        } finally {
            transactionExecutor.scheduleNext();
        }
    }
}
