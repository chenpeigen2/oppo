package com.oplus.systemui.statusbar.notification.customcard.popupmenu;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.ViewGroup;
import com.android.systemui.plugins.custom.CustomRowEntry;
import com.android.systemui.plugins.custom.CustomRowMenuData;
import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRowControllerManager;
import com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenu;
import com.oplus.systemui.statusbar.notification.helper.SmallAppHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.AppInfoUtil;
import com.oplusos.systemui.common.utils.OplusMultiAppUtils;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCustomPopupMenuImpl implements OplusCustomPopupMenu {
    private static final String ACTION_CUSTOM_NOTIFICATION_ACTION_CLOCE_ONCE_CLICK = "oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_CLOCE_ONCE_CLICK";
    private static final String ACTION_CUSTOM_NOTIFICATION_ACTION_SETTING_CLICK = "oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK";
    public static final Companion Companion = new Companion();
    private static final String EXTRA_APP_NAME = "app_name";
    private static final String EXTRA_CHANNEL_ID = "channel_id";
    private static final String EXTRA_IS_SMALL_APP = "small_app";
    private static final String EXTRA_PKG_NAME = "pkg_name";
    private static final String EXTRA_UID = "uid";
    private static final String TAG = "OplusCustomPopupMenuImpl";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusCustomPopupMenuImpl(Context context) {
        this.context = context;
    }

    @Override // com.oplus.systemui.statusbar.notification.customcard.popupmenu.OplusCustomPopupMenu
    public void performItemAction(ViewGroup viewGroup, CustomRowEntry customRowEntry, OplusCustomPopupMenu.MenuItem menuItem, StatusBarNotification statusBarNotification, Function0 function0, int i, String str) throws PendingIntent.CanceledException {
        String multiAppName;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusCustomPopupMenuImpl-->".concat("onClick: position = " + i + ", statisticsEvent=" + str));
        }
        List<CustomRowMenuData> popupMenuList = customRowEntry.getPopupMenuList();
        if (popupMenuList != null) {
            PendingIntent itemClickIntent = popupMenuList.get(i - 1).getItemClickIntent();
            if (statusBarNotification == null) {
                if (str != null) {
                    Intent intent = itemClickIntent.getIntent();
                    intent.putExtra("actionType", OplusCustomRowControllerManager.ACTION_TYPE_LEFT_SWIPE);
                    itemClickIntent = PendingIntent.getBroadcast(this.context, (int) System.currentTimeMillis(), intent, 67108864);
                }
                itemClickIntent.send();
                return;
            }
            Intent intent2 = itemClickIntent.getIntent();
            if ("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_SETTING_CLICK".equals(intent2.getAction())) {
                String channelId = statusBarNotification.getNotification().getChannelId();
                if (channelId == null) {
                    channelId = "miscellaneous";
                }
                SmallAppHelper.Companion companion = SmallAppHelper.Companion;
                boolean zIsSmallApp = companion.isSmallApp(statusBarNotification);
                String smallAppPkg = zIsSmallApp ? companion.getSmallAppPkg(statusBarNotification) : statusBarNotification.getPackageName();
                if (zIsSmallApp) {
                    multiAppName = companion.getSmallAppName(statusBarNotification);
                } else {
                    Context context = this.context;
                    String packageName = statusBarNotification.getPackageName();
                    int uid = statusBarNotification.getUid();
                    Set set = AppInfoUtil.BLACK_DND_PACKAGES;
                    multiAppName = OplusMultiAppUtils.isOplusMultiAppUser(Integer.valueOf(UserHandle.getUserId(uid))) ? OplusMultiAppUtils.getMultiAppName(Integer.valueOf(UserHandle.getUserId(uid)), packageName) : AppInfoUtil.getAppNameByPkgName(context, packageName);
                }
                intent2.putExtra("channel_id", channelId);
                intent2.putExtra(EXTRA_IS_SMALL_APP, zIsSmallApp);
                intent2.putExtra(EXTRA_PKG_NAME, smallAppPkg);
                intent2.putExtra("app_name", multiAppName);
                intent2.putExtra("uid", statusBarNotification.getUid());
            } else if (ACTION_CUSTOM_NOTIFICATION_ACTION_CLOCE_ONCE_CLICK.equals(intent2.getAction()) && function0 != null) {
                function0.invoke();
            }
            if (str != null) {
                intent2.putExtra("actionType", OplusCustomRowControllerManager.ACTION_TYPE_LEFT_SWIPE);
            }
            PendingIntent.getBroadcast(this.context, (int) System.currentTimeMillis(), intent2, 67108864).send();
        }
    }
}
