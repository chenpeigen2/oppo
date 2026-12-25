package com.heytap.mcs.extend.hangviews;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.heytap.mcs.extend.hangviews.config.GroupNotificationHangViewsConfig;
import com.heytap.mcs.extend.hangviews.config.GroupNotificationHangViewsItemConfig;
import com.heytap.mcs.extend.hangviews.config.HangViewsConfigRepository;
import com.heytap.mcs.extend.hangviews.core.GroupNotificationHangViewsManager;
import com.heytap.mcs.extend.hangviews.core.GroupNotificationHangViewsManager$$ExternalSyntheticLambda0;
import com.heytap.mcs.extend.hangviews.decision.HangViewsGroupAnalyzer;
import com.heytap.mcs.extend.hangviews.history.GroupNotificationHangViewsShowInfo;
import com.heytap.mcs.extend.hangviews.history.GroupNotificationHistoryInfo;
import com.heytap.mcs.extend.hangviews.history.HangViewsHistoryStore;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;
import com.heytap.mcs.extend.hangviews.util.HangViewsWorker;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class GroupNotificationApi {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CallBack {
        Pair<String, String> getGroupAppAndChannelName(String str);

        void onGroupButtonAdd(String str, ButtonInfo buttonInfo, ButtonInfo buttonInfo2, String str2);

        void onGroupButtonRemove(String str);

        void onMcsDataReport(String str, String str2, Map<String, String> map);

        void onMcsLog(int i, String str, String str2);

        void onSilentDialogShow(String str, String str2, String str3);
    }

    public void bindMcsCallBack(CallBack callBack) {
        GroupNotificationHangViewsManager.getInstance().callBack = callBack;
        HangViewsLog.logCallBack = callBack;
    }

    public void init(Context context) {
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = GroupNotificationHangViewsManager.getInstance();
        if (context == null) {
            groupNotificationHangViewsManager.getClass();
            HangViewsLog.w("init ignored, context is null");
            return;
        }
        if (groupNotificationHangViewsManager.initialized.compareAndSet(false, true)) {
            groupNotificationHangViewsManager.appContext = context.getApplicationContext();
            if (!Looper.getMainLooper().isCurrentThread()) {
                groupNotificationHangViewsManager.historyStore = new HangViewsHistoryStore(groupNotificationHangViewsManager.appContext);
                groupNotificationHangViewsManager.configRepository = new HangViewsConfigRepository(groupNotificationHangViewsManager.appContext);
                HangViewsLog.d("init done");
            } else {
                GroupNotificationHangViewsManager$$ExternalSyntheticLambda0 groupNotificationHangViewsManager$$ExternalSyntheticLambda0 = new GroupNotificationHangViewsManager$$ExternalSyntheticLambda0();
                groupNotificationHangViewsManager$$ExternalSyntheticLambda0.f$0 = groupNotificationHangViewsManager;
                VarHandle.storeStoreFence();
                ((ThreadPoolExecutor) HangViewsWorker.EXECUTOR).execute(groupNotificationHangViewsManager$$ExternalSyntheticLambda0);
            }
        }
    }

    public void onLocaleChange() {
        ArrayList arrayList;
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = GroupNotificationHangViewsManager.getInstance();
        if (groupNotificationHangViewsManager.notReady()) {
            return;
        }
        HangViewsLog.d("onLocaleChange");
        HangViewsHistoryStore hangViewsHistoryStore = groupNotificationHangViewsManager.historyStore;
        synchronized (hangViewsHistoryStore) {
            arrayList = new ArrayList(hangViewsHistoryStore.showingByGroupKey.values());
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            GroupNotificationHangViewsShowInfo groupNotificationHangViewsShowInfo = (GroupNotificationHangViewsShowInfo) arrayList.get(i);
            String str = groupNotificationHangViewsShowInfo.appName;
            String str2 = groupNotificationHangViewsShowInfo.channelName;
            String str3 = groupNotificationHangViewsShowInfo.groupKey;
            Pair<String, String> groupAppAndChannelName = null;
            if (groupNotificationHangViewsManager.callBack != null && !TextUtils.isEmpty(str3)) {
                try {
                    groupAppAndChannelName = groupNotificationHangViewsManager.callBack.getGroupAppAndChannelName(str3);
                } catch (Exception e) {
                    HangViewsLog.w("getGroupAppAndChannelName failed, use cache: " + e.getMessage());
                }
            }
            if (groupAppAndChannelName != null) {
                if (!TextUtils.isEmpty((CharSequence) groupAppAndChannelName.first)) {
                    str = (String) groupAppAndChannelName.first;
                }
                if (!TextUtils.isEmpty((CharSequence) groupAppAndChannelName.second)) {
                    str2 = (String) groupAppAndChannelName.second;
                }
            }
            groupNotificationHangViewsManager.show(groupNotificationHangViewsShowInfo.packageName, groupNotificationHangViewsShowInfo.groupKey, groupNotificationHangViewsShowInfo.channelId, str, str2, groupNotificationHangViewsShowInfo.showTime, false);
            i = i2;
        }
    }

    public void onSilentGroupDone(String str, String str2, String str3) {
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = GroupNotificationHangViewsManager.getInstance();
        if (groupNotificationHangViewsManager.notReady()) {
            return;
        }
        HangViewsLog.d("onSilentGroupDone pkg=" + str + " group=" + str2);
        groupNotificationHangViewsManager.hide(str2);
    }

    public void updateNotificationGroupMcs(String str, String str2, boolean z, List<StatusBarNotification> list, String str3, String str4, boolean z2) {
        GroupNotificationHangViewsItemConfig groupNotificationHangViewsItemConfig;
        boolean z3;
        int i;
        int i2;
        long j;
        int size;
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = GroupNotificationHangViewsManager.getInstance();
        if (groupNotificationHangViewsManager.notReady()) {
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            HangViewsLog.w("update ignored, groupKey empty");
            return;
        }
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("update group=", str4, " pkg=", str3, " isAdd=");
        sbM.append(z2);
        sbM.append(" size=");
        BluetoothUtils$$ExternalSyntheticOutline0.m(list == null ? -1 : list.size(), " appName=", str, " channelName=", sbM);
        sbM.append(str2);
        sbM.append(" isSilent=");
        sbM.append(z);
        HangViewsLog.d(sbM.toString());
        if (list == null || list.isEmpty() || HangViewsGroupAnalyzer.countContentNotifications(list) <= 0) {
            groupNotificationHangViewsManager.hide(str4);
            return;
        }
        if (z) {
            HangViewsLog.d("decide HIDE reason=channel_silent group=" + str4);
            groupNotificationHangViewsManager.hide(str4);
            return;
        }
        GroupNotificationHangViewsConfig config = groupNotificationHangViewsManager.configRepository.getConfig();
        String str5 = null;
        if (config == null || config.itemConfigs == null || str3 == null) {
            groupNotificationHangViewsItemConfig = null;
        } else {
            GroupNotificationHangViewsItemConfig[] groupNotificationHangViewsItemConfigArr = config.itemConfigs;
            int length = groupNotificationHangViewsItemConfigArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                groupNotificationHangViewsItemConfig = groupNotificationHangViewsItemConfigArr[i3];
                if (groupNotificationHangViewsItemConfig != null && str3.equals(groupNotificationHangViewsItemConfig.packageName)) {
                    break;
                }
            }
            groupNotificationHangViewsItemConfig = null;
        }
        if (groupNotificationHangViewsItemConfig == null) {
            HangViewsLog.d("decide HIDE reason=not_whitelisted group=" + str4);
            groupNotificationHangViewsManager.hide(str4);
            return;
        }
        Iterator<StatusBarNotification> it = list.iterator();
        String str6 = null;
        StatusBarNotification statusBarNotification = null;
        while (true) {
            if (!it.hasNext()) {
                str5 = str6;
                break;
            }
            StatusBarNotification next = it.next();
            if (next != null && (next.getNotification() == null || (next.getNotification().flags & 512) == 0)) {
                String channelId = next.getNotification() == null ? null : next.getNotification().getChannelId();
                if (TextUtils.isEmpty(channelId)) {
                    HangViewsLog.w("resolveSameChannelId current isEmpty");
                    break;
                }
                if (str6 != null) {
                    if (!str6.equals(channelId)) {
                        HangViewsLog.d("resolveSameChannelId id=" + statusBarNotification.getId() + ",channelId=" + str6 + ", id=" + next.getId() + ",current=" + channelId);
                        break;
                    }
                } else {
                    statusBarNotification = next;
                    str6 = channelId;
                }
            }
        }
        if (str5 != null) {
            List list2 = groupNotificationHangViewsItemConfig.newChannelWhitelist;
            if (list2 == null || !list2.contains(str5)) {
                List list3 = groupNotificationHangViewsItemConfig.newChannelBlacklist;
                z3 = (list3 == null || !list3.contains(str5)) ? groupNotificationHangViewsItemConfig.otherEnabled : false;
            } else {
                z3 = true;
            }
            if (z3) {
                int iCountContentNotifications = HangViewsGroupAnalyzer.countContentNotifications(list);
                if (iCountContentNotifications < groupNotificationHangViewsItemConfig.minNumber) {
                    StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iCountContentNotifications, "decide HIDE reason=group_count_below_min group=", str4, " count=", " minNumber=");
                    sbM4621m.append(groupNotificationHangViewsItemConfig.minNumber);
                    HangViewsLog.d(sbM4621m.toString());
                    groupNotificationHangViewsManager.hide(str4);
                    return;
                }
                if (groupNotificationHangViewsManager.historyStore.findByGroup(str4) != null) {
                    StringBuilder sbM4621m2 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iCountContentNotifications, "decide KEEP reason=already_showing group=", str4, " count=", " channel=");
                    sbM4621m2.append(str5);
                    HangViewsLog.d(sbM4621m2.toString());
                    GroupNotificationHangViewsShowInfo groupNotificationHangViewsShowInfoFindByGroup = groupNotificationHangViewsManager.historyStore.findByGroup(str4);
                    groupNotificationHangViewsManager.show(str3, str4, str5, str, str2, groupNotificationHangViewsShowInfoFindByGroup == null ? System.currentTimeMillis() : groupNotificationHangViewsShowInfoFindByGroup.showTime, false);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i4 = config.deviceTotalAmount;
                HangViewsHistoryStore hangViewsHistoryStore = groupNotificationHangViewsManager.historyStore;
                synchronized (hangViewsHistoryStore) {
                    i = 0;
                    for (GroupNotificationHistoryInfo groupNotificationHistoryInfo : hangViewsHistoryStore.historyByPackage.values()) {
                        long j2 = groupNotificationHistoryInfo.latestShowTime;
                        i += (j2 == 0 || !HangViewsHistoryStore.isSameNaturalDay(j2, jCurrentTimeMillis)) ? 0 : groupNotificationHistoryInfo.showCount;
                    }
                }
                if (i >= i4) {
                    StringBuilder sbM4621m3 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "decide HIDE reason=device_daily_limit group=", str4, " deviceShownToday=", " deviceDailyLimit=");
                    sbM4621m3.append(i4);
                    HangViewsLog.d(sbM4621m3.toString());
                    groupNotificationHangViewsManager.hide(str4);
                    return;
                }
                HangViewsHistoryStore hangViewsHistoryStore2 = groupNotificationHangViewsManager.historyStore;
                synchronized (hangViewsHistoryStore2) {
                    GroupNotificationHistoryInfo groupNotificationHistoryInfo2 = (GroupNotificationHistoryInfo) hangViewsHistoryStore2.historyByPackage.get(str3);
                    if (groupNotificationHistoryInfo2 == null) {
                        i2 = 0;
                    } else {
                        long j3 = groupNotificationHistoryInfo2.latestShowTime;
                        i2 = (j3 == 0 || !HangViewsHistoryStore.isSameNaturalDay(j3, jCurrentTimeMillis)) ? 0 : groupNotificationHistoryInfo2.showCount;
                    }
                }
                if (i2 >= groupNotificationHangViewsItemConfig.countOneDay) {
                    StringBuilder sbM4621m4 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i2, "decide HIDE reason=app_daily_limit group=", str4, " appShownToday=", " appDailyLimit=");
                    sbM4621m4.append(groupNotificationHangViewsItemConfig.countOneDay);
                    HangViewsLog.d(sbM4621m4.toString());
                    groupNotificationHangViewsManager.hide(str4);
                    return;
                }
                HangViewsHistoryStore hangViewsHistoryStore3 = groupNotificationHangViewsManager.historyStore;
                synchronized (hangViewsHistoryStore3) {
                    GroupNotificationHistoryInfo groupNotificationHistoryInfo3 = (GroupNotificationHistoryInfo) hangViewsHistoryStore3.historyByPackage.get(str3);
                    j = groupNotificationHistoryInfo3 == null ? 0L : groupNotificationHistoryInfo3.latestShowTime;
                }
                if (jCurrentTimeMillis - j < groupNotificationHangViewsItemConfig.duration * 1000) {
                    StringBuilder sbM2 = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(j, "decide HIDE reason=interval_not_reached group=", str4, " lastAppShowTime=");
                    sbM2.append(" intervalSeconds=");
                    sbM2.append(groupNotificationHangViewsItemConfig.duration);
                    HangViewsLog.d(sbM2.toString());
                    groupNotificationHangViewsManager.hide(str4);
                    return;
                }
                HangViewsHistoryStore hangViewsHistoryStore4 = groupNotificationHangViewsManager.historyStore;
                synchronized (hangViewsHistoryStore4) {
                    size = hangViewsHistoryStore4.showingByGroupKey.size();
                }
                int i5 = config.deviceTotalHangAmount;
                if (size >= i5) {
                    StringBuilder sbM4621m5 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(size, "decide HIDE reason=concurrent_hang_limit group=", str4, " showingHangCount=", " concurrentHangLimit=");
                    sbM4621m5.append(i5);
                    HangViewsLog.d(sbM4621m5.toString());
                    groupNotificationHangViewsManager.hide(str4);
                    return;
                }
                StringBuilder sbM4621m6 = ConstraintSet$$ExternalSyntheticOutline0.m4621m(iCountContentNotifications, "decide SHOW reason=all_conditions_met group=", str4, " count=", " channel=");
                sbM4621m6.append(str5);
                sbM4621m6.append(" channelName=");
                sbM4621m6.append(str2);
                HangViewsLog.d(sbM4621m6.toString());
                groupNotificationHangViewsManager.show(str3, str4, str5, str, str2, jCurrentTimeMillis, true);
                return;
            }
        }
        HangViewsLog.d("decide HIDE reason=channel_not_in_config group=" + str4 + " channel=" + str5);
        groupNotificationHangViewsManager.hide(str4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ButtonInfo {
        public PendingIntent intent;
        public String name;

        public ButtonInfo(String str, PendingIntent pendingIntent) {
            this.name = str;
            this.intent = pendingIntent;
        }

        public ButtonInfo() {
        }
    }
}
