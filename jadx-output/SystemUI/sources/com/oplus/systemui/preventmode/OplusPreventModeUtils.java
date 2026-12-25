package com.oplus.systemui.preventmode;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.transition.OplusAnimationController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPreventModeUtils {
    public static final OplusPreventModeUtils INSTANCE = new OplusPreventModeUtils();
    public static final String PREVENT_MODE_SETTINGS_TILE_KEY = "sys_prevent_mode_settings";
    private static final String TAG = "OplusPreventModeUtils";
    private static final String TAG_PACKAGE = "package";
    private static final String TAG_PACKAGE_ATTRIBUTE = "name";
    private static final String TAG_SWITCH = "switch";
    private static final String TAG_SWITCH_ATTRIBUTE = "on";
    private static final String TAG_VERSION = "version";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b A[PHI: r13
  0x006b: PHI (r13v4 android.database.Cursor) = (r13v3 android.database.Cursor), (r13v5 android.database.Cursor) binds: [B:28:0x007e, B:25:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0146 A[PHI: r4 r5 r9
  0x0146: PHI (r4v7 java.io.StringReader) = (r4v5 java.io.StringReader), (r4v8 java.io.StringReader) binds: [B:90:0x015c, B:87:0x0144] A[DONT_GENERATE, DONT_INLINE]
  0x0146: PHI (r5v3 long) = (r5v1 long), (r5v4 long) binds: [B:90:0x015c, B:87:0x0144] A[DONT_GENERATE, DONT_INLINE]
  0x0146: PHI (r9v4 boolean) = (r9v2 boolean), (r9v5 boolean) binds: [B:90:0x015c, B:87:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0173  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void downloadPreventModeDataFromFile(android.content.Context r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.preventmode.OplusPreventModeUtils.downloadPreventModeDataFromFile(android.content.Context, java.lang.String):void");
    }

    public static final String getEmergencyPhonePackageName(Context context) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivityAsUser = context.getPackageManager().resolveActivityAsUser(new Intent("android.intent.action.DIAL_EMERGENCY"), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, KeyguardUpdateMonitor.getCurrentUser());
        if (resolveInfoResolveActivityAsUser == null || (activityInfo = resolveInfoResolveActivityAsUser.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    public static final String getPhonePackageName(Context context) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivityAsUser = context.getPackageManager().resolveActivityAsUser(new Intent("android.intent.action.DIAL"), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, KeyguardUpdateMonitor.getCurrentUser());
        if (resolveInfoResolveActivityAsUser == null || (activityInfo = resolveInfoResolveActivityAsUser.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }

    public static final String getSosPackageName(Context context) {
        ActivityInfo activityInfo;
        ResolveInfo resolveInfoResolveActivityAsUser = context.getPackageManager().resolveActivityAsUser(new Intent("oplus.intent.action.LAUNCH_SOS_HELPER"), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS, KeyguardUpdateMonitor.getCurrentUser());
        if (resolveInfoResolveActivityAsUser == null || (activityInfo = resolveInfoResolveActivityAsUser.activityInfo) == null) {
            return null;
        }
        return activityInfo.packageName;
    }
}
