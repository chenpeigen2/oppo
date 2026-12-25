package com.heytap.mcs.extend.hangviews.action;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.R;
import com.heytap.mcs.extend.hangviews.HangViewsConstants;
import com.heytap.mcs.extend.hangviews.core.GroupNotificationHangViewsManager;
import com.heytap.mcs.extend.hangviews.history.GroupNotificationHangViewsShowInfo;
import com.heytap.mcs.extend.hangviews.report.HangViewsReporter;
import com.heytap.mcs.extend.hangviews.util.HangViewsCopy;
import com.heytap.mcs.extend.hangviews.util.HangViewsLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class HangViewsActionReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("pkg");
        String stringExtra2 = intent.getStringExtra("group_key");
        String stringExtra3 = intent.getStringExtra("channel_id");
        String action = intent.getAction();
        HangViewsLog.d("click action=" + action + " group=" + stringExtra2);
        action.getClass();
        if (!action.equals(HangViewsConstants.ACTION_SILENT)) {
            if (action.equals(HangViewsConstants.ACTION_KEEP)) {
                GroupNotificationHangViewsManager groupNotificationHangViewsManager = GroupNotificationHangViewsManager.getInstance();
                if (groupNotificationHangViewsManager.notReady()) {
                    return;
                }
                HangViewsReporter.report(groupNotificationHangViewsManager.callBack, HangViewsConstants.GROUP_PUSH_CLICK, stringExtra, stringExtra2, stringExtra3, HangViewsConstants.SECONDARY_BUTTON_1);
                groupNotificationHangViewsManager.hide(stringExtra2);
                return;
            }
            return;
        }
        GroupNotificationHangViewsManager groupNotificationHangViewsManager2 = GroupNotificationHangViewsManager.getInstance();
        if (groupNotificationHangViewsManager2.notReady()) {
            return;
        }
        HangViewsReporter.report(groupNotificationHangViewsManager2.callBack, HangViewsConstants.GROUP_PUSH_CLICK, stringExtra, stringExtra2, stringExtra3, HangViewsConstants.SECONDARY_BUTTON_2);
        GroupNotificationHangViewsShowInfo groupNotificationHangViewsShowInfoFindByGroup = groupNotificationHangViewsManager2.historyStore.findByGroup(stringExtra2);
        String str = groupNotificationHangViewsShowInfoFindByGroup == null ? null : groupNotificationHangViewsShowInfoFindByGroup.appName;
        if (str == null) {
            str = "";
        }
        String str2 = groupNotificationHangViewsShowInfoFindByGroup != null ? groupNotificationHangViewsShowInfoFindByGroup.channelName : null;
        String str3 = str2 != null ? str2 : "";
        groupNotificationHangViewsManager2.hide(stringExtra2);
        String strText = HangViewsCopy.text(groupNotificationHangViewsManager2.appContext, R.string.mcs_extend_hang_views_dialog_title, str);
        String strText2 = HangViewsCopy.text(groupNotificationHangViewsManager2.appContext, R.string.mcs_extend_hang_views_dialog_content, str, str3);
        if (groupNotificationHangViewsManager2.callBack != null) {
            groupNotificationHangViewsManager2.callBack.onSilentDialogShow(stringExtra2, strText, strText2);
            HangViewsReporter.report(groupNotificationHangViewsManager2.callBack, HangViewsConstants.SILENT_POPUP_WINDOW_SHOW, stringExtra, stringExtra2, stringExtra3, null);
        }
    }
}
