package com.android.systemui.navigationbar.gestural.domain;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface TaskMatcher {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopActivityComponent implements TaskMatcher {
        private final ComponentName component;

        public TopActivityComponent(ComponentName componentName) {
            this.component = componentName;
        }

        @Override // com.android.systemui.navigationbar.gestural.domain.TaskMatcher
        public boolean matches(TaskInfo taskInfo) {
            return Intrinsics.areEqual(this.component, taskInfo.getTopActivity());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopActivityType implements TaskMatcher {
        @Override // com.android.systemui.navigationbar.gestural.domain.TaskMatcher
        public boolean matches(TaskInfo taskInfo) {
            return taskInfo.getTopActivity() != null && taskInfo.getTopActivityType() == 5;
        }
    }

    boolean matches(TaskInfo taskInfo);
}
