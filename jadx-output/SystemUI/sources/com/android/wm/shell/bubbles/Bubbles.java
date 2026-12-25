package com.android.wm.shell.bubbles;

import android.app.NotificationChannel;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.UserInfo;
import android.graphics.drawable.Icon;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.util.Pair;
import android.util.SparseArray;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleBarUpdate;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ExternalThread
/* loaded from: classes4.dex */
public interface Bubbles {
    public static final int DISMISS_ACCESSIBILITY_ACTION = 6;
    public static final int DISMISS_AGED = 2;
    public static final int DISMISS_BLOCKED = 4;
    public static final int DISMISS_GROUP_CANCELLED = 9;
    public static final int DISMISS_INVALID_INTENT = 10;
    public static final int DISMISS_JUMPCUT_BUBBLE_SWITCH = 19;
    public static final int DISMISS_NOTIF_CANCEL = 5;
    public static final int DISMISS_NO_BUBBLE_UP = 14;
    public static final int DISMISS_NO_LONGER_BUBBLE = 7;
    public static final int DISMISS_OVERFLOW_MAX_REACHED = 11;
    public static final int DISMISS_PACKAGE_REMOVED = 13;
    public static final int DISMISS_RELOAD_FROM_DISK = 15;
    public static final int DISMISS_REPLACE_BY_EXISTING = 20;
    public static final int DISMISS_SHORTCUT_REMOVED = 12;
    public static final int DISMISS_SWITCH_TO_STACK = 17;
    public static final int DISMISS_TASK_FINISHED = 3;
    public static final int DISMISS_USER_ACCOUNT_REMOVED = 16;
    public static final int DISMISS_USER_CHANGED = 8;
    public static final int DISMISS_USER_GESTURE = 1;
    public static final int DISMISS_USER_GESTURE_FROM_LAUNCHER = 18;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BubbleExpandListener {
        void onBubbleExpandChanged(boolean z, String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BubbleMetadataFlagListener {
        void onBubbleMetadataFlagChanged(Bubble bubble);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface BubbleStateListener {
        void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation);

        void onBubbleStateChange(BubbleBarUpdate bubbleBarUpdate);

        void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Target({ElementType.FIELD, ElementType.LOCAL_VARIABLE, ElementType.PARAMETER})
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface DismissReason {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PendingIntentCanceledListener {
        void onPendingIntentCanceled(Bubble bubble);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SysuiProxy {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface Provider {
            SysuiProxy getSysuiProxy();
        }

        void getPendingOrActiveEntry(String str, Consumer<BubbleEntry> consumer);

        void getShouldRestoredEntries(Set<String> set, Consumer<List<BubbleEntry>> consumer);

        void isNotificationPanelExpand(Consumer<Boolean> consumer);

        void notifyInvalidateNotifications(String str);

        void notifyRemoveNotification(String str, int i);

        void onManageMenuExpandChanged(boolean z);

        void onStackExpandChanged(boolean z);

        void onUnbubbleConversation(String str);

        void requestTopUi(boolean z, String str);

        void setNotificationInterruption(String str);

        void updateNotificationBubbleButton(String str);
    }

    static String dismissReasonToString(int i) {
        switch (i) {
            case 1:
                return "USER_GESTURE";
            case 2:
                return "AGED";
            case 3:
                return "TASK_FINISHED";
            case 4:
                return "BLOCKED";
            case 5:
                return "NOTIF_CANCEL";
            case 6:
                return "ACCESSIBILITY_ACTION";
            case 7:
                return "NO_LONGER_BUBBLE";
            case 8:
                return "USER_CHANGED";
            case 9:
                return "GROUP_CANCELLED";
            case 10:
                return "INVALID_INTENT";
            case 11:
                return "OVERFLOW_MAX_REACHED";
            case 12:
                return "SHORTCUT_REMOVED";
            case 13:
                return "PACKAGE_REMOVED";
            case 14:
                return "NO_BUBBLE_UP";
            case 15:
                return "RELOAD_FROM_DISK";
            case 16:
                return "USER_ACCOUNT_REMOVED";
            case 17:
                return "SWITCH_TO_STACK";
            case 18:
                return "USER_GESTURE_FROM_LAUNCHER";
            case 19:
                return "JUMPCUT_BUBBLE_SWITCH";
            case 20:
                return "REPLACE_BY_EXISTING";
            default:
                return "UNKNOWN";
        }
    }

    boolean canShowBubbleNotification();

    default IBubbles createExternalInterface() {
        return null;
    }

    void expandStackAndSelectBubble(ShortcutInfo shortcutInfo);

    void expandStackAndSelectBubble(Bubble bubble);

    void expandStackAndSelectBubble(BubbleEntry bubbleEntry);

    Bubble getBubbleWithShortcutId(String str);

    ScreenCaptureInternal.SynchronousScreenCaptureListener getScreenshotExcludingBubble(int i);

    boolean handleDismissalInterception(BubbleEntry bubbleEntry, List<BubbleEntry> list, IntConsumer intConsumer, Executor executor);

    boolean isBubbleExpanded(String str);

    boolean isBubbleNotificationSuppressedFromShade(String str, String str2);

    boolean isNoteBubbleTaskId(int i);

    void onCurrentProfilesChanged(SparseArray<UserInfo> sparseArray);

    void onEntryAdded(BubbleEntry bubbleEntry);

    void onEntryRemoved(BubbleEntry bubbleEntry);

    void onEntryUpdated(BubbleEntry bubbleEntry, boolean z, boolean z2);

    void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i);

    void onNotificationPanelExpandedChanged(boolean z);

    void onRankingUpdated(NotificationListenerService.RankingMap rankingMap, HashMap<String, Pair<BubbleEntry, Boolean>> map);

    void onSensitiveNotificationProtectionStateChanged(boolean z);

    void onStatusBarStateChanged(boolean z);

    void onStatusBarVisibilityChanged(boolean z);

    void onUserChanged(int i);

    void onUserRemoved(int i);

    void onZenStateChanged();

    void setExpandListener(BubbleExpandListener bubbleExpandListener);

    void setSysuiProxy(SysuiProxy sysuiProxy);

    void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon);
}
