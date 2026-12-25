package com.android.systemui.statusbar.events;

import com.android.app.displaylib.PerDisplayRepository;
import dagger.internal.Factory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StatusBarEventsModule_Companion_ProvideSystemStatusAnimationSchedulerFactory implements Factory {
    public static SystemStatusAnimationScheduler provideSystemStatusAnimationScheduler(PerDisplayRepository perDisplayRepository) {
        SystemStatusAnimationScheduler systemStatusAnimationSchedulerProvideSystemStatusAnimationScheduler = StatusBarEventsModule.Companion.provideSystemStatusAnimationScheduler(perDisplayRepository);
        systemStatusAnimationSchedulerProvideSystemStatusAnimationScheduler.getClass();
        return systemStatusAnimationSchedulerProvideSystemStatusAnimationScheduler;
    }
}
