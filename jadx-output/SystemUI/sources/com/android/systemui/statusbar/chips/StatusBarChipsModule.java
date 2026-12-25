package com.android.systemui.statusbar.chips;

import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class StatusBarChipsModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LogBuffer provideChipsLogBuffer(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "StatusBarChips", 200, false, null, 28);
        }

        public final CoreStartable statusBarNotificationChipsInteractorAsCoreStartable(StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor) {
            return statusBarNotificationChipsInteractor;
        }
    }
}
