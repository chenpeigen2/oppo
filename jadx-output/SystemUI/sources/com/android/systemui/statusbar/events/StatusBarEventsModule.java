package com.android.systemui.statusbar.events;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarEventsModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final LogBuffer provideSystemEventCoordinatorLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SystemEventCoordinatorLog", 60, false, null, 28);
        }

        public final SystemStatusAnimationScheduler provideSystemStatusAnimationScheduler(PerDisplayRepository perDisplayRepository) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            return ((SystemUIDisplaySubcomponent) obj).getSystemStatusAnimationScheduler();
        }

        public final LogBuffer provideSystemStatusAnimationSchedulerLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "SystemStatusAnimationSchedulerLog", 60, false, null, 28);
        }
    }
}
