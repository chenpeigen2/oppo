package com.android.wm.shell.startingsurface;

import android.os.SystemProperties;
import com.oplus.uifirst.OplusUIFirstManager;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class StartingWindowBooster {
    private static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int PID_NUM = 4;
    private static final String TAG = "StartingWindowBooster";
    private static volatile Method sGetUxAppTidsMethod;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void notifyUIFirstWhenAddStartingWindow(boolean r9, boolean r10, int r11) {
        /*
            r0 = 0
            if (r9 == 0) goto L6
            r1 = 130(0x82, float:1.82E-43)
            goto L7
        L6:
            r1 = r0
        L7:
            int r2 = android.os.Process.myPid()
            java.lang.String r3 = "com.oplus.uifirst.OplusUIFirstManager"
            java.lang.Class r3 = com.android.wm.shell.WMShellBooster.findClass(r3)     // Catch: java.lang.Exception -> L29
            if (r3 != 0) goto L15
            goto Lae
        L15:
            java.lang.reflect.Method r4 = com.android.wm.shell.startingsurface.StartingWindowBooster.sGetUxAppTidsMethod     // Catch: java.lang.Exception -> L29
            r5 = 1
            r6 = 0
            if (r4 != 0) goto L2d
            java.lang.String r4 = "getUxAppTids"
            java.lang.Class[] r7 = new java.lang.Class[r0]     // Catch: java.lang.Exception -> L29
            java.lang.reflect.Method r4 = r3.getDeclaredMethod(r4, r6)     // Catch: java.lang.Exception -> L29
            r4.setAccessible(r5)     // Catch: java.lang.Exception -> L29
            com.android.wm.shell.startingsurface.StartingWindowBooster.sGetUxAppTidsMethod = r4     // Catch: java.lang.Exception -> L29
            goto L2d
        L29:
            r3 = move-exception
            r4 = r0
            r5 = r4
            goto L4b
        L2d:
            com.oplus.uifirst.OplusUIFirstManager r3 = com.oplus.uifirst.OplusUIFirstManager.getInstance()     // Catch: java.lang.Exception -> L29
            java.lang.Object r3 = r4.invoke(r3, r6)     // Catch: java.lang.Exception -> L29
            int[] r3 = (int[]) r3     // Catch: java.lang.Exception -> L29
            r4 = r3[r5]     // Catch: java.lang.Exception -> L29
            int r5 = r3.length     // Catch: java.lang.Exception -> L46
            r6 = 4
            if (r5 < r6) goto L49
            r5 = 2
            r5 = r3[r5]     // Catch: java.lang.Exception -> L46
            r6 = 3
            r0 = r3[r6]     // Catch: java.lang.Exception -> L44
            goto L52
        L44:
            r3 = move-exception
            goto L4b
        L46:
            r3 = move-exception
            r5 = r0
            goto L4b
        L49:
            r3 = r0
            goto L54
        L4b:
            java.lang.String r6 = com.android.wm.shell.startingsurface.StartingWindowBooster.TAG
            java.lang.String r7 = "notifyUIFirstWhenAddStartingWindow renderTid error:"
            android.util.Slog.e(r6, r7, r3)
        L52:
            r3 = r0
            r0 = r5
        L54:
            boolean r5 = com.android.wm.shell.startingsurface.StartingWindowBooster.DEBUG_PANIC
            if (r5 == 0) goto L84
            java.lang.String r5 = com.android.wm.shell.startingsurface.StartingWindowBooster.TAG
            java.lang.String r6 = ", applyToRender="
            java.lang.String r7 = ", myPid="
            java.lang.String r8 = "notifyUIFirstWhenAddStartingWindow applyToUx="
            java.lang.StringBuilder r6 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r8, r6, r7, r9, r10)
            java.lang.String r7 = ",tid="
            java.lang.String r8 = ",renderTid="
            androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0.m(r2, r11, r7, r8, r6)
            java.lang.String r7 = ",hwuiTid="
            java.lang.String r8 = ",hwuiTidSec="
            androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0.m(r4, r0, r7, r8, r6)
            r6.append(r3)
            java.lang.String r7 = ", uxValue="
            r6.append(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            android.util.Slog.d(r5, r6)
        L84:
            if (r9 == 0) goto L8d
            java.lang.String r9 = java.lang.String.valueOf(r1)
            startingWindowSetUxThreadValue(r2, r11, r9)
        L8d:
            if (r10 == 0) goto L98
            if (r4 <= 0) goto L98
            java.lang.String r9 = java.lang.String.valueOf(r1)
            startingWindowSetUxThreadValue(r2, r4, r9)
        L98:
            if (r10 == 0) goto La3
            if (r0 <= 0) goto La3
            java.lang.String r9 = java.lang.String.valueOf(r1)
            startingWindowSetUxThreadValue(r2, r0, r9)
        La3:
            if (r10 == 0) goto Lae
            if (r3 <= 0) goto Lae
            java.lang.String r9 = java.lang.String.valueOf(r1)
            startingWindowSetUxThreadValue(r2, r3, r9)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.StartingWindowBooster.notifyUIFirstWhenAddStartingWindow(boolean, boolean, int):void");
    }

    private static void startingWindowSetUxThreadValue(int i, int i2, String str) {
        OplusUIFirstManager.getInstance().setUxThreadValue(i, i2, str);
    }
}
