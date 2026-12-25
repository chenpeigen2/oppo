package com.android.systemui.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import com.oplus.afs.OplusAfsManager;
import com.oplus.wrapper.os.Trace;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimAfsManager {
    private static final String TAG = "AnimAfsManager";
    public static final AnimAfsManager INSTANCE = new AnimAfsManager();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private static final ConcurrentHashMap<Integer, Runnable> timeoutTasks = new ConcurrentHashMap<>();
    public static final boolean afsEnabled = SystemProperties.getBoolean("debug.systemui.afs", true);
    public static final int afsSupported = SystemProperties.getInt("vendor.boostfwk.version", 0);
    private static final Lazy oplusAfsManagerInstance$delegate = LazyKt__LazyJVMKt.lazy(new AnimAfsManager$$ExternalSyntheticLambda0());

    private final OplusAfsManager getOplusAfsManagerInstance() {
        return (OplusAfsManager) oplusAfsManagerInstance$delegate.getValue();
    }

    public final int enableAnimationCtrl(int i, boolean z) {
        return getOplusAfsManagerInstance().enableAnimationCtrl(i, z);
    }

    public final void scheduleAnimationCtrl(int i, boolean z) {
        if (!afsEnabled || afsSupported < 5) {
            return;
        }
        int i2 = i | 4096;
        try {
            long j = Trace.TRACE_TAG_VIEW;
            Trace.traceBegin(j, "AnimAfsManager: " + i2 + "/" + z);
            ConcurrentHashMap<Integer, Runnable> concurrentHashMap = timeoutTasks;
            Runnable runnableRemove = concurrentHashMap.remove(Integer.valueOf(i));
            if (runnableRemove != null) {
                mainHandler.removeCallbacks(runnableRemove);
            }
            if (z) {
                AnimAfsManager$scheduleAnimationCtrl$timeout$1 animAfsManager$scheduleAnimationCtrl$timeout$1 = new AnimAfsManager$scheduleAnimationCtrl$timeout$1();
                animAfsManager$scheduleAnimationCtrl$timeout$1.$key = i2;
                animAfsManager$scheduleAnimationCtrl$timeout$1.$sceneId = i;
                VarHandle.storeStoreFence();
                concurrentHashMap.put(Integer.valueOf(i), animAfsManager$scheduleAnimationCtrl$timeout$1);
                mainHandler.postDelayed(animAfsManager$scheduleAnimationCtrl$timeout$1, 5000L);
            }
            LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "enableAnimationCtrl key:" + i + " enable:" + z + ", result: " + enableAnimationCtrl(i2, z), null, 8);
            Trace.traceEnd(j);
        } catch (Throwable th) {
            Trace.traceEnd(Trace.TRACE_TAG_VIEW);
            throw th;
        }
    }
}
