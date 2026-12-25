package com.oplus.drs.statistics.comm.util;

import android.app.Application;
import android.os.Process;
import com.oplus.drs.statistics.util.LogUtil;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ProcessUtil {
    public static volatile String sProcessName = "";

    private static String getProcessNameByActivityThread() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Class[] clsArr = new Class[0];
            Object objInvoke = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null).invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Exception e) {
            LogUtil.e("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by ActivityThread: " + e.getMessage());
            return "";
        }
    }

    private static String getProcessNameByApplication() {
        String processName = Application.getProcessName();
        return processName != null ? processName : "";
    }

    private static String getProcessNameByCmd() throws Throwable {
        String strTrim;
        BufferedReader bufferedReader;
        strTrim = "";
        BufferedReader bufferedReader2 = null;
        try {
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
                } catch (IOException unused) {
                }
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            strTrim = line != null ? line.trim() : "";
            bufferedReader.close();
        } catch (IOException e2) {
            e = e2;
            bufferedReader2 = bufferedReader;
            LogUtil.e("DRS_SDK_COMMON_ProcessUtil", "Error getting process name by CMD: " + e.getMessage());
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            return strTrim;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        return strTrim;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        r1 = r3.processName;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void isMainProcess(android.content.Context r5) {
        /*
            java.lang.String r0 = r5.getPackageName()
            java.lang.String r1 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10
            java.lang.String r5 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
            goto L87
        L10:
            java.lang.String r1 = getProcessNameByApplication()
            com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName = r1
            java.lang.String r1 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L24
            java.lang.String r1 = getProcessNameByActivityThread()
            com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName = r1
        L24:
            java.lang.String r1 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L32
            java.lang.String r1 = getProcessNameByCmd()
            com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName = r1
        L32:
            java.lang.String r1 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L85
            java.lang.String r1 = r5.getPackageName()
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L6b
            java.lang.String r3 = "activity"
            java.lang.Object r5 = r5.getSystemService(r3)     // Catch: java.lang.Exception -> L6b
            android.app.ActivityManager r5 = (android.app.ActivityManager) r5     // Catch: java.lang.Exception -> L6b
            if (r5 != 0) goto L4d
            goto L83
        L4d:
            java.util.List r5 = r5.getRunningAppProcesses()     // Catch: java.lang.Exception -> L6b
            if (r5 != 0) goto L54
            goto L83
        L54:
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L6b
        L58:
            boolean r3 = r5.hasNext()     // Catch: java.lang.Exception -> L6b
            if (r3 == 0) goto L83
            java.lang.Object r3 = r5.next()     // Catch: java.lang.Exception -> L6b
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Exception -> L6b
            int r4 = r3.pid     // Catch: java.lang.Exception -> L6b
            if (r4 != r2) goto L58
            java.lang.String r1 = r3.processName     // Catch: java.lang.Exception -> L6b
            goto L83
        L6b:
            r5 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error getting current process name: "
            r2.<init>(r3)
            java.lang.String r5 = r5.getMessage()
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            java.lang.String r2 = "DRS_SDK_COMMON_ProcessUtil"
            com.oplus.drs.statistics.util.LogUtil.e(r2, r5)
        L83:
            com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName = r1
        L85:
            java.lang.String r5 = com.oplus.drs.statistics.comm.util.ProcessUtil.sProcessName
        L87:
            r0.equals(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.drs.statistics.comm.util.ProcessUtil.isMainProcess(android.content.Context):void");
    }
}
