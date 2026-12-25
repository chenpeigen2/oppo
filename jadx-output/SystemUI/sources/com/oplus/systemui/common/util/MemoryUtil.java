package com.oplus.systemui.common.util;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.proxy.AodSettingsValueProxy;
import com.oplus.systemui.keyguard.oneshot.OneShotObserver;
import com.oplusos.systemui.common.util.memory.BaseUtil;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class MemoryUtil extends BaseUtil {
    public static void dumpKeyguard(Context context, PrintWriter printWriter) {
        try {
            printWriter.println("\nDump Keyguard");
            ContentResolver contentResolver = context.getContentResolver();
            printWriter.println("isDefaultKeyguard=" + KeyguardUtils.Companion.isDefaultKeyguardInSettings(context) + " / whichPkg=" + Settings.System.getString(contentResolver, KeyguardUtils.OPLUS_CUSTOMIZE_UNLOCK_CHANGE_PKG));
            printWriter.println("THEME of Keyguard, System-Settings=" + Settings.System.getString(contentResolver, "persist.sys.oppo.theme_uuid") + ", Secure-Settings=" + Settings.Secure.getString(contentResolver, "persist.sys.oppo.theme_uuid"));
            printWriter.println("PICTORIAL of Keyguard, main-switch=" + Settings.System.getInt(contentResolver, "oplus_customize_pictorial_apply", -1) + ", auto_play-switch=" + Settings.System.getInt(contentResolver, OneShotObserver.KEY_PICTORIAL_AUTO_PLAY, -1));
            StringBuilder sb = new StringBuilder("AOD of Keyguard, enable=");
            int i = 0;
            boolean z = true;
            if (AodSettingsValueProxy.getAodSwitchEnable(context) != 1) {
                z = false;
            }
            sb.append(z);
            printWriter.println(sb.toString());
            printWriter.println("");
            ArrayList arrayList = new ArrayList();
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((KeyguardViewMediator) obj).dump(printWriter, null);
            }
        } catch (Exception e) {
            Log.e("BaseUtil", "dumpKeyguard: Exception ", e);
        }
    }

    public static void dumpNotification(Context context, PrintWriter printWriter) {
        StatusBarNotification[] activeNotifications;
        try {
            printWriter.println("Dump Notification");
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null && (activeNotifications = notificationManager.getActiveNotifications()) != null) {
                printWriter.println("Active notifications amount : " + activeNotifications.length);
            }
            BaseUtil.countInstancesForClass(printWriter, NotificationEntry.class);
            printWriter.println("");
        } catch (Exception e) {
            Log.e("BaseUtil", "dumpNotification: Exception ", e);
        }
    }
}
