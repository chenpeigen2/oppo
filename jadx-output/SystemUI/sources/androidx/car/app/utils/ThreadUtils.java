package androidx.car.app.utils;

import android.os.Handler;
import android.os.Looper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ThreadUtils {
    public static final Handler HANDLER = new Handler(Looper.getMainLooper());

    public static void runOnMain(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            HANDLER.post(runnable);
        }
    }
}
