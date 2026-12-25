package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardCoordinatorLogger {
    private final LogBuffer buffer;

    public KeyguardCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logAllMarkedSeenOnUnlock(int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logProviderHasFilteredOutSeenNotifs(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRemoveSeenOnLockscreen(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(notificationEntry.getKey());
        logBuffer.commit(logMessageObtain);
    }

    public final void logResetSeenOnLockscreen(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(notificationEntry.getKey());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSeenOnLockscreen(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(notificationEntry.getKey());
        logBuffer.commit(logMessageObtain);
    }

    public final void logShadeExpanded() {
        this.buffer.log(KeyguardCoordinator.TAG, LogLevel.DEBUG, "Notifications have been marked as seen due to shade expansion.", (Throwable) null);
    }

    public final void logStopTrackingLockscreenSeenDuration(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(notificationEntry.getKey());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTrackingLockscreenSeenDuration(Set<? extends NotificationEntry> set) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(CollectionsKt___CollectionsKt.joinToString$default(set, null, null, null, new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(6), 31));
        logMessageObtain.setInt1(set.size());
        logBuffer.commit(logMessageObtain);
    }

    public final void logTrackingUnseen(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenAdded(String str, long j) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenHun(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenRemoved(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logUnseenUpdated(String str, UpdateSource updateSource, long j) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(updateSource.toString());
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTrackingLockscreenSeenDuration(NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        KeyguardCoordinatorLogger$$ExternalSyntheticLambda0 keyguardCoordinatorLogger$$ExternalSyntheticLambda0 = new KeyguardCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(KeyguardCoordinator.TAG, logLevel, keyguardCoordinatorLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(notificationEntry.getKey());
        logBuffer.commit(logMessageObtain);
    }
}
