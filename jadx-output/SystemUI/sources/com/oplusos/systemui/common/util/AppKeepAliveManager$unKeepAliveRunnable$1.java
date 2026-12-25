package com.oplusos.systemui.common.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AppKeepAliveManager$unKeepAliveRunnable$1 implements Runnable {
    public static final AppKeepAliveManager$unKeepAliveRunnable$1 INSTANCE = new AppKeepAliveManager$unKeepAliveRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        AppKeepAliveManager.access$executeUnKeepAlive(AppKeepAliveManager.INSTANCE);
    }
}
