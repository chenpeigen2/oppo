package com.oplus.systemui.common.recovery;

import androidx.collection.ArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SystemUIRecoveryProxyManager extends RecoveryProxyManager {
    public static final Companion Companion = new Companion();
    private static volatile SystemUIRecoveryProxyManager sInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SystemUIRecoveryProxyManager getInstance() {
            if (SystemUIRecoveryProxyManager.sInstance == null) {
                synchronized (SystemUIRecoveryProxyManager.class) {
                    if (SystemUIRecoveryProxyManager.sInstance == null) {
                        SystemUIRecoveryProxyManager.sInstance = new SystemUIRecoveryProxyManager();
                    }
                }
            }
            SystemUIRecoveryProxyManager systemUIRecoveryProxyManager = SystemUIRecoveryProxyManager.sInstance;
            systemUIRecoveryProxyManager.getClass();
            return systemUIRecoveryProxyManager;
        }
    }

    public final void init(ArraySet arraySet) {
        getMProxies().addAll(arraySet);
    }
}
