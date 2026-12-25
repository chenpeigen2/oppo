package com.android.systemui.statusbar.notification.promoted;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ui.view.layout.sections.AodPromotedNotificationSection;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtilsKt;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PromotedNotificationLogger {
    private final LogBuffer buffer;

    public PromotedNotificationLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logBinderBindSkipped(String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        PromotedNotificationLogger$$ExternalSyntheticLambda0 promotedNotificationLogger$$ExternalSyntheticLambda0 = new PromotedNotificationLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("AODPromotedNotificationViewBinder", logLevel, promotedNotificationLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logExtractionFailed(NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        PromotedNotificationLogger$$ExternalSyntheticLambda0 promotedNotificationLogger$$ExternalSyntheticLambda0 = new PromotedNotificationLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PromotedNotificationContentExtractor", logLevel, promotedNotificationLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logExtractionSkipped(NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        PromotedNotificationLogger$$ExternalSyntheticLambda0 promotedNotificationLogger$$ExternalSyntheticLambda0 = new PromotedNotificationLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PromotedNotificationContentExtractor", logLevel, promotedNotificationLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logExtractionSucceeded(NotificationEntry notificationEntry, PromotedNotificationContentModels promotedNotificationContentModels) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        PromotedNotificationLogger$$ExternalSyntheticLambda0 promotedNotificationLogger$$ExternalSyntheticLambda0 = new PromotedNotificationLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PromotedNotificationContentExtractor", logLevel, promotedNotificationLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(promotedNotificationContentModels.toRedactedString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSectionAddedViews(AodPromotedNotificationSection aodPromotedNotificationSection) {
        this.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, Bundler$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString(System.identityHashCode(aodPromotedNotificationSection), HexFormat.Companion.getDefault()), " added views"), (Throwable) null);
    }

    public final void logSectionAppliedConstraints(AodPromotedNotificationSection aodPromotedNotificationSection) {
        this.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, Bundler$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString(System.identityHashCode(aodPromotedNotificationSection), HexFormat.Companion.getDefault()), " applied constraints"), (Throwable) null);
    }

    public final void logSectionBoundData(AodPromotedNotificationSection aodPromotedNotificationSection) {
        this.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, Bundler$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString(System.identityHashCode(aodPromotedNotificationSection), HexFormat.Companion.getDefault()), " bound data"), (Throwable) null);
    }

    public final void logSectionCreated(AodPromotedNotificationSection aodPromotedNotificationSection) {
        this.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, Bundler$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString(System.identityHashCode(aodPromotedNotificationSection), HexFormat.Companion.getDefault()), " created"), (Throwable) null);
    }

    public final void logSectionRemovedViews(AodPromotedNotificationSection aodPromotedNotificationSection) {
        this.buffer.log("AodPromotedNotificationSection", LogLevel.INFO, Bundler$$ExternalSyntheticOutline0.m("section ", HexExtensionsKt.toHexString(System.identityHashCode(aodPromotedNotificationSection), HexFormat.Companion.getDefault()), " removed views"), (Throwable) null);
    }

    public final void logSkeletonInflationFailed(NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.ERROR;
        PromotedNotificationLogger$$ExternalSyntheticLambda0 promotedNotificationLogger$$ExternalSyntheticLambda0 = new PromotedNotificationLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("PromotedNotificationContentExtractor", logLevel, promotedNotificationLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(NotificationUtilsKt.getLogKeyNonNull(notificationEntry));
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }
}
