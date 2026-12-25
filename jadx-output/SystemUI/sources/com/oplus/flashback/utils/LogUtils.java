package com.oplus.flashback.utils;

import android.util.Log;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogUtils implements IDumper {
    public static boolean DEBUG_ACTION = false;
    public static boolean DEBUG_ALL = false;
    public static boolean DEBUG_BINDER = true;
    public static boolean DEBUG_CONFIG = false;
    public static boolean DEBUG_FLASHVIEWS = true;
    public static boolean DEBUG_MONITOR = false;
    public static boolean DEBUG_RUS = false;
    public static boolean DEBUG_SDK = true;
    public static boolean DEBUG_SERVICE = true;
    public static boolean DEBUG_TRACE = false;
    public static boolean DEBUG_TRACK = false;
    public static boolean DEBUG_VIEW_CLICK = false;
    public static final LogUtils INSTANCE;
    public static final String TAG = "FlashViews";

    static {
        LogUtils logUtils = new LogUtils();
        INSTANCE = logUtils;
        DumpHelper.registerDumper("log", logUtils);
    }

    public static final void d(String str, String str2) {
        Log.d("FlashViews_" + str, str2);
    }

    public static final void e(String str, String str2) {
        Log.e("FlashViews_" + str, str2);
    }

    public static final void i(String str, String str2) {
        Log.i("FlashViews_" + str, str2);
    }

    public static final void v(String str, String str2) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    @Override // com.oplus.flashback.utils.IDumper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dump(java.io.PrintWriter r6, java.lang.String... r7) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.flashback.utils.LogUtils.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // com.oplus.flashback.utils.IDumper
    public void help(PrintWriter printWriter) {
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "LogUtil:", "1. adb shell dumpsys activity service FlashViewsService log", "2. adb shell dumpsys activity service FlashViewsService log all 0/1", "3. adb shell dumpsys activity service FlashViewsService log config 0/1");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "4. adb shell dumpsys activity service FlashViewsService log rus 0/1", "5. adb shell dumpsys activity service FlashViewsService log sdk 0/1", "6. adb shell dumpsys activity service FlashViewsService log click 0/1", "7. adb shell dumpsys activity service FlashViewsService log views 0/1");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m(printWriter, "8. adb shell dumpsys activity service FlashViewsService log binder 0/1", "8. adb shell dumpsys activity service FlashViewsService log binder threshold 1000 // set threshold as 1s", "9. adb shell dumpsys activity service FlashViewsService log trace 0/1", "10. adb shell dumpsys activity service FlashViewsService log service 0/1");
        printWriter.println("11. adb shell dumpsys activity service FlashViewsService log track 0/1");
        printWriter.println("12. adb shell dumpsys activity service FlashViewsService log action 0/1");
        printWriter.println("13. adb shell dumpsys activity service FlashViewsService log monitor 0/1");
    }
}
