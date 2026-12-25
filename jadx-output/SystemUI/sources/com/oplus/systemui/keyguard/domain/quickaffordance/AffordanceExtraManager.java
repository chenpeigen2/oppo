package com.oplus.systemui.keyguard.domain.quickaffordance;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemProperties;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceExtraManager {
    private static final String PROP_DEBUG_LIMIT_TIMES = "debug.lockscreen.shortcut.dialog.limit.times.disable";
    private static final String SPF_COUNT_NAME = "affordance_guide_count";
    private static final String TAG = "AffordanceExtraManager";
    public static final AffordanceExtraManager INSTANCE = new AffordanceExtraManager();
    private static final ArrayList<IAffordanceAppChangeCallback> appChangeCallbackList = new ArrayList<>();

    public static final void addAppChangeCallback(IAffordanceAppChangeCallback iAffordanceAppChangeCallback) {
        if (iAffordanceAppChangeCallback != null) {
            ArrayList<IAffordanceAppChangeCallback> arrayList = appChangeCallbackList;
            synchronized (arrayList) {
                arrayList.add(iAffordanceAppChangeCallback);
            }
        }
    }

    public static final boolean checkGuideCountLimit(Context context, String str, String str2) {
        if (context == null || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return true;
        }
        if (Intrinsics.areEqual(str, SystemProperties.get(PROP_DEBUG_LIMIT_TIMES))) {
            clearAffordanceCount(context, str, str2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "AffordanceExtraManager-->Don't check the limit due to debug prop");
            }
            return false;
        }
        int i = context.getSharedPreferences(SPF_COUNT_NAME, 0).getInt(getGuideCountKey(str, str2), 0);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "AffordanceExtraManager-->".concat("The count of request for " + str2 + " is " + i));
        }
        return i >= 3;
    }

    public static final void clearAffordanceCount(Context context, String str, String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SPF_COUNT_NAME, 0);
        String guideCountKey = getGuideCountKey(str, str2);
        if (sharedPreferences.contains(guideCountKey)) {
            sharedPreferences.edit().remove(guideCountKey).apply();
        }
    }

    public static final String getGuideCountKey(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0) ? "" : CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(str2, "_", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void packageChanged(android.content.Context r5, java.lang.String r6) {
        /*
            if (r5 == 0) goto L79
            if (r6 == 0) goto L79
            int r0 = r6.length()
            if (r0 != 0) goto Lc
            goto L79
        Lc:
            java.lang.String r0 = com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil.getAffordanceId(r6)
            int r1 = r0.length()
            if (r1 != 0) goto L17
            goto L79
        L17:
            android.content.pm.ApplicationInfo r1 = com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil.getApplicationInfoFromPkg(r5, r6)
            if (r1 != 0) goto L20
            clearAffordanceCount(r5, r0, r6)
        L20:
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper$Companion r1 = com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper.Companion
            com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceSqlHelper r1 = r1.getInstance()
            java.lang.String r1 = r1.queryStartSelection(r5)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r1 == 0) goto L79
            com.oplusos.systemui.common.multiuser.MultiUserContentHelper$Companion r1 = com.oplusos.systemui.common.multiuser.MultiUserContentHelper.Companion
            android.content.Context r1 = r1.getCurrentUserContext(r5)
            com.oplus.systemui.keyguard.data.quickaffordance.IAffordanceAppData r2 = com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil.getAppDataByPkgName(r6)
            r3 = 0
            if (r2 == 0) goto L62
            if (r1 != 0) goto L40
            goto L41
        L40:
            r5 = r1
        L41:
            com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData r2 = (com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData) r2
            boolean r5 = r2.isSupportShortCut(r5)
            if (r5 != 0) goto L62
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L60
            java.lang.String r5 = "Keyguard"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r5 == 0) goto L60
            java.lang.String r5 = "No valid app for "
            java.lang.String r1 = "AffordanceExtraManager-->"
            java.lang.String r2 = "SystemUi--Keyguard"
            com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0.m(r5, r0, r1, r2)
        L60:
            r5 = r3
            goto L63
        L62:
            r5 = 1
        L63:
            java.util.ArrayList<com.oplus.systemui.keyguard.domain.quickaffordance.IAffordanceAppChangeCallback> r1 = com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceExtraManager.appChangeCallbackList
            int r2 = r1.size()
        L69:
            if (r3 >= r2) goto L79
            java.lang.Object r4 = r1.get(r3)
            int r3 = r3 + 1
            com.oplus.systemui.keyguard.domain.quickaffordance.IAffordanceAppChangeCallback r4 = (com.oplus.systemui.keyguard.domain.quickaffordance.IAffordanceAppChangeCallback) r4
            com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1 r4 = (com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig$lockScreenState$1$callback$1) r4
            r4.onPackageChange(r0, r6, r5)
            goto L69
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.domain.quickaffordance.AffordanceExtraManager.packageChanged(android.content.Context, java.lang.String):void");
    }

    public static final void removeAppChangeCallback(IAffordanceAppChangeCallback iAffordanceAppChangeCallback) {
        if (iAffordanceAppChangeCallback != null) {
            ArrayList<IAffordanceAppChangeCallback> arrayList = appChangeCallbackList;
            synchronized (arrayList) {
                arrayList.remove(iAffordanceAppChangeCallback);
            }
        }
    }

    public static final void storeRequestGuideCount(Context context, String str, String str2) {
        if (context == null || str == null || str.length() == 0 || str2 == null || str2.length() == 0 || Intrinsics.areEqual(str, SystemProperties.get(PROP_DEBUG_LIMIT_TIMES))) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(SPF_COUNT_NAME, 0);
        String guideCountKey = getGuideCountKey(str, str2);
        sharedPreferences.edit().putInt(guideCountKey, sharedPreferences.getInt(guideCountKey, 0) + 1).apply();
    }
}
