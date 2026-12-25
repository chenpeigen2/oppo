package com.android.systemui.doze;

import android.util.TimeUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DozeLog implements Dumpable {
    public final SummaryStats mEmergencyCallStats;
    public final KeyguardUpdateMonitorCallback mKeyguardCallback;
    public final DozeLogger mLogger;
    public final SummaryStats mNotificationPulseStats;
    public final SummaryStats mPickupPulseNearVibrationStats;
    public final SummaryStats mPickupPulseNotNearVibrationStats;
    public final SummaryStats[][] mProxStats;
    public boolean mPulsing;
    public final SummaryStats mScreenOnNotPulsingStats;
    public final SummaryStats mScreenOnPulsingStats;
    public final long mSince;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeLog$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DozeLog this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onEmergencyCallAction() {
            DozeLog dozeLog = this.this$0;
            dozeLog.mLogger.logEmergencyCall();
            dozeLog.mEmergencyCallStats.mCount++;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            this.this$0.mLogger.logScreenOff(i);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardBouncerFullyShowingChanged(boolean z) {
            this.this$0.mLogger.logKeyguardBouncerChanged(z);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            DozeLog dozeLog = this.this$0;
            dozeLog.mLogger.logKeyguardVisibilityChange(z);
            if (z) {
                return;
            }
            dozeLog.mPulsing = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStartedWakingUp() {
            DozeLog dozeLog = this.this$0;
            dozeLog.mLogger.logScreenOn(dozeLog.mPulsing);
            (dozeLog.mPulsing ? dozeLog.mScreenOnPulsingStats : dozeLog.mScreenOnNotPulsingStats).mCount++;
            dozeLog.mPulsing = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SummaryStats {
        public int mCount;

        public SummaryStats() {
        }

        public final void dump(PrintWriter printWriter, String str) {
            if (this.mCount == 0) {
                return;
            }
            printWriter.print("    ");
            printWriter.print(str);
            printWriter.print(": n=");
            printWriter.print(this.mCount);
            printWriter.print(" (");
            printWriter.print((this.mCount / (System.currentTimeMillis() - DozeLog.this.mSince)) * 1000.0d * 60.0d * 60.0d);
            printWriter.print("/hr)");
            printWriter.println();
        }
    }

    public DozeLog(KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager, DozeLogger dozeLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardCallback = anonymousClass1;
        this.mLogger = dozeLogger;
        this.mSince = System.currentTimeMillis();
        this.mPickupPulseNearVibrationStats = new SummaryStats();
        this.mPickupPulseNotNearVibrationStats = new SummaryStats();
        this.mNotificationPulseStats = new SummaryStats();
        this.mScreenOnPulsingStats = new SummaryStats();
        this.mScreenOnNotPulsingStats = new SummaryStats();
        this.mEmergencyCallStats = new SummaryStats();
        this.mProxStats = (SummaryStats[][]) Array.newInstance((Class<?>) SummaryStats.class, 16, 2);
        for (int i = 0; i < 16; i++) {
            SummaryStats[][] summaryStatsArr = this.mProxStats;
            summaryStatsArr[i][0] = new SummaryStats();
            summaryStatsArr[i][1] = new SummaryStats();
        }
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.registerCallback(this.mKeyguardCallback);
        }
        dumpManager.registerDumpable("DumpStats", this);
    }

    public static String reasonToString(int i) {
        switch (i) {
            case 0:
                return "intent";
            case 1:
                return "notification";
            case 2:
                return "sigmotion";
            case 3:
                return "pickup";
            case 4:
                return "doubletap";
            case 5:
                return "longpress";
            case 6:
                return "docking";
            case 7:
                return "presence-wakeup";
            case 8:
                return "reach-wakelockscreen";
            case 9:
                return "tap";
            case 10:
                return "udfps";
            case 11:
                return "quickPickup";
            case 12:
                return "fingerprint-triggered";
            case 13:
                return "fingerprint-pulse-auth-ui";
            case 14:
                return "fingerprint-pulse-full-ui";
            case 15:
                return "minmode";
            default:
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "invalid reason: "));
                return null;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        synchronized (DozeLog.class) {
            try {
                printWriter.print("  Doze summary stats (for ");
                TimeUtils.formatDuration(System.currentTimeMillis() - this.mSince, printWriter);
                printWriter.println("):");
                this.mPickupPulseNearVibrationStats.dump(printWriter, "Pickup pulse (near vibration)");
                this.mPickupPulseNotNearVibrationStats.dump(printWriter, "Pickup pulse (not near vibration)");
                this.mNotificationPulseStats.dump(printWriter, "Notification pulse");
                this.mScreenOnPulsingStats.dump(printWriter, "Screen on (pulsing)");
                this.mScreenOnNotPulsingStats.dump(printWriter, "Screen on (not pulsing)");
                this.mEmergencyCallStats.dump(printWriter, "Emergency call");
                for (int i = 0; i < 16; i++) {
                    String strReasonToString = reasonToString(i);
                    this.mProxStats[i][0].dump(printWriter, "Proximity near (" + strReasonToString + ")");
                    this.mProxStats[i][1].dump(printWriter, "Proximity far (" + strReasonToString + ")");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void tracePulseDropped(String str) {
        this.mLogger.logPulseDropped(str);
    }
}
