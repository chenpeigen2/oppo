package com.android.systemui.fragments;

import android.os.MessageQueue;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class FragmentService$$ExternalSyntheticLambda0 implements MessageQueue.IdleHandler {
    public /* synthetic */ FragmentService f$0;

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        Runnable runnable;
        FragmentService fragmentService = this.f$0;
        synchronized (fragmentService.mIdleTasks) {
            try {
                HashMap map = fragmentService.mIdleTasks;
                if (map == null || map.size() <= 0) {
                    runnable = null;
                } else {
                    Object obj = fragmentService.mIdleTasks.keySet().stream().findFirst().get();
                    runnable = (Runnable) fragmentService.mIdleTasks.get(obj);
                    fragmentService.mIdleTasks.remove(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (runnable == null) {
            return false;
        }
        runnable.run();
        return true;
    }
}
