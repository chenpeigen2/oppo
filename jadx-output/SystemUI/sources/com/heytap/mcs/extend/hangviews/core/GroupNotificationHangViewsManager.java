package com.heytap.mcs.extend.hangviews.core;

import android.content.Context;
import android.text.TextUtils;
import com.android.systemui.R;
import com.heytap.mcs.extend.hangviews.GroupNotificationApi;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.heytap.mcs.extend.hangviews.action.HangViewsPendingIntents;
import com.heytap.mcs.extend.hangviews.config.HangViewsConfigRepository;
import com.heytap.mcs.extend.hangviews.history.GroupNotificationHangViewsShowInfo;
import com.heytap.mcs.extend.hangviews.history.HangViewsHistoryStore;
import com.heytap.mcs.extend.hangviews.report.HangViewsReporter;
import com.heytap.mcs.extend.hangviews.util.HangViewsCopy;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GroupNotificationHangViewsManager {
    public static final GroupNotificationHangViewsManager INSTANCE;
    public volatile Context appContext;
    public volatile GroupNotificationApi.CallBack callBack;
    public volatile HangViewsConfigRepository configRepository;
    public volatile HangViewsHistoryStore historyStore;
    public AtomicBoolean initialized;

    static {
        GroupNotificationHangViewsManager groupNotificationHangViewsManager = new GroupNotificationHangViewsManager();
        groupNotificationHangViewsManager.initialized = new AtomicBoolean(false);
        VarHandle.storeStoreFence();
        INSTANCE = groupNotificationHangViewsManager;
    }

    public static GroupNotificationHangViewsManager getInstance() {
        return INSTANCE;
    }

    public final void hide(String str) {
        HangViewsHistoryStore hangViewsHistoryStore = this.historyStore;
        synchronized (hangViewsHistoryStore) {
            if (str != null) {
                hangViewsHistoryStore.showingByGroupKey.remove(str);
            }
        }
        if (this.callBack == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.callBack.onGroupButtonRemove(str);
    }

    public final boolean notReady() {
        if (this.appContext != null && this.historyStore != null && this.configRepository != null) {
            return false;
        }
        HangViewsLog.w("manager not initialized, call init(Context) first");
        return true;
    }

    public final void show(String str, String str2, String str3, String str4, String str5, long j, boolean z) {
        String str6 = str4 == null ? "" : str4;
        String str7 = str5 == null ? "" : str5;
        Context context = this.appContext;
        String string = context == null ? "" : context.getString(R.string.mcs_extend_hang_views_button_keep);
        Context context2 = this.appContext;
        String string2 = context2 == null ? "" : context2.getString(R.string.mcs_extend_hang_views_button_silent);
        String strText = HangViewsCopy.text(this.appContext, R.string.mcs_extend_hang_views_button_guide, str6, str7);
        GroupNotificationApi.ButtonInfo buttonInfoButton = HangViewsPendingIntents.button(this.appContext, HangViewsConstants.ACTION_KEEP, string, str, str2, str3);
        GroupNotificationApi.ButtonInfo buttonInfoButton2 = HangViewsPendingIntents.button(this.appContext, HangViewsConstants.ACTION_SILENT, string2, str, str2, str3);
        if (this.callBack != null) {
            this.callBack.onGroupButtonAdd(str2, buttonInfoButton, buttonInfoButton2, strText);
        }
        HangViewsHistoryStore hangViewsHistoryStore = this.historyStore;
        if (!z) {
            synchronized (hangViewsHistoryStore) {
                if (str2 == null) {
                    return;
                }
                GroupNotificationHangViewsShowInfo groupNotificationHangViewsShowInfo = (GroupNotificationHangViewsShowInfo) hangViewsHistoryStore.showingByGroupKey.get(str2);
                if (groupNotificationHangViewsShowInfo == null) {
                    return;
                }
                groupNotificationHangViewsShowInfo.appName = str6;
                groupNotificationHangViewsShowInfo.channelName = str7;
                return;
            }
        }
        GroupNotificationHangViewsShowInfo groupNotificationHangViewsShowInfo2 = new GroupNotificationHangViewsShowInfo();
        groupNotificationHangViewsShowInfo2.groupKey = str2;
        groupNotificationHangViewsShowInfo2.packageName = str;
        groupNotificationHangViewsShowInfo2.channelId = str3;
        groupNotificationHangViewsShowInfo2.channelName = str7;
        groupNotificationHangViewsShowInfo2.appName = str6;
        groupNotificationHangViewsShowInfo2.showTime = j;
        synchronized (hangViewsHistoryStore) {
            if (str2 != null) {
                hangViewsHistoryStore.showingByGroupKey.put(str2, groupNotificationHangViewsShowInfo2);
                hangViewsHistoryStore.recordShow(j, str);
            }
        }
        HangViewsReporter.report(this.callBack, HangViewsConstants.GROUP_PUSH_ARRIVE, str, str2, str3, null);
    }
}
