package com.android.systemui.plugins.statusbar;

import android.app.ActivityManager;
import com.android.systemui.plugins.annotations.DependsOn;
import com.android.systemui.plugins.annotations.ProvidesInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 1)
@DependsOn(target = ITaskChangedListener.class)
/* loaded from: classes3.dex */
public interface TaskStackChangeController {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 1;

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ProvidesInterface(version = 1)
    /* loaded from: classes6.dex */
    public interface ITaskChangedListener {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DefaultImpls {
            @Deprecated
            public static void onTaskMovedToFront(ITaskChangedListener iTaskChangedListener, ActivityManager.RunningTaskInfo runningTaskInfo) {
                ITaskChangedListener.super.onTaskMovedToFront(runningTaskInfo);
            }

            @Deprecated
            public static void onTaskRemoved(ITaskChangedListener iTaskChangedListener, int i) {
                ITaskChangedListener.super.onTaskRemoved(i);
            }
        }

        default void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void onTaskRemoved(int i) {
        }
    }

    void addListener(ITaskChangedListener iTaskChangedListener);

    void removeListener(ITaskChangedListener iTaskChangedListener);
}
