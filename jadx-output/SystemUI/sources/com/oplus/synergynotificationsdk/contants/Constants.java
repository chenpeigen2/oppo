package com.oplus.synergynotificationsdk.contants;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class Constants {
    public static final String ACTION_ID = "actionId";
    public static final String KEY = "key";
    public static final String NOTIFICATION_ENTRY_KEY = "notificationKey";
    public static final String REPLY_MSG = "replyMsg";
    public static final String SYNERGY_NOTIFICATION_ACTION_CLICKED = "HeySynergy_Notification_Action_Clicked";
    public static final String SYNERGY_NOTIFICATION_ADD = "HeySynergy_Notification_Add";
    public static final String SYNERGY_NOTIFICATION_CLICKED = "HeySynergy_Notification_Clicked";
    public static final String SYNERGY_NOTIFICATION_CONSUMER_DELETE = "HeySynergy_Notification_Consumer_Delete";
    public static final String SYNERGY_NOTIFICATION_CONSUMER_DELETE_ALL = "HeySynergy_Notification_Consumer_Delete_All";
    public static final String SYNERGY_NOTIFICATION_CURRENT_USER_ID = "HeySynergy_Notification_Current_UserId";
    public static final String SYNERGY_NOTIFICATION_DELETE = "HeySynergy_Notification_Delete";
    public static final String SYNERGY_NOTIFICATION_ERROR = "HeySynergy_Notification_Error";
    public static final String SYNERGY_NOTIFICATION_HEADS_UP_UNPINNED = "HeySynergy_Notification_Heads_Up_Unpinned";
    public static final String SYNERGY_NOTIFICATION_NOTIFY_ALIVE = "HeySynergy_Notification_Notify_alive";
    public static final String SYNERGY_NOTIFICATION_REPLAY_MESSAGE = "HeySynergy_Notification_Reply_Message";
    public static final String SYNERGY_NOTIFICATION_UPDATE_RANKING = "HeySynergy_Notification_Update_ranking";
    public static final String SYNERGY_NOTIFICATION_USER_CHANGED = "HeySynergy_Notification_User_Changed";
    public static final String TOPIC_Publisher_SYNERGY_PADCONNECT_NOTIFICATION_SYNC = "Oplus_HeySynergy_PadConnect_SyncNotification_Publisher";
    public static final String TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC = "Oplus_HeySynergy_PcConnect_SyncNotification_Publisher";
    public static final String TOPIC_Subscriber_SYNERGY_PADCONNECT_NOTIFICATION_SYNC = "Oplus_HeySynergy_PadConnect_SyncNotification_Subscriber";
    public static final String TOPIC_Subscriber_SYNERGY_PCCONNECT_NOTIFICATION_SYNC = "Oplus_HeySynergy_PcConnect_SyncNotification_Subscriber";
    public static final String VALUE = "value";
    public static final Constants INSTANCE = new Constants();
    private static final Set<String> NOTIFICATION_SYNC_PACKAGE_BLACKLIST = SetsKt__SetsKt.setOf((Object[]) new String[]{"com.oplus.olc", "com.oplus.logkit", "com.oplus.logtrial", "com.github.metacubex.clash.meta"});

    public final Set<String> getNOTIFICATION_SYNC_PACKAGE_BLACKLIST() {
        return NOTIFICATION_SYNC_PACKAGE_BLACKLIST;
    }
}
