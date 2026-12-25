package android.app;

import android.os.Bundle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskInfoAddon {
    public static final TaskInfoAddon INSTANCE = new TaskInfoAddon();

    public static final Bundle getOplusExtraBundle(TaskInfo taskInfo) {
        return taskInfo.mOplusExtraBundle;
    }
}
