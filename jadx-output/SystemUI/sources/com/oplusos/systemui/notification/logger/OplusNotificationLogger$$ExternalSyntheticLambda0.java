package com.oplusos.systemui.notification.logger;

import android.content.ComponentName;
import android.content.Context;
import android.os.Debug;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNotificationLogger$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Context f$0;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String str;
        File fileStreamPath = this.f$0.getFileStreamPath("dump_statusbar.txt");
        ComponentName componentName = new ComponentName("com.android.server.statusbar", "StatusBarManagerService");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileStreamPath);
            try {
                Debug.dumpService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR, fileOutputStream.getFD(), new String[]{"-a", "service", componentName.flattenToShortString()});
                fileOutputStream.close();
            } finally {
            }
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "OplusNotificationLogger", "printDumpStatusBarService error : e01 = " + e.getMessage());
            }
        }
        str = "READ_FILE_ERROR";
        try {
            FileInputStream fileInputStream = new FileInputStream(fileStreamPath);
            try {
                byte[] bArr = new byte[(int) fileStreamPath.length()];
                str = fileInputStream.read(bArr) != -1 ? new String(bArr, StandardCharsets.UTF_8) : "READ_FILE_ERROR";
                fileInputStream.close();
            } finally {
            }
        } catch (Exception e2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "OplusNotificationLogger", "printDumpStatusBarService error : e03 = " + e2.getMessage());
            }
        }
        fileStreamPath.delete();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "OplusNotificationLogger", "DUMP_STATUS_BAR-->dumpsys statusbar \n".concat(str));
        }
    }
}
