package com.oplus.systemui.notification.interruption;

import android.content.Context;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusWakeupInterruptionUtils {
    public static final OplusWakeupInterruptionUtils INSTANCE = new OplusWakeupInterruptionUtils();
    private static final String TAG = "OplusWakeupInterruptionUtils";
    private static final String TAG_PACKAGE = "package";
    private static final String TAG_PACKAGE_ATTRIBUTE = "name";
    private static final String TAG_SWITCH = "switch";
    private static final String TAG_SWITCH_ATTRIBUTE = "on";
    private static final String TAG_VERSION = "version";
    public static final String WAKEUP_INTERRUPTION_SETTINGS_TILE_KEY = "sys_wakeup_interruption_settings";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[PHI: r14
  0x006d: PHI (r14v4 android.database.Cursor) = (r14v3 android.database.Cursor), (r14v5 android.database.Cursor) binds: [B:28:0x0080, B:25:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148 A[PHI: r6 r9 r10
  0x0148: PHI (r6v3 long) = (r6v1 long), (r6v4 long) binds: [B:90:0x015e, B:87:0x0146] A[DONT_GENERATE, DONT_INLINE]
  0x0148: PHI (r9v10 java.io.StringReader) = (r9v9 java.io.StringReader), (r9v11 java.io.StringReader) binds: [B:90:0x015e, B:87:0x0146] A[DONT_GENERATE, DONT_INLINE]
  0x0148: PHI (r10v4 boolean) = (r10v2 boolean), (r10v5 boolean) binds: [B:90:0x015e, B:87:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0175  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.StringReader] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void downloadWakeupInterruptionDataFromFile(android.content.Context r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.interruption.OplusWakeupInterruptionUtils.downloadWakeupInterruptionDataFromFile(android.content.Context, java.lang.String):void");
    }

    public static final boolean needInterruptWakeUp(Context context, String str) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (!FlavorOneFeatureOption.isFlavorOneDevice() || str == null) {
            return false;
        }
        OplusWakeupInterruptionData companion = OplusWakeupInterruptionData.Companion.getInstance(context);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusWakeupInterruptionUtils-->", "SystemUi--Notification", KeyguardLogger$$ExternalSyntheticOutline0.m("needInterruptWakeUp: packageName=", str, " isSwitchOn=", companion.interruptSwitch, " isPackageInList="), companion.getWakeupInterruptionPackages().contains(str));
        }
        return companion.interruptSwitch && companion.getWakeupInterruptionPackages().contains(str);
    }
}
