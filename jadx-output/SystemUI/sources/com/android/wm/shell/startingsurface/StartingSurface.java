package com.android.wm.shell.startingsurface;

import android.app.TaskInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface StartingSurface {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SysuiProxy {
        void requestTopUi(boolean z, String str);
    }

    default int getBackgroundColor(TaskInfo taskInfo) {
        return -16777216;
    }

    void setSysuiProxy(SysuiProxy sysuiProxy);
}
