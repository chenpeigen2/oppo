package com.android.wm.shell.splitscreen;

import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SplitMultiDisplayProvider {
    void addMoveSplitPairToDisplayChanges(int i, int i2, WindowContainerTransaction windowContainerTransaction, boolean z);

    WindowContainerToken getDisplayRootForDisplayId(int i);

    void prepareMovingSplitScreenRoot(WindowContainerTransaction windowContainerTransaction, int i, boolean z);
}
