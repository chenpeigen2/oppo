package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotifCollectionLoggerKt {
    private static final String TAG = "NotifCollection";

    public static final String cancellationReasonDebugString(int i) {
        String str;
        if (i != 100) {
            switch (i) {
                case -1:
                    str = "REASON_NOT_CANCELED";
                    break;
                case 0:
                    str = "REASON_UNKNOWN";
                    break;
                case 1:
                    str = "REASON_CLICK";
                    break;
                case 2:
                    str = "REASON_CANCEL";
                    break;
                case 3:
                    str = "REASON_CANCEL_ALL";
                    break;
                case 4:
                    str = "REASON_ERROR";
                    break;
                case 5:
                    str = "REASON_PACKAGE_CHANGED";
                    break;
                case 6:
                    str = "REASON_USER_STOPPED";
                    break;
                case 7:
                    str = "REASON_PACKAGE_BANNED";
                    break;
                case 8:
                    str = "REASON_APP_CANCEL";
                    break;
                case 9:
                    str = "REASON_APP_CANCEL_ALL";
                    break;
                case 10:
                    str = "REASON_LISTENER_CANCEL";
                    break;
                case 11:
                    str = "REASON_LISTENER_CANCEL_ALL";
                    break;
                case 12:
                    str = "REASON_GROUP_SUMMARY_CANCELED";
                    break;
                case 13:
                    str = "REASON_GROUP_OPTIMIZATION";
                    break;
                case 14:
                    str = "REASON_PACKAGE_SUSPENDED";
                    break;
                case 15:
                    str = "REASON_PROFILE_TURNED_OFF";
                    break;
                case 16:
                    str = "REASON_UNAUTOBUNDLED";
                    break;
                case 17:
                    str = "REASON_CHANNEL_BANNED";
                    break;
                case 18:
                    str = "REASON_SNOOZED";
                    break;
                case 19:
                    str = "REASON_TIMEOUT";
                    break;
                case 20:
                    str = "REASON_CHANNEL_REMOVED";
                    break;
                case 21:
                    str = "REASON_CLEAR_DATA";
                    break;
                case 22:
                    str = "REASON_ASSISTANT_CANCEL";
                    break;
                default:
                    str = "unknown";
                    break;
            }
        } else {
            str = "REASON_RANKING_INCONSISTENT";
        }
        return i + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str;
    }
}
