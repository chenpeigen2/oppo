package com.oplusos.systemui.common.utils;

import android.app.ActivityManager;
import android.app.OplusActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.view.OplusWindowManager;
import com.android.systemui.statusbar.notification.helper.StudyCenterHelper;
import com.oplusos.systemui.common.observer.ChildrenModeObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class Util {
    public static final Uri ROM_UPDATE_CONTENT_URI = Uri.parse("content://com.oplus.romupdate.provider.db/update_list");

    public static String getCurrentTopActivityNameInActivityStack() {
        ComponentName topActivityComponentName;
        try {
            topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
        } catch (RemoteException e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG, "Util", "getCurrentTopActivityNameInActivityStack: " + e.getMessage());
            }
            topActivityComponentName = null;
        }
        return topActivityComponentName != null ? topActivityComponentName.getClassName() : "";
    }

    public static String getCurrentTopAppPackageName() {
        ComponentName topActivityComponentName;
        try {
            topActivityComponentName = new OplusActivityManager().getTopActivityComponentName();
        } catch (RemoteException e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG, "Util", "getCurrentTopAppPackageName: " + e.getMessage());
            }
            topActivityComponentName = null;
        }
        return topActivityComponentName != null ? topActivityComponentName.getPackageName() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003d A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:5:0x002b, B:7:0x0031, B:13:0x004d, B:8:0x003d, B:10:0x0043), top: B:23:0x002b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getDataFromProvider(android.content.Context r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "Util"
            java.lang.String r1 = "filtername=\""
            java.lang.String r2 = "xml"
            java.lang.String[] r5 = new java.lang.String[]{r2}
            r9 = 0
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Exception -> L51
            android.net.Uri r4 = com.oplusos.systemui.common.utils.Util.ROM_UPDATE_CONTENT_URI     // Catch: java.lang.Exception -> L51
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L51
            r10.<init>(r1)     // Catch: java.lang.Exception -> L51
            r10.append(r11)     // Catch: java.lang.Exception -> L51
            java.lang.String r11 = "\""
            r10.append(r11)     // Catch: java.lang.Exception -> L51
            java.lang.String r6 = r10.toString()     // Catch: java.lang.Exception -> L51
            r7 = 0
            r8 = 0
            android.database.Cursor r10 = r3.query(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L51
            if (r10 == 0) goto L3d
            int r11 = r10.getCount()     // Catch: java.lang.Exception -> L52
            if (r11 <= 0) goto L3d
            int r11 = r10.getColumnIndex(r2)     // Catch: java.lang.Exception -> L52
            r10.moveToNext()     // Catch: java.lang.Exception -> L52
            java.lang.String r11 = r10.getString(r11)     // Catch: java.lang.Exception -> L52
            goto L4b
        L3d:
            boolean r11 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Exception -> L52
            if (r11 == 0) goto L4a
            java.lang.String r11 = "NavBar"
            java.lang.String r1 = "The Filtrate app cursor is null !!!"
            com.oplusos.systemui.common.util.LogUtil.d(r11, r0, r1)     // Catch: java.lang.Exception -> L52
        L4a:
            r11 = r9
        L4b:
            if (r10 == 0) goto L50
            r10.close()     // Catch: java.lang.Exception -> L52
        L50:
            return r11
        L51:
            r10 = r9
        L52:
            if (r10 == 0) goto L57
            r10.close()
        L57:
            boolean r10 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r10 == 0) goto L64
            java.lang.String r10 = "Common"
            java.lang.String r11 = "We can not get Filtrate app data from provider"
            com.oplusos.systemui.common.util.LogUtil.d(r10, r0, r11)
        L64:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.utils.Util.getDataFromProvider(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String getFocusWindowPkgName() {
        try {
            return new OplusWindowManager().getCurrentFocus();
        } catch (RemoteException e) {
            LogUtil.e(LogUtil.TAG_COMMON, "Util", "getFocusWindowPkgName error : " + e.getMessage(), e);
            return "";
        }
    }

    public static int getPid(Context context, String str) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equals(str)) {
                return runningAppProcessInfo.pid;
            }
        }
        return -1;
    }

    public static ComponentName getTopActivityComponentName() {
        try {
            return new OplusActivityManager().getTopActivityComponentName();
        } catch (RemoteException e) {
            if (!LogUtil.getNormalDebug()) {
                return null;
            }
            LogUtil.d(LogUtil.TAG, "Util", "getTopActivityComponentName: " + e.getMessage());
            return null;
        }
    }

    public static boolean isActivityAtTop(String str) {
        String currentTopActivityNameInActivityStack = getCurrentTopActivityNameInActivityStack();
        return currentTopActivityNameInActivityStack != null && currentTopActivityNameInActivityStack.equals(str);
    }

    public static boolean isChildrenOrStudyCenterMode() {
        return ChildrenModeObserver.getInstance().mIsChildrenMode || StudyCenterHelper.Companion.getInstance().isStudyCenterMode;
    }

    public static boolean isLandscape(Context context) {
        return context != null && context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void saveStrToFile(android.content.Context r5, java.lang.String r6, java.lang.String r7) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.utils.Util.saveStrToFile(android.content.Context, java.lang.String, java.lang.String):void");
    }
}
