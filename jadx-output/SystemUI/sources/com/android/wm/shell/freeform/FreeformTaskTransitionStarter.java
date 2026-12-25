package com.android.wm.shell.freeform;

import android.os.IBinder;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface FreeformTaskTransitionStarter {
    IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z);

    IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction);

    IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction);

    void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction);
}
