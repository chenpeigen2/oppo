package com.android.wm.shell.recents;

import android.annotation.Nullable;
import android.graphics.Color;
import com.android.wm.shell.shared.GroupedTaskInfo;
import com.android.wm.shell.shared.annotations.ExternalThread;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface RecentTasks {
    default void addAnimationStateListener(Executor executor, Consumer<Boolean> consumer) {
    }

    default void getRecentTasks(int i, int i2, int i3, Executor executor, Consumer<List<GroupedTaskInfo>> consumer) {
    }

    default void setTransitionBackgroundColor(@Nullable Color color) {
    }
}
