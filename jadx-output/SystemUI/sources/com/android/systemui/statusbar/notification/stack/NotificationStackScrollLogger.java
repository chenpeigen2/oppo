package com.android.systemui.statusbar.notification.stack;

import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackScrollLogger {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationStackScroll";
    private final LogBuffer buffer;
    private final LogBuffer notificationRenderBuffer;
    private final LogBuffer shadeLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationStackScrollLogger(LogBuffer logBuffer, LogBuffer logBuffer2, LogBuffer logBuffer3) {
        this.buffer = logBuffer;
        this.notificationRenderBuffer = logBuffer2;
        this.shadeLogBuffer = logBuffer3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setMaxDisplayedNotifications$lambda$27(LogMessage logMessage) {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "setMaxDisplayedNotifications: ");
    }

    public final void addTransientChildNotificationToChildContainer(String str, String str2) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void addTransientChildNotificationToNssl(String str) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void addTransientChildNotificationToViewGroup(String str, ViewGroup viewGroup) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.ERROR;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(viewGroup.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void addTransientRow(String str, int i) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void childHeightUpdated(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(expandableNotificationRow.getKey());
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void hunAnimationEventAdded(String str, int i) {
        String strValueOf;
        switch (i) {
            case 0:
                strValueOf = "ADD";
                break;
            case 1:
                strValueOf = "REMOVE";
                break;
            case 2:
                strValueOf = "REMOVE_SWIPED_OUT";
                break;
            case 3:
                strValueOf = "TOP_PADDING_CHANGED";
                break;
            case 4:
                strValueOf = "ACTIVATED_CHILD";
                break;
            case 5:
                strValueOf = "DIMMED";
                break;
            case 6:
                strValueOf = "CHANGE_POSITION";
                break;
            case 7:
                strValueOf = "GO_TO_FULL_SHADE";
                break;
            case 8:
                strValueOf = "HIDE_SENSITIVE";
                break;
            case 9:
                strValueOf = "VIEW_RESIZE";
                break;
            case 10:
                strValueOf = "GROUP_EXPANSION_CHANGED";
                break;
            case 11:
                strValueOf = "HEADS_UP_APPEAR";
                break;
            case 12:
                strValueOf = "HEADS_UP_DISAPPEAR";
                break;
            case 13:
                strValueOf = "HEADS_UP_DISAPPEAR_CLICK";
                break;
            case 14:
                strValueOf = "HEADS_UP_OTHER";
                break;
            case 15:
                strValueOf = "EVERYTHING";
                break;
            case 16:
                strValueOf = "HEADS_UP_CYCLING_OUT";
                break;
            case 17:
                strValueOf = "HEADS_UP_CYCLING_IN";
                break;
            default:
                strValueOf = String.valueOf(i);
                break;
        }
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, strValueOf, logBuffer, logMessageObtain);
    }

    public final void hunAnimationSkipped(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void hunSkippedForUnexpectedState(String str, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(18);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logAddSwipedOutView(String str, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logEmptySpaceClick(boolean z, int i, boolean z2, String str) {
        LogBuffer logBuffer = this.shadeLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z2);
        logMessageObtain.setBool2(z);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnChildDismissed(String str, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logOnChildNotDismissed(String str, boolean z, boolean z2) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(16);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnSwipeBegin(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logOnSwipeEnd(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logRemoveSwipedOutView(String str, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, z, logBuffer, logMessageObtain);
    }

    public final void logShadeDebugEvent(String str) {
        this.shadeLogBuffer.log(TAG, LogLevel.DEBUG, str, (Throwable) null);
    }

    public final void logUpdateSensitivenessWithAnimation(boolean z, boolean z2, boolean z3, boolean z4) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(15);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setBool4(z4);
        logBuffer.commit(logMessageObtain);
    }

    public final void removeTransientRow(String str) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void setMaxDisplayedNotifications(int i) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void transientNotificationRowTraversalCleaned(String str, String str2) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogLevel logLevel = LogLevel.INFO;
        NotificationStackScrollLogger$$ExternalSyntheticLambda0 notificationStackScrollLogger$$ExternalSyntheticLambda0 = new NotificationStackScrollLogger$$ExternalSyntheticLambda0(17);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, notificationStackScrollLogger$$ExternalSyntheticLambda0, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }
}
