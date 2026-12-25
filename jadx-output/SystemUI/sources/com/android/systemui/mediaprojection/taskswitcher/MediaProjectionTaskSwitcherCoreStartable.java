package com.android.systemui.mediaprojection.taskswitcher;

import com.android.systemui.CoreStartable;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionTaskSwitcherCoreStartable implements CoreStartable {
    private final Lazy notificationCoordinatorLazy;

    public MediaProjectionTaskSwitcherCoreStartable(Lazy lazy) {
        this.notificationCoordinatorLazy = lazy;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
