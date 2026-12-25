package com.android.wm.shell.startingsurface;

import android.window.StartingWindowInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StartingWindowTypeAlgorithm {
    default long getMinimumIconShowDuration() {
        return 0L;
    }

    @StartingWindowInfo.StartingWindowType
    int getSuggestedWindowType(StartingWindowInfo startingWindowInfo);
}
