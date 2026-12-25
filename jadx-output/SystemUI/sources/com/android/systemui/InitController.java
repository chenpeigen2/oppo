package com.android.systemui;

import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class InitController {
    public boolean mTasksExecuted = false;
    public final ArrayList mTasks = new ArrayList();

    public final void addPostInitTask(Runnable runnable) {
        if (this.mTasksExecuted) {
            Path$$ExternalSyntheticBUOutline0.m$1("post init tasks have already been executed!");
        } else {
            this.mTasks.add(runnable);
        }
    }
}
