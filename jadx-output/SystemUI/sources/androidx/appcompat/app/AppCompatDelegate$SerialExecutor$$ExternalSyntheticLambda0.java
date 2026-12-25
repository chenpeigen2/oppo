package androidx.appcompat.app;

import androidx.appcompat.app.AppCompatDelegate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppCompatDelegate.SerialExecutor f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AppCompatDelegate.SerialExecutor serialExecutor = this.f$0;
        Runnable runnable = this.f$1;
        serialExecutor.getClass();
        try {
            runnable.run();
        } finally {
            serialExecutor.scheduleNext();
        }
    }
}
