package com.oplusos.systemui.common.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtil$resetLogBufferRunnable$1 implements Runnable {
    public static final LogUtil$resetLogBufferRunnable$1 INSTANCE = new LogUtil$resetLogBufferRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.setLogBufferDisabled(false);
    }
}
