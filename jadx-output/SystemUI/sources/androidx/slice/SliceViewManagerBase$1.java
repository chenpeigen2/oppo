package androidx.slice;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceViewManagerBase$1 implements Executor {
    public /* synthetic */ Handler val$h;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.val$h.post(runnable);
    }
}
