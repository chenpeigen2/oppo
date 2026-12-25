package com.oplus.systemui.statusbar.util;

import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.pantanal.seedling.convertor.JsonToSeedlingCardOptionsConvertor;
import com.oplus.systemui.statusbar.notification.keymagicservice.KeyBaseController;
import com.oplus.systemui.util.NotificationUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationStatisticUtil$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationEntry f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String string;
        boolean z;
        StatusBarNotification statusBarNotification;
        String str2;
        String str3;
        NotificationEntry notificationEntry = this.f$0;
        Context context = this.f$1;
        int i = this.f$2;
        if (notificationEntry != null && notificationEntry.getSbn() != null) {
            if (NotificationStatisticUtil.getNotificationData(notificationEntry.getSbn()) == null) {
                boolean zShouldVibrate = notificationEntry.getChannel() != null ? notificationEntry.getChannel().shouldVibrate() : false;
                StatusBarNotification sbn = notificationEntry.getSbn();
                int importance = notificationEntry.getImportance();
                if (sbn != null) {
                    boolean z2 = ((NotificationManager) context.getSystemService("notification")).getZenMode() != 0;
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "notification post:" + NotificationStatisticUtil.getNotificationKey(sbn));
                    }
                    String strConvertSbState2Location = NotificationStatisticUtil.convertSbState2Location(i);
                    HashMap map = new HashMap();
                    map.put("pkg", sbn.getPackageName());
                    map.put("channel_id", sbn.getNotification().getChannelId());
                    map.put("channel_name", "");
                    map.put("post_screen_orientation", NotificationStatisticUtil.getScreenOrientation(context));
                    map.put(IssueRecordingService.EXTRA_NOTIFICATION_ID, String.valueOf(sbn.getId()));
                    if ("android".equals(sbn.getOpPkg())) {
                        str = LogUtil.TAG_NOTIFICATION;
                        string = sbn.getNotification().extras.getString("msgId", "");
                    } else {
                        str = LogUtil.TAG_NOTIFICATION;
                        string = null;
                    }
                    map.put("push_id", string);
                    boolean z3 = zShouldVibrate;
                    map.put("resident_notification", String.valueOf(NotificationStatisticUtil.isResidentNotification(sbn)));
                    map.put("post_time", NotificationStatisticUtil.formatDate(sbn.getPostTime()));
                    map.put("update_times", "0");
                    map.put("display_location", strConvertSbState2Location);
                    NotificationStatisticUtil.sNotifications.put(NotificationStatisticUtil.getNotificationKey(sbn), map);
                    Map notificationData = NotificationStatisticUtil.getNotificationData(sbn);
                    if (notificationData != null) {
                        notificationData.put("post_time_epoch", String.valueOf(System.currentTimeMillis()));
                        z = z2;
                        statusBarNotification = sbn;
                        NotificationStatisticUtil.initNearestEventField("nearest_screen_off_epoch", notificationData, "nearest_screen_off_to_post_time", NotificationStatisticUtil.sLastScreenOffTimeMs);
                        NotificationStatisticUtil.initNearestEventField("nearest_panel_broadcast_epoch", notificationData, "nearest_panel_broadcast_to_post_time", NotificationStatisticUtil.sLastPanelBroadcastTimeMs);
                        NotificationStatisticUtil.initNearestEventField("nearest_clear_all_epoch", notificationData, "nearest_clear_all_click_to_post_time", NotificationStatisticUtil.sLastClearAllClickTimeMs);
                        NotificationStatisticUtil.initNearestEventField("nearest_panel_collapse_epoch", notificationData, "nearest_panel_collapse_to_post_time", NotificationStatisticUtil.sLastPanelCollapseTimeMs);
                    } else {
                        z = z2;
                        statusBarNotification = sbn;
                    }
                    NotificationStatisticUtil.sPostSliderTimes.put(NotificationStatisticUtil.getNotificationKey(statusBarNotification), NotificationStatisticUtil.sDownExpansionTime + "_" + NotificationStatisticUtil.sUpCollapseTime);
                    if (!statusBarNotification.getNotification().isGroupSummary()) {
                        HashMap map2 = new HashMap(map);
                        String appNameByPkgName = AppInfoUtil.getAppNameByPkgName(context, statusBarNotification.getPackageName());
                        map2.put("user_id", String.valueOf(statusBarNotification.getUser().getIdentifier()));
                        map2.put(KeyBaseController.MAGIC_KEY_APP_NAME, appNameByPkgName);
                        map2.put("group_key", statusBarNotification.getNotification().getGroup());
                        map2.put("pkg", statusBarNotification.getPackageName());
                        map2.put("channel_name", "");
                        map2.put("is_top", NotificationUtil.getForceTop(statusBarNotification));
                        map2.put("is_unfold", NotificationUtil.getForceExpand(statusBarNotification));
                        map2.put("notification_type", NotificationStatisticUtil.getNotificationType(statusBarNotification));
                        map2.put("push_notification_type", NotificationStatisticUtil.getOpushNotificationType(statusBarNotification));
                        map2.put("grouped", String.valueOf(statusBarNotification.isGroup()));
                        map2.put("notification_source", MCSUtil.isMCSPkg(statusBarNotification.getPackageName(), statusBarNotification.getOpPkg()) ? "opush" : "local");
                        map2.put("channel_id", statusBarNotification.getNotification().getChannelId());
                        map2.put(IssueRecordingService.EXTRA_NOTIFICATION_ID, String.valueOf(statusBarNotification.getId()));
                        map2.put("post_time", NotificationStatisticUtil.formatDate(statusBarNotification.getPostTime()));
                        map2.put("push_id", "android".equals(statusBarNotification.getOpPkg()) ? statusBarNotification.getNotification().extras.getString("msgId", "") : null);
                        map2.put(JsonToSeedlingCardOptionsConvertor.KEY_GRADE, String.valueOf(importance));
                        StatusBarNotification statusBarNotification2 = statusBarNotification;
                        map2.put("system_state", NotificationTrackHelper.getInstance().getSystemState(statusBarNotification2, z, z3));
                        map2.put("receiveTime", NotificationStatisticUtil.formatDate(System.currentTimeMillis()));
                        boolean zIsFilterTrackEvent = NotificationTrackHelper.getInstance().isFilterTrackEvent(context, statusBarNotification2);
                        if (LogUtil.getNormalDebug()) {
                            str2 = str;
                            str3 = "NotificationStatisticUtil";
                            LogUtil.d(str2, str3, "report:notification post new3 ->" + map2 + ", isFilter: " + zIsFilterTrackEvent);
                        } else {
                            str2 = str;
                            str3 = "NotificationStatisticUtil";
                        }
                        if (!"android.permission.cts.appthatrequestpermission".equals(appNameByPkgName) && !zIsFilterTrackEvent) {
                            String str4 = (String) map2.get("is_top");
                            if (!MCSUtil.isMCSPkg(statusBarNotification2) || TextUtils.isEmpty(str4) || !str4.equals(String.valueOf(0))) {
                                NotificationStatisticUtil.sNotificationPostCache.add(map2);
                                NotificationStatisticUtil.uploadData(context);
                            } else if (map2.isEmpty()) {
                                LogUtil.w(str2, str3, "onNotificationPostRealtime: no data");
                            } else {
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(str2, str3, "onNotificationPostRealtime->" + map2);
                                }
                                OplusTrackProxyUtil.onCommon(context, "20082", "notification_post", map2, OplusTrackProxyUtil.FLAG_SEND_TO_DCS);
                            }
                        }
                    }
                }
            } else {
                StatusBarNotification sbn2 = notificationEntry.getSbn();
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "notification update:" + NotificationStatisticUtil.getNotificationKey(sbn2));
                }
                Map notificationData2 = NotificationStatisticUtil.getNotificationData(sbn2);
                if (notificationData2 != null) {
                    try {
                        notificationData2.put("update_times", String.valueOf(Integer.parseInt((String) notificationData2.get("update_times")) + 1));
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "update notification failed:" + NotificationStatisticUtil.getNotificationKey(sbn2) + "->" + e.getMessage());
                        }
                    }
                } else if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "NotificationStatisticUtil", "notification has not posted,or removed:" + NotificationStatisticUtil.getNotificationKey(sbn2));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
