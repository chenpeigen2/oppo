package com.android.wm.shell.windowdecor.viewholder;

import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AppHandles {
    default void addListener(Executor executor, AppHandlePositionCallback appHandlePositionCallback) {
    }

    default void removeListener(AppHandlePositionCallback appHandlePositionCallback) {
    }
}
