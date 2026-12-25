package com.oplus.systemui.biometrics.finger;

import android.content.Context;
import android.hardware.fingerprint.OplusFingerprintManager;
import android.os.SystemClock;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.concurrency.OplusUiOffloadThread;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FingerPrintTimeStat {
    public static final Companion Companion = new Companion();
    private static final String PROP_STRICTMODE_LOCALPERF = "persist.sys.strictmode.LocalPerfMonitor";
    private static final String PROP_STRICTMODE_ONLINEPERF = "persist.sys.janktracker.enable";
    private static final String SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "FingerPrintTimeStat";
    public static boolean authenticatedByFingerprint = false;
    public static boolean fingerprintFirstPressedDown = false;
    private static String mCustomOnlineStr = "";
    private static String mCustomStr = "";
    public static boolean mWakeupFromSleep;
    public static long onAcquiredImageTime;
    public static long onAuthenticatedTime;
    public static long onEndKeyguardExitAnimationTime;
    public static long onFinishedTime;
    public static long onKeyguardDoneTime;
    public static long onKeyguardGoneTime;
    public static long onKeyguardLayerHideTime;
    public static long onKeyguardViewInvisibleTime;
    public static long onScreenTurnedOnTime;
    public static long onScreenTurningOnTime;
    public static long onStartKeyguardExitAnimationTime;
    public static long onSystemUIKeyguardGoingAwayTime;
    public static long onTouchDownTime;
    private static OplusFingerprintManager oplusFingerprintManager;
    private static volatile FingerPrintTimeStat sInstance;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final FingerPrintTimeStat getInstance(Context context) {
            if (FingerPrintTimeStat.sInstance == null) {
                synchronized (FingerPrintTimeStat.class) {
                    if (FingerPrintTimeStat.sInstance == null) {
                        FingerPrintTimeStat.sInstance = new FingerPrintTimeStat();
                        FingerPrintTimeStat.oplusFingerprintManager = new OplusFingerprintManager(context);
                    }
                }
            }
            FingerPrintTimeStat fingerPrintTimeStat = FingerPrintTimeStat.sInstance;
            fingerPrintTimeStat.getClass();
            return fingerPrintTimeStat;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class TimeStatData {
        public long acquiredImageTime;
        public long authenticatedTime;
        public long endKeyguardExitAnimationTime;
        public long finishedTime;
        public long keyguardDoneTime;
        public long keyguardGoneTime;
        public long keyguardLayerHideTime;
        public long keyguardViewInvisibleTime;
        public long logTime;
        public int logType;
        private String packageName;
        public int repotType;
        public long screenTurnedOnTime;
        public long screenTurningOnTime;
        public long stage1CostTime;
        public long stage2CostTime;
        public long stage3CostTime;
        public long stage4CostTime;
        public long stage5CostTime;
        public long stage6CostTime;
        public long startKeyguardExitAnimationTime;
        public long systemUIKeyguardGoingAwayTime;
        public long totalCostTime;
        public long touchDownTime;
        public int unlockType;

        public TimeStatData(int i, long j, int i2, String str, int i3, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
            this.logType = i;
            this.logTime = j;
            this.repotType = i2;
            this.packageName = str;
            this.unlockType = i3;
            this.touchDownTime = j2;
            this.screenTurningOnTime = j3;
            this.screenTurnedOnTime = j4;
            this.acquiredImageTime = j5;
            this.authenticatedTime = j6;
            this.keyguardDoneTime = j7;
            this.systemUIKeyguardGoingAwayTime = j8;
            this.startKeyguardExitAnimationTime = j9;
            this.endKeyguardExitAnimationTime = j10;
            this.keyguardGoneTime = j11;
            this.keyguardViewInvisibleTime = j12;
            this.keyguardLayerHideTime = j13;
            this.finishedTime = j14;
            this.stage1CostTime = j15;
            this.stage2CostTime = j16;
            this.stage3CostTime = j17;
            this.totalCostTime = j18;
            this.stage4CostTime = j19;
            this.stage5CostTime = j20;
            this.stage6CostTime = j21;
        }

        public final String component4() {
            return this.packageName;
        }

        public final TimeStatData copy(int i, long j, int i2, String str, int i3, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
            return new TimeStatData(i, j, i2, str, i3, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TimeStatData)) {
                return false;
            }
            TimeStatData timeStatData = (TimeStatData) obj;
            return this.logType == timeStatData.logType && this.logTime == timeStatData.logTime && this.repotType == timeStatData.repotType && Intrinsics.areEqual(this.packageName, timeStatData.packageName) && this.unlockType == timeStatData.unlockType && this.touchDownTime == timeStatData.touchDownTime && this.screenTurningOnTime == timeStatData.screenTurningOnTime && this.screenTurnedOnTime == timeStatData.screenTurnedOnTime && this.acquiredImageTime == timeStatData.acquiredImageTime && this.authenticatedTime == timeStatData.authenticatedTime && this.keyguardDoneTime == timeStatData.keyguardDoneTime && this.systemUIKeyguardGoingAwayTime == timeStatData.systemUIKeyguardGoingAwayTime && this.startKeyguardExitAnimationTime == timeStatData.startKeyguardExitAnimationTime && this.endKeyguardExitAnimationTime == timeStatData.endKeyguardExitAnimationTime && this.keyguardGoneTime == timeStatData.keyguardGoneTime && this.keyguardViewInvisibleTime == timeStatData.keyguardViewInvisibleTime && this.keyguardLayerHideTime == timeStatData.keyguardLayerHideTime && this.finishedTime == timeStatData.finishedTime && this.stage1CostTime == timeStatData.stage1CostTime && this.stage2CostTime == timeStatData.stage2CostTime && this.stage3CostTime == timeStatData.stage3CostTime && this.totalCostTime == timeStatData.totalCostTime && this.stage4CostTime == timeStatData.stage4CostTime && this.stage5CostTime == timeStatData.stage5CostTime && this.stage6CostTime == timeStatData.stage6CostTime;
        }

        public final long getAcquiredImageTime() {
            return this.acquiredImageTime;
        }

        public final long getAuthenticatedTime() {
            return this.authenticatedTime;
        }

        public final long getEndKeyguardExitAnimationTime() {
            return this.endKeyguardExitAnimationTime;
        }

        public final long getFinishedTime() {
            return this.finishedTime;
        }

        public final long getKeyguardDoneTime() {
            return this.keyguardDoneTime;
        }

        public final long getKeyguardGoneTime() {
            return this.keyguardGoneTime;
        }

        public final long getKeyguardLayerHideTime() {
            return this.keyguardLayerHideTime;
        }

        public final long getKeyguardViewInvisibleTime() {
            return this.keyguardViewInvisibleTime;
        }

        public final long getLogTime() {
            return this.logTime;
        }

        public final int getLogType() {
            return this.logType;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getRepotType() {
            return this.repotType;
        }

        public final long getScreenTurnedOnTime() {
            return this.screenTurnedOnTime;
        }

        public final long getScreenTurningOnTime() {
            return this.screenTurningOnTime;
        }

        public final long getStage1CostTime() {
            return this.stage1CostTime;
        }

        public final long getStage2CostTime() {
            return this.stage2CostTime;
        }

        public final long getStage3CostTime() {
            return this.stage3CostTime;
        }

        public final long getStage4CostTime() {
            return this.stage4CostTime;
        }

        public final long getStage5CostTime() {
            return this.stage5CostTime;
        }

        public final long getStage6CostTime() {
            return this.stage6CostTime;
        }

        public final long getStartKeyguardExitAnimationTime() {
            return this.startKeyguardExitAnimationTime;
        }

        public final long getSystemUIKeyguardGoingAwayTime() {
            return this.systemUIKeyguardGoingAwayTime;
        }

        public final long getTotalCostTime() {
            return this.totalCostTime;
        }

        public final long getTouchDownTime() {
            return this.touchDownTime;
        }

        public final int getUnlockType() {
            return this.unlockType;
        }

        public final int hashCode() {
            return Long.hashCode(this.stage6CostTime) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.unlockType, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.repotType, ChangeSize$$ExternalSyntheticOutline0.m(Integer.hashCode(this.logType) * 31, 31, this.logTime), 31), 31, this.packageName), 31), 31, this.touchDownTime), 31, this.screenTurningOnTime), 31, this.screenTurnedOnTime), 31, this.acquiredImageTime), 31, this.authenticatedTime), 31, this.keyguardDoneTime), 31, this.systemUIKeyguardGoingAwayTime), 31, this.startKeyguardExitAnimationTime), 31, this.endKeyguardExitAnimationTime), 31, this.keyguardGoneTime), 31, this.keyguardViewInvisibleTime), 31, this.keyguardLayerHideTime), 31, this.finishedTime), 31, this.stage1CostTime), 31, this.stage2CostTime), 31, this.stage3CostTime), 31, this.totalCostTime), 31, this.stage4CostTime), 31, this.stage5CostTime);
        }

        public final void setAcquiredImageTime(long j) {
            this.acquiredImageTime = j;
        }

        public final void setAuthenticatedTime(long j) {
            this.authenticatedTime = j;
        }

        public final void setEndKeyguardExitAnimationTime(long j) {
            this.endKeyguardExitAnimationTime = j;
        }

        public final void setFinishedTime(long j) {
            this.finishedTime = j;
        }

        public final void setKeyguardDoneTime(long j) {
            this.keyguardDoneTime = j;
        }

        public final void setKeyguardGoneTime(long j) {
            this.keyguardGoneTime = j;
        }

        public final void setKeyguardLayerHideTime(long j) {
            this.keyguardLayerHideTime = j;
        }

        public final void setKeyguardViewInvisibleTime(long j) {
            this.keyguardViewInvisibleTime = j;
        }

        public final void setLogTime(long j) {
            this.logTime = j;
        }

        public final void setLogType(int i) {
            this.logType = i;
        }

        public final void setPackageName(String str) {
            this.packageName = str;
        }

        public final void setRepotType(int i) {
            this.repotType = i;
        }

        public final void setScreenTurnedOnTime(long j) {
            this.screenTurnedOnTime = j;
        }

        public final void setScreenTurningOnTime(long j) {
            this.screenTurningOnTime = j;
        }

        public final void setStage1CostTime(long j) {
            this.stage1CostTime = j;
        }

        public final void setStage2CostTime(long j) {
            this.stage2CostTime = j;
        }

        public final void setStage3CostTime(long j) {
            this.stage3CostTime = j;
        }

        public final void setStage4CostTime(long j) {
            this.stage4CostTime = j;
        }

        public final void setStage5CostTime(long j) {
            this.stage5CostTime = j;
        }

        public final void setStage6CostTime(long j) {
            this.stage6CostTime = j;
        }

        public final void setStartKeyguardExitAnimationTime(long j) {
            this.startKeyguardExitAnimationTime = j;
        }

        public final void setSystemUIKeyguardGoingAwayTime(long j) {
            this.systemUIKeyguardGoingAwayTime = j;
        }

        public final void setTotalCostTime(long j) {
            this.totalCostTime = j;
        }

        public final void setTouchDownTime(long j) {
            this.touchDownTime = j;
        }

        public final void setUnlockType(int i) {
            this.unlockType = i;
        }

        public String toString() {
            int i = this.logType;
            long j = this.logTime;
            int i2 = this.repotType;
            String str = this.packageName;
            int i3 = this.unlockType;
            long j2 = this.touchDownTime;
            long j3 = this.screenTurningOnTime;
            long j4 = this.screenTurnedOnTime;
            long j5 = this.acquiredImageTime;
            long j6 = this.authenticatedTime;
            long j7 = this.keyguardDoneTime;
            long j8 = this.systemUIKeyguardGoingAwayTime;
            long j9 = this.startKeyguardExitAnimationTime;
            long j10 = this.endKeyguardExitAnimationTime;
            long j11 = this.keyguardGoneTime;
            long j12 = this.keyguardViewInvisibleTime;
            long j13 = this.keyguardLayerHideTime;
            long j14 = this.finishedTime;
            long j15 = this.stage1CostTime;
            long j16 = this.stage2CostTime;
            long j17 = this.stage3CostTime;
            long j18 = this.totalCostTime;
            long j19 = this.stage4CostTime;
            long j20 = this.stage5CostTime;
            long j21 = this.stage6CostTime;
            StringBuilder sb = new StringBuilder("TimeStatData(logType=");
            sb.append(i);
            sb.append(", logTime=");
            sb.append(j);
            sb.append(", repotType=");
            sb.append(i2);
            sb.append(", packageName=");
            sb.append(str);
            sb.append(", unlockType=");
            sb.append(i3);
            sb.append(", touchDownTime=");
            sb.append(j2);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", screenTurningOnTime=", j3, ", screenTurnedOnTime=");
            sb.append(j4);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", acquiredImageTime=", j5, ", authenticatedTime=");
            sb.append(j6);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", keyguardDoneTime=", j7, ", systemUIKeyguardGoingAwayTime=");
            sb.append(j8);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", startKeyguardExitAnimationTime=", j9, ", endKeyguardExitAnimationTime=");
            sb.append(j10);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", keyguardGoneTime=", j11, ", keyguardViewInvisibleTime=");
            sb.append(j12);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", keyguardLayerHideTime=", j13, ", finishedTime=");
            sb.append(j14);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", stage1CostTime=", j15, ", stage2CostTime=");
            sb.append(j16);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", stage3CostTime=", j17, ", totalCostTime=");
            sb.append(j18);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ", stage4CostTime=", j19, ", stage5CostTime=");
            sb.append(j20);
            sb.append(", stage6CostTime=");
            sb.append(j21);
            sb.append(")");
            return sb.toString();
        }
    }

    public static void resetStat() {
        authenticatedByFingerprint = false;
        fingerprintFirstPressedDown = false;
        mWakeupFromSleep = false;
        onTouchDownTime = 0L;
        onAcquiredImageTime = 0L;
        onAuthenticatedTime = 0L;
        onKeyguardDoneTime = 0L;
        onSystemUIKeyguardGoingAwayTime = 0L;
        onStartKeyguardExitAnimationTime = 0L;
        onEndKeyguardExitAnimationTime = 0L;
        onKeyguardGoneTime = 0L;
        onKeyguardViewInvisibleTime = 0L;
        onFinishedTime = 0L;
        onKeyguardLayerHideTime = 0L;
    }

    public final void recordFinishedTime() {
        FingerPrintTimeStat fingerPrintTimeStat;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        onFinishedTime = jElapsedRealtime;
        if (authenticatedByFingerprint) {
            long j = onAcquiredImageTime;
            long j2 = onTouchDownTime;
            long j3 = j - j2;
            long j4 = onAuthenticatedTime;
            long j5 = j4 - j;
            long j6 = jElapsedRealtime - j4;
            long j7 = jElapsedRealtime - j2;
            long j8 = onSystemUIKeyguardGoingAwayTime;
            long j9 = j8 - j4;
            long j10 = onStartKeyguardExitAnimationTime;
            long j11 = j10 - j8;
            long j12 = onKeyguardLayerHideTime;
            long j13 = j12 - j10;
            boolean z = mWakeupFromSleep;
            String str = z ? "0" : "1";
            int i = !z ? 1 : 0;
            if (j9 < 0 || j11 < 0 || j13 < 0) {
                resetStat();
                return;
            }
            long j14 = onScreenTurningOnTime;
            long j15 = onScreenTurnedOnTime;
            long j16 = onKeyguardDoneTime;
            long j17 = onEndKeyguardExitAnimationTime;
            long j18 = onKeyguardGoneTime;
            long j19 = onKeyguardViewInvisibleTime;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(",");
            sb.append(j2);
            sb.append(",");
            sb.append(j14);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j15, ",");
            sb.append(j);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j4, ",");
            sb.append(j16);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j8, ",");
            sb.append(j10);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j17, ",");
            sb.append(j18);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j19, ",");
            sb.append(j12);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", jElapsedRealtime, ",");
            sb.append(j3);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j5, ",");
            sb.append(j6);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j7, ",");
            sb.append(j9);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sb, ",", j11, ",");
            sb.append(j13);
            mCustomOnlineStr = sb.toString();
            long j20 = onTouchDownTime;
            long j21 = onScreenTurningOnTime;
            long j22 = onScreenTurnedOnTime;
            long j23 = onAcquiredImageTime;
            long j24 = onAuthenticatedTime;
            long j25 = onKeyguardDoneTime;
            long j26 = onSystemUIKeyguardGoingAwayTime;
            long j27 = onStartKeyguardExitAnimationTime;
            long j28 = onEndKeyguardExitAnimationTime;
            long j29 = onKeyguardGoneTime;
            long j30 = onKeyguardViewInvisibleTime;
            long j31 = onKeyguardLayerHideTime;
            long j32 = onFinishedTime;
            StringBuilder sbM = SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(j20, "unlockType:", str, ",onTouchDownTime:");
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onScreenTurningOnTime:", j21, ",onScreenTurnedOnTime:");
            sbM.append(j22);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onAcquiredImageTime:", j23, ",onAuthenticatedTime:");
            sbM.append(j24);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onKeyguardDoneTime:", j25, ",onSystemUIKeyguardGoingAwayTime:");
            sbM.append(j26);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onStartKeyguardExitAnimationTime:", j27, ",onEndKeyguardExitAnimationTime:");
            sbM.append(j28);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onKeyguardGoneTime:", j29, ",onKeyguardViewInvisibleTime:");
            sbM.append(j30);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",onKeyguardLayerHideTime:", j31, ",onFinishedTime:");
            sbM.append(j32);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",stage1Cost:", j3, ",stage2Cost:");
            sbM.append(j5);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",stage3Cost:", j6, ",totalCost:");
            sbM.append(j7);
            DefaultTransitionHelper$$ExternalSyntheticOutline0.m(sbM, ",stage4Cost:", j9, ",stage5Cost:");
            sbM.append(j11);
            sbM.append(",stage6Cost:");
            sbM.append(j13);
            mCustomStr = sbM.toString();
            TimeStatData timeStatData = new TimeStatData(100067, System.currentTimeMillis(), 2, "com.android.systemui", i, onTouchDownTime, onScreenTurningOnTime, onScreenTurnedOnTime, onAcquiredImageTime, onAuthenticatedTime, onKeyguardDoneTime, onSystemUIKeyguardGoingAwayTime, onStartKeyguardExitAnimationTime, onEndKeyguardExitAnimationTime, onKeyguardGoneTime, onKeyguardViewInvisibleTime, onKeyguardLayerHideTime, onFinishedTime, j3, j5, j6, j7, j9, j11, j13);
            OplusUiOffloadThread.Companion companion = OplusUiOffloadThread.Companion;
            OplusUiOffloadThread companion2 = companion.getInstance();
            FingerPrintTimeStat$sendFpTime$1 fingerPrintTimeStat$sendFpTime$1 = new FingerPrintTimeStat$sendFpTime$1();
            fingerPrintTimeStat$sendFpTime$1.$timeStatData = timeStatData;
            VarHandle.storeStoreFence();
            companion2.submitOnThreadExecutor(fingerPrintTimeStat$sendFpTime$1);
            if ((j7 <= 1400 || mWakeupFromSleep) && (j7 <= 1800 || !mWakeupFromSleep)) {
                fingerPrintTimeStat = this;
            } else {
                OplusUiOffloadThread companion3 = companion.getInstance();
                FingerPrintTimeStat$statsLogWrite$1 fingerPrintTimeStat$statsLogWrite$1 = new FingerPrintTimeStat$statsLogWrite$1();
                fingerPrintTimeStat$statsLogWrite$1.$timeStatData = timeStatData;
                fingerPrintTimeStat = this;
                fingerPrintTimeStat$statsLogWrite$1.this$0 = fingerPrintTimeStat;
                VarHandle.storeStoreFence();
                companion3.submitOnThreadExecutor(fingerPrintTimeStat$statsLogWrite$1);
                String strM = FileProvider$$ExternalSyntheticOutline0.m("fingerprintunlock:com.android.systemui,", mCustomOnlineStr);
                OplusUiOffloadThread companion4 = companion.getInstance();
                FingerPrintTimeStat$logP$1 fingerPrintTimeStat$logP$1 = new FingerPrintTimeStat$logP$1();
                fingerPrintTimeStat$logP$1.$reportType = 2;
                fingerPrintTimeStat$logP$1.this$0 = fingerPrintTimeStat;
                fingerPrintTimeStat$logP$1.$info = strM;
                VarHandle.storeStoreFence();
                companion4.submitOnThreadExecutor(fingerPrintTimeStat$logP$1);
            }
            if ((j7 > 840 && !mWakeupFromSleep) || (j7 > 1080 && mWakeupFromSleep)) {
                TimeStatData timeStatData2 = new TimeStatData(100067, System.currentTimeMillis(), 1, "com.android.systemui", i, onTouchDownTime, onScreenTurningOnTime, onScreenTurnedOnTime, onAcquiredImageTime, onAuthenticatedTime, onKeyguardDoneTime, onSystemUIKeyguardGoingAwayTime, onStartKeyguardExitAnimationTime, onEndKeyguardExitAnimationTime, onKeyguardGoneTime, onKeyguardViewInvisibleTime, onKeyguardLayerHideTime, onFinishedTime, j3, j5, j6, j7, j9, j11, j13);
                OplusUiOffloadThread companion5 = companion.getInstance();
                FingerPrintTimeStat$statsLogWrite$1 fingerPrintTimeStat$statsLogWrite$12 = new FingerPrintTimeStat$statsLogWrite$1();
                fingerPrintTimeStat$statsLogWrite$12.$timeStatData = timeStatData2;
                fingerPrintTimeStat$statsLogWrite$12.this$0 = fingerPrintTimeStat;
                VarHandle.storeStoreFence();
                companion5.submitOnThreadExecutor(fingerPrintTimeStat$statsLogWrite$12);
                String strM2 = FileProvider$$ExternalSyntheticOutline0.m("local:fingerprintunlock,com.android.systemui,", mCustomStr);
                OplusUiOffloadThread companion6 = companion.getInstance();
                FingerPrintTimeStat$logP$1 fingerPrintTimeStat$logP$12 = new FingerPrintTimeStat$logP$1();
                fingerPrintTimeStat$logP$12.$reportType = 1;
                fingerPrintTimeStat$logP$12.this$0 = fingerPrintTimeStat;
                fingerPrintTimeStat$logP$12.$info = strM2;
                VarHandle.storeStoreFence();
                companion6.submitOnThreadExecutor(fingerPrintTimeStat$logP$12);
            }
            Log.i("QualityReport", "fingerprintunlock,com.android.systemui," + mCustomStr);
            resetStat();
        }
    }
}
