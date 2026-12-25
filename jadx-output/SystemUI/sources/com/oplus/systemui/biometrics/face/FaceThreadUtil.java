package com.oplus.systemui.biometrics.face;

import android.os.Handler;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FaceThreadUtil {
    public static final Handler sWorkerHandler = new Handler(OplusThreadFactoryImpl.INSTANCE.buildNewThread("Keyguard FaceUnlock WorkerThread").getLooper());

    public static Handler getWorkerHandler() {
        return sWorkerHandler;
    }
}
