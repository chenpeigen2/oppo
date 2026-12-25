package com.oplus.systemui.aod.aodclock.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class CommonUtils {
    public static int sAodMode = -1;

    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkInDuration(android.content.Context r13) {
        /*
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r13)
            int r0 = r0.getBeginHour()
            com.oplus.systemui.aod.aodclock.constant.AodData r1 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r13)
            int r1 = r1.getBeginMin()
            com.oplus.systemui.aod.aodclock.constant.AodData r2 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r13)
            int r2 = r2.getEndHour()
            com.oplus.systemui.aod.aodclock.constant.AodData r13 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r13)
            int r13 = r13.getEndMin()
            int r3 = com.oplus.systemui.aod.aodclock.util.CalendarUtils.getNowTimeInMinute()
            long r3 = (long) r3
            int r5 = r0 * 60
            int r5 = r5 + r1
            long r5 = (long) r5
            int r7 = r2 * 60
            int r7 = r7 + r13
            long r7 = (long) r7
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r10 = 1
            r11 = 0
            if (r9 <= 0) goto L3f
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 < 0) goto L3c
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 >= 0) goto L3c
            goto L3d
        L3c:
            r10 = r11
        L3d:
            r11 = r10
            goto L4a
        L3f:
            if (r9 >= 0) goto L4a
            int r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r9 < 0) goto L3d
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 < 0) goto L3c
            goto L3d
        L4a:
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto L7f
            java.lang.String r9 = "checkInDuration: begin = "
            java.lang.String r10 = ", end = "
            java.lang.String r12 = ":"
            java.lang.StringBuilder r0 = androidx.collection.FloatList$$ExternalSyntheticOutline0.m(r9, r0, r1, r12, r10)
            java.lang.String r1 = ", now = "
            androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0.m(r2, r13, r12, r1, r0)
            r0.append(r3)
            java.lang.String r13 = ", beginTimeInMin = "
            java.lang.String r1 = ", endTimeInMin = "
            com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0.m(r0, r13, r5, r1)
            r0.append(r7)
            java.lang.String r13 = ", inDuration = "
            r0.append(r13)
            r0.append(r11)
            java.lang.String r13 = r0.toString()
            java.lang.String r0 = "Aod"
            java.lang.String r1 = "CommonUtils"
            com.oplusos.systemui.common.util.LogUtil.d(r0, r1, r13)
        L7f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.util.CommonUtils.checkInDuration(android.content.Context):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkInNight(android.content.Context r8) {
        /*
            com.oplus.systemui.aod.aodclock.constant.AodData r0 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r8)
            long r0 = r0.getAodNightStartHour()
            com.oplus.systemui.aod.aodclock.constant.AodData r8 = com.oplus.systemui.aod.aodclock.constant.AodData.getInstance(r8)
            long r2 = r8.getAodNightEndHour()
            int r8 = com.oplus.systemui.aod.aodclock.util.CalendarUtils.getNowTimeInMinute()
            long r4 = (long) r8
            int r8 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r6 = 1
            r7 = 0
            if (r8 <= 0) goto L27
            int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r8 < 0) goto L24
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 >= 0) goto L24
            goto L25
        L24:
            r6 = r7
        L25:
            r7 = r6
            goto L32
        L27:
            if (r8 >= 0) goto L32
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 < 0) goto L25
            int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r8 < 0) goto L24
            goto L25
        L32:
            boolean r8 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r8 == 0) goto L56
            java.lang.String r8 = "checkInNight:beginTimeInMin = "
            java.lang.String r4 = ", endTimeInMin = "
            java.lang.StringBuilder r8 = androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0.m(r0, r8, r4)
            r8.append(r2)
            java.lang.String r0 = ", inDuration = "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "Aod"
            java.lang.String r1 = "CommonUtils"
            com.oplusos.systemui.common.util.LogUtil.d(r0, r1, r8)
        L56:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.aodclock.util.CommonUtils.checkInNight(android.content.Context):boolean");
    }

    public static float dpToPixels(Context context, float f) {
        return (context.getResources().getDisplayMetrics().densityDpi / 160.0f) * f;
    }

    public static int getAodMode() {
        return sAodMode;
    }

    public static Drawable getApplicationIcon(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationIcon(packageManager.getApplicationInfoAsUser(str, 0, KeyguardUpdateMonitor.getCurrentUser()));
        } catch (Exception unused) {
            Log.e("CommonUtils", "getApplicationIcon() Exception packageName: " + str);
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            Log.e("CommonUtils", "getApplicationIcon() OutOfMemoryError packageName: " + str);
            return null;
        }
    }

    public static int getSystemUserId() {
        try {
            UserInfo currentUser = ActivityManager.getService().getCurrentUser();
            if (currentUser != null) {
                return currentUser.id;
            }
            return -100;
        } catch (Exception unused) {
            return -100;
        }
    }

    public static void notifyAodMode(Context context, int i, boolean z) {
        if ((AodData.getInstance(context).isAodEnable() || z) && context != null) {
            if (sAodMode != i || z) {
                CommonUtils$$ExternalSyntheticLambda0 commonUtils$$ExternalSyntheticLambda0 = new CommonUtils$$ExternalSyntheticLambda0();
                commonUtils$$ExternalSyntheticLambda0.f$0 = context;
                commonUtils$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(commonUtils$$ExternalSyntheticLambda0);
            }
        }
    }

    public static void setHasDimLayer(boolean z) {
    }
}
