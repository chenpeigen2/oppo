package com.oplus.systemui.notification.statistic;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import com.android.systemui.util.AlarmTimeout;
import java.lang.invoke.VarHandle;
import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TcpFileReportHelper {
    private static final String APP_ID = "20082";
    private static final String EVENT_ID = "notification_context";
    private static final String LOG_TAG = "20082";
    private static final String POLICY = "policy";
    private static final String POLICY_ID = "102";
    private static final String TAG = "TcpFileUtil";
    private static final String TCP_FILE_PATCH = "/data/oplus/os/tcp_info.txt";
    private static final String TCP_SP_FILE_POINTER = "TCP_SP_FILE_POINTER";
    private static final String TCP_SP_FIRST_LINE = "tcp_sp_first_line";
    private static final String TCP_SP_NAME = "tcp_info";
    private static AlarmTimeout tcpAlarmTimeout;
    public static final TcpFileReportHelper INSTANCE = new TcpFileReportHelper();
    private static final Regex regex = new Regex(" TCP Event report - UID:| Pkg:| ConnCount:");

    /* JADX WARN: Can't wrap try/catch for region: R(11:96|17|18|(6:102|19|92|20|21|22)|40|(1:42)|99|43|98|44|(9:103|45|(3:46|47|(1:49)(1:106))|52|(1:54)(3:56|(1:60)|61)|55|62|63|64)) */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0183, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0198, code lost:
    
        if (com.oplusos.systemui.common.util.LogUtil.getNormalDebug() != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a0, code lost:
    
        com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("tcp File : error: ", r0.getMessage(), "TcpFileUtil-->", "SystemUi--Notification");
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0121 A[EDGE_INSN: B:106:0x0121->B:52:0x0121 BREAK  A[LOOP:0: B:46:0x00fa->B:49:0x0102], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102 A[Catch: all -> 0x011e, LOOP:0: B:46:0x00fa->B:49:0x0102, LOOP_END, TRY_ENTER, TryCatch #7 {all -> 0x011e, blocks: (B:45:0x00f5, B:46:0x00fa, B:49:0x0102, B:52:0x0121, B:54:0x0127, B:56:0x013f, B:58:0x0147, B:60:0x014d), top: B:103:0x00f5, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0127 A[Catch: all -> 0x011e, TryCatch #7 {all -> 0x011e, blocks: (B:45:0x00f5, B:46:0x00fa, B:49:0x0102, B:52:0x0121, B:54:0x0127, B:56:0x013f, B:58:0x0147, B:60:0x014d), top: B:103:0x00f5, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f A[Catch: all -> 0x011e, TryCatch #7 {all -> 0x011e, blocks: (B:45:0x00f5, B:46:0x00fa, B:49:0x0102, B:52:0x0121, B:54:0x0127, B:56:0x013f, B:58:0x0147, B:60:0x014d), top: B:103:0x00f5, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$sendScheduleTcpAlarm(com.oplus.systemui.notification.statistic.TcpFileReportHelper r19, android.content.Context r20) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.statistic.TcpFileReportHelper.access$sendScheduleTcpAlarm(com.oplus.systemui.notification.statistic.TcpFileReportHelper, android.content.Context):void");
    }

    public final void init(Context context, Handler handler) {
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        TcpFileReportHelper$startScheduleTcpAlarm$1 tcpFileReportHelper$startScheduleTcpAlarm$1 = new TcpFileReportHelper$startScheduleTcpAlarm$1();
        tcpFileReportHelper$startScheduleTcpAlarm$1.$context = context;
        VarHandle.storeStoreFence();
        AlarmTimeout alarmTimeout = new AlarmTimeout(alarmManager, tcpFileReportHelper$startScheduleTcpAlarm$1, TAG, handler);
        tcpAlarmTimeout = alarmTimeout;
        alarmTimeout.schedule(2, 3, 14400000L);
    }
}
