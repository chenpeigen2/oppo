package com.android.wm.shell.common;

import android.os.Bundle;
import android.os.Process;
import android.os.SystemProperties;
import android.util.Slog;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellAnimThread;
import com.android.wm.shell.ShellMainThread;
import com.android.wm.shell.transition.TransitionLog;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SchedUtil {
    private static final int EVENT_SYSTEMUI_RENDERTHREAD = 5010;
    private static final int EVENT_SYSTEMUI_RENDERTHREAD_AND_HWUITASK = 3008;
    private static final int EVENT_WMSHELL_ANIM = 5008;
    public static final int EVENT_WMSHELL_ANIM_UAH = 490;
    private static final int EVENT_WMSHELL_MAIN = 5009;
    private static final int EVENT_WMSHELL_RECENTS_ANIM_MP = 10000001;
    public static final int WMSHELL_ANIM_UAH_TIMEOUT = 0;
    private static final String RO_PROP_MEM_PROTECT_ENABLED = "ro.oplus.osense.mem_protect_enable";
    private static final boolean MEM_PROTECT_ENABLED = SystemProperties.getBoolean(RO_PROP_MEM_PROTECT_ENABLED, false);
    private static boolean mWmshellMainHasUx = false;
    private static boolean mWmshellAnimHasUx = false;
    private static boolean mRecentsAnimMpActive = false;
    private static int sEventHandle = -1;
    private static int sCachedGcTid = -2;

    private static int getEventId(int i) {
        if (i == ShellAnimThread.getTid()) {
            return EVENT_WMSHELL_ANIM;
        }
        if (i == ShellMainThread.getTid()) {
            return EVENT_WMSHELL_MAIN;
        }
        return -1;
    }

    private static int getGcThreadId() throws IOException {
        File[] fileArrListFiles = new File(ActionsConstraints$$ExternalSyntheticOutline0.m(Process.myPid(), "/proc/", "/task")).listFiles();
        if (fileArrListFiles == null) {
            return -1;
        }
        for (File file : fileArrListFiles) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(file, "comm")));
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        String strTrim = line.trim();
                        if (!strTrim.contains("GC")) {
                            if (strTrim.equals("HeapTaskDaemon")) {
                            }
                        }
                        int i = Integer.parseInt(file.getName());
                        bufferedReader.close();
                        return i;
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception e) {
                TransitionLog.always("Exception: " + e);
            }
        }
        return -1;
    }

    public static boolean isGCCurrentRunning() {
        if (sCachedGcTid == -2) {
            sCachedGcTid = getGcThreadId();
        }
        int i = sCachedGcTid;
        if (i == -1) {
            return false;
        }
        return isThreadRunning(Process.myPid(), i);
    }

    public static boolean isMemProtectEnabled() {
        return MEM_PROTECT_ENABLED;
    }

    private static boolean isThreadRunning(int i, int i2) throws IOException {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(MutableVectorKt$$ExternalSyntheticOutline0.m("/proc/", i, i2, "/task/", "/status"))));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        return false;
                    }
                } finally {
                }
            } while (!line.startsWith("State:"));
            boolean zEquals = "R".equals(line.substring(6).trim().split("\\s")[0]);
            bufferedReader.close();
            return zEquals;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void optimizeRecentsAnimForMemProtect(boolean z) {
        if (MEM_PROTECT_ENABLED) {
            if (z) {
                if (mRecentsAnimMpActive) {
                    return;
                }
                mRecentsAnimMpActive = true;
                requestSysResource(EVENT_WMSHELL_RECENTS_ANIM_MP);
                return;
            }
            if (mRecentsAnimMpActive) {
                mRecentsAnimMpActive = false;
                releaseSysResource(EVENT_WMSHELL_RECENTS_ANIM_MP);
            }
        }
    }

    public static void optimizeRenderThread(boolean z) {
        TransitionLog.debug("optimizeRenderThread applyToUx:" + z);
        if (z) {
            requestSysResource(EVENT_SYSTEMUI_RENDERTHREAD);
        } else {
            releaseSysResource(EVENT_SYSTEMUI_RENDERTHREAD);
        }
    }

    public static void optimizeRenderThreadAndHwuiTask(boolean z) {
        TransitionLog.debug("optimizeRenderThreadAndHwuiTask applyToUx:" + z);
        if (z) {
            requestSysResource(EVENT_SYSTEMUI_RENDERTHREAD_AND_HWUITASK);
        } else {
            releaseSysResource(EVENT_SYSTEMUI_RENDERTHREAD_AND_HWUITASK);
        }
    }

    public static void optimizeThreadSched(boolean z, int i) {
        if (z) {
            StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("optimizeThreadSched applyToUx:", i, " tid:", " wmshellMainHasUx:", z);
            sbM.append(mWmshellMainHasUx);
            sbM.append(" wmshellAnimHasUx:");
            sbM.append(mWmshellAnimHasUx);
            TransitionLog.debug(sbM.toString());
            int eventId = getEventId(i);
            if (eventId == -1) {
                return;
            }
            if (mWmshellMainHasUx && mWmshellAnimHasUx) {
                return;
            }
            if (EVENT_WMSHELL_MAIN == eventId) {
                reportKeyThread("wmshell.main", i, eventId);
                mWmshellMainHasUx = true;
            } else {
                reportKeyThread("wmshell.anim", i, eventId);
                mWmshellAnimHasUx = true;
            }
            requestSysResource(eventId);
        }
    }

    private static void releaseSysResource(int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.osense.OsenseResClient");
            Object objInvoke = cls.getMethod("get", Class.class).invoke(cls, SchedUtil.class);
            if (objInvoke != null) {
                cls.getMethod("releaseSysResource", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
            }
        } catch (Exception e) {
            TransitionLog.e(e, "releaseSysResource failed!");
        }
    }

    private static void reportKeyThread(String str, int i, int i2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.osense.OsenseResClient");
            Object objInvoke = cls.getMethod("get", Class.class).invoke(cls, SchedUtil.class);
            if (objInvoke != null) {
                Class<?> cls2 = Integer.TYPE;
                cls.getMethod("reportKeyThread", String.class, cls2, cls2, Bundle.class).invoke(objInvoke, str, Integer.valueOf(i), Integer.valueOf(i2), null);
            }
        } catch (Exception e) {
            TransitionLog.e(e, "reportKeyThread failed!");
        }
    }

    private static void requestSysResource(int i) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.osense.OsenseResClient");
            Object objInvoke = cls.getMethod("get", Class.class).invoke(cls, SchedUtil.class);
            if (objInvoke != null) {
                cls.getMethod("requestSysResource", Integer.TYPE, Bundle.class).invoke(objInvoke, Integer.valueOf(i), null);
            }
        } catch (Exception e) {
            TransitionLog.e(e, "requestSysResource failed!");
        }
    }

    public static void setStartWindowUAH(boolean z) {
        UAHResClient uAHResClient = UAHResClient.get(SchedUtil.class);
        if (uAHResClient == null) {
            Slog.w("SchedUtil", "UAHResClient is null");
            return;
        }
        try {
            if (z) {
                sEventHandle = uAHResClient.acquireEvent(new UAHEventRequest(EVENT_WMSHELL_ANIM_UAH, "", 0, (ArrayList) null));
            } else {
                int i = sEventHandle;
                if (i > 0) {
                    uAHResClient.release(i);
                    sEventHandle = -1;
                }
            }
        } catch (Exception e) {
            TransitionLog.e(e, "setStartWindowUAH failed!");
            if (!z) {
                sEventHandle = -1;
            }
        }
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("applyToUx = ", ", sEventHandle ", z);
        sbM.append(sEventHandle > 0);
        Slog.i("SchedUtil", sbM.toString());
    }
}
