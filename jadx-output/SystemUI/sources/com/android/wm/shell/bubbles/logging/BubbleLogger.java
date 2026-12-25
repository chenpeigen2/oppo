package com.android.wm.shell.bubbles.logging;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.FrameworkStatsLog;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.common.SchedUtil;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public class BubbleLogger {
    private final UiEventLogger mUiEventLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum Event implements UiEventLogger.UiEventEnum {
        BUBBLE_OVERFLOW_ADD_USER_GESTURE(483),
        BUBBLE_OVERFLOW_ADD_AGED(484),
        BUBBLE_OVERFLOW_REMOVE_MAX_REACHED(485),
        BUBBLE_OVERFLOW_REMOVE_CANCEL(486),
        BUBBLE_OVERFLOW_REMOVE_GROUP_CANCEL(487),
        BUBBLE_OVERFLOW_REMOVE_NO_LONGER_BUBBLE(488),
        BUBBLE_OVERFLOW_REMOVE_BACK_TO_STACK(489),
        BUBBLE_OVERFLOW_REMOVE_BLOCKED(SchedUtil.EVENT_WMSHELL_ANIM_UAH),
        BUBBLE_OVERFLOW_SELECTED(600),
        BUBBLE_OVERFLOW_RECOVER(691),
        BUBBLE_SESSION_STARTED(2422),
        BUBBLE_SESSION_ENDED(2423),
        BUBBLE_SESSION_SWITCHED_TO(2427),
        BUBBLE_SESSION_SWITCHED_FROM(2428),
        BUBBLE_CREATED_FROM_NOTIF(2432),
        BUBBLE_CREATED_FROM_NOTIF_BUBBLE_BUTTON(2433),
        BUBBLE_CREATED_FROM_ALL_APPS_ICON_MENU(2436),
        BUBBLE_CREATED_FROM_LAUNCHER_ICON_MENU(2437),
        BUBBLE_CREATED_FROM_HOTSEAT_ICON_MENU(2456),
        BUBBLE_BAR_BUBBLE_POSTED(1927),
        BUBBLE_BAR_BUBBLE_UPDATED(1928),
        BUBBLE_BAR_EXPANDED(1929),
        BUBBLE_BAR_COLLAPSED(1930),
        BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_BUBBLE(1931),
        BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_EXP_VIEW(1932),
        BUBBLE_BAR_BUBBLE_DISMISSED_APP_MENU(1933),
        BUBBLE_BAR_BUBBLE_ACTIVITY_FINISH(1934),
        BUBBLE_BAR_DISMISSED_DRAG_BAR(1935),
        BUBBLE_BAR_MOVED_LEFT_DRAG_EXP_VIEW(1936),
        BUBBLE_BAR_MOVED_LEFT_DRAG_BUBBLE(1937),
        BUBBLE_BAR_MOVED_LEFT_DRAG_BAR(1938),
        BUBBLE_BAR_MOVED_RIGHT_DRAG_EXP_VIEW(1939),
        BUBBLE_BAR_MOVED_RIGHT_DRAG_BUBBLE(1940),
        BUBBLE_BAR_MOVED_RIGHT_DRAG_BAR(1941),
        BUBBLE_BAR_APP_MENU_OPT_OUT(1942),
        BUBBLE_BAR_APP_MENU_GO_TO_SETTINGS(1943),
        BUBBLE_BAR_FLYOUT(1944),
        BUBBLE_BAR_BUBBLE_REMOVED_CANCELED(1945),
        BUBBLE_BAR_BUBBLE_REMOVED_BLOCKED(1946),
        BUBBLE_BAR_OVERFLOW_SELECTED(1947),
        BUBBLE_BAR_OVERFLOW_ADD_AGED(1948),
        BUBBLE_BAR_OVERFLOW_REMOVE_BACK_TO_BAR(1949),
        BUBBLE_BAR_MOVED_LEFT_APP_ICON_DROP(2082),
        BUBBLE_BAR_MOVED_RIGHT_APP_ICON_DROP(2083),
        BUBBLE_BAR_BUBBLE_SWITCHED(1977),
        BUBBLE_BAR_MOVED_LEFT_DRAG_TASK(2146),
        BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK(2147),
        BUBBLE_BAR_SESSION_STARTED(2424),
        BUBBLE_BAR_SESSION_ENDED(2425),
        BUBBLE_BAR_SESSION_SWITCHED_TO(2429),
        BUBBLE_BAR_SESSION_SWITCHED_FROM(2430),
        BUBBLE_BAR_CREATED_FROM_NOTIF(2438),
        BUBBLE_BAR_CREATED_FROM_NOTIF_BUBBLE_BUTTON(2439),
        BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_DRAG(2440),
        BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_DRAG(2441),
        BUBBLE_BAR_CREATED_FROM_ALL_APPS_ICON_MENU(2442),
        BUBBLE_BAR_CREATED_FROM_LAUNCHER_ICON_MENU(2443),
        BUBBLE_BAR_CREATED_FROM_TASKBAR_ICON_MENU(2444),
        BUBBLE_BAR_CREATED_FROM_HOTSEAT_ICON_MENU(2457);

        private final int mId;

        Event(int i) {
            this.mId = i;
        }

        public int getId() {
            return this.mId;
        }
    }

    public BubbleLogger(UiEventLogger uiEventLogger) {
        this.mUiEventLogger = uiEventLogger;
    }

    public void log(Bubble bubble, UiEventLogger.UiEventEnum uiEventEnum) {
        this.mUiEventLogger.logWithInstanceId(uiEventEnum, bubble.getAppUid(), bubble.getPackageName(), bubble.getInstanceId());
    }

    public void logBubbleUiChanged(Bubble bubble, String str, int i, int i2, float f, float f2, int i3) {
        FrameworkStatsLog.write(149, str, bubble.getChannelId(), bubble.getNotificationId(), i3, i2, i, f, f2, bubble.showInShade(), false, false);
    }

    public void logEntryPoint(boolean z, EntryPoint entryPoint, String str) {
        Event bubbleBarUiEvent = z ? BubbleLoggerExt.toBubbleBarUiEvent(entryPoint) : BubbleLoggerExt.toFloatingBubblesUiEvent(entryPoint);
        if (bubbleBarUiEvent != null) {
            this.mUiEventLogger.log(bubbleBarUiEvent, 0, str);
        }
    }

    public void logOverflowAdd(Bubble bubble, boolean z, int i) {
        if (z) {
            if (i == 2) {
                log(bubble, Event.BUBBLE_BAR_OVERFLOW_ADD_AGED);
            }
        } else if (i == 2) {
            log(bubble, Event.BUBBLE_OVERFLOW_ADD_AGED);
        } else if (i == 1) {
            log(bubble, Event.BUBBLE_OVERFLOW_ADD_USER_GESTURE);
        } else if (i == 15) {
            log(bubble, Event.BUBBLE_OVERFLOW_RECOVER);
        }
    }

    public void logShowOverflow(String str, int i) {
        this.mUiEventLogger.log(Event.BUBBLE_OVERFLOW_SELECTED, i, str);
    }

    public void logStackOverflowRemove(Bubble bubble, int i) {
        if (i == 5) {
            log(bubble, Event.BUBBLE_OVERFLOW_REMOVE_CANCEL);
            return;
        }
        if (i == 9) {
            log(bubble, Event.BUBBLE_OVERFLOW_REMOVE_GROUP_CANCEL);
        } else if (i == 7) {
            log(bubble, Event.BUBBLE_OVERFLOW_REMOVE_NO_LONGER_BUBBLE);
        } else if (i == 4) {
            log(bubble, Event.BUBBLE_OVERFLOW_REMOVE_BLOCKED);
        }
    }

    public void logStackUiChanged(String str, int i, int i2, float f, float f2) {
        FrameworkStatsLog.write(149, str, (String) null, 0, 0, i2, i, f, f2, false, false, false);
    }

    public void logWithSessionId(UiEventLogger.UiEventEnum uiEventEnum, String str, InstanceId instanceId) {
        this.mUiEventLogger.logWithInstanceId(uiEventEnum, 0, str, instanceId);
    }

    public void log(UiEventLogger.UiEventEnum uiEventEnum) {
        this.mUiEventLogger.log(uiEventEnum);
    }
}
