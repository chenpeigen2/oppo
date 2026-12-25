package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QuickLaunchStatistic {
    public static final String KEYGUARD_QL_INSTALL_PKG = "ql_install_pkg";
    public static final String KEYGUARD_QL_START_APP = "ql_start_app";
    public static final String KEYGUARD_QL_START_DIRECTION = "ql_start_direction";
    private static final String QUICK_LAUNCH_LAST_STATISTIC_TIME = "ql_last_statistic_time";
    public static final String SETTING_QL_ADD = "ql_setting_add";
    public static final String SETTING_QL_APP_USING = "ql_setting_app_using";
    public static final String SETTING_QL_CHANGE = "ql_setting_change";
    public static final String SETTING_QL_DELETE = "ql_setting_delete";
    public static final String SETTING_QL_SWITCH = "ql_setting_switch";
    public static final String SETTING_QL_SWITCH_STATUS = "ql_setting_switch_status";
    public static final String TAG = "QuickLaunchStatistic";
    public static long mLastSendTime;
    public static final QuickLaunchStatistic INSTANCE = new QuickLaunchStatistic();
    private static final HashMap<String, Integer> quickLaunchStartAppMap = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic$collectDataOfInstallApp$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ String $pkg;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardStatistic.sendEventData(this.$context, "fingerprint_quick_launch_install_app", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(QuickLaunchStatistic.KEYGUARD_QL_INSTALL_PKG, this.$pkg)));
                    break;
                default:
                    KeyguardStatistic.sendEventData(this.$context, "fingerprint_quick_launch_switch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(QuickLaunchStatistic.SETTING_QL_SWITCH, this.$pkg)));
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic$collectDataOfSettingEdit$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20261 implements Runnable {
        public /* synthetic */ String $addValue;
        public /* synthetic */ String $changeValue;
        public /* synthetic */ Context $context;
        public /* synthetic */ String $deleteValue;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardStatistic.sendEventData(this.$context, "fingerprint_quick_launch_setting_edit", MapsKt__MapsKt.mapOf(TuplesKt.to(QuickLaunchStatistic.SETTING_QL_ADD, this.$addValue), TuplesKt.to(QuickLaunchStatistic.SETTING_QL_DELETE, this.$deleteValue), TuplesKt.to(QuickLaunchStatistic.SETTING_QL_CHANGE, this.$changeValue)));
            String str = this.$addValue;
            String str2 = this.$deleteValue;
            String str3 = this.$changeValue;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str3, "QuickLaunchStatistic-->", "SystemUi--Keyguard", ExifInterface$$ExternalSyntheticOutline1.m("change - addValue=", str, ", deleteValue=", str2, ", changeValue="));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.QuickLaunchStatistic$onTimeChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public final class RunnableC20271 implements Runnable {
        public /* synthetic */ Object $context;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ RunnableC20271(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    QuickLaunchStatistic quickLaunchStatistic = QuickLaunchStatistic.INSTANCE;
                    Context context = (Context) this.$context;
                    quickLaunchStatistic.getClass();
                    long longData = QuickLaunchStatistic.mLastSendTime;
                    if (longData <= 0) {
                        longData = DataStorageHelper.Companion.getInstance(context).getLongData(QuickLaunchStatistic.QUICK_LAUNCH_LAST_STATISTIC_TIME, -1L);
                        QuickLaunchStatistic.mLastSendTime = longData;
                    }
                    if (jCurrentTimeMillis - longData > 86400000) {
                        boolean z = FingerSwitchHelper.Companion.getInstance((Context) this.$context).isQuickLaunchEnable;
                        KeyguardStatistic.sendEventData((Context) this.$context, "fingerprint_quick_launch_switch_status", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(QuickLaunchStatistic.SETTING_QL_SWITCH_STATUS, String.valueOf(z))));
                        if (z) {
                            KeyguardStatistic.sendEventData((Context) this.$context, "fingerprint_quick_launch_using", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(QuickLaunchStatistic.KEYGUARD_QL_START_APP, CollectionsKt___CollectionsKt.joinToString$default(QuickLaunchStatistic.quickLaunchStartAppMap.entrySet(), "|", null, null, new QuickLaunchStatistic$onTimeChanged$1$$ExternalSyntheticLambda0(), 30))));
                        }
                        QuickLaunchStatistic.quickLaunchStartAppMap.clear();
                        Context context2 = (Context) this.$context;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        DataStorageHelper.Companion.getInstance(context2).saveLongData(QuickLaunchStatistic.QUICK_LAUNCH_LAST_STATISTIC_TIME, jCurrentTimeMillis2);
                        QuickLaunchStatistic.mLastSendTime = jCurrentTimeMillis2;
                        break;
                    }
                    break;
                case 1:
                    KeyguardStatistic.sendEventData((Context) this.$context, "fingerprint_quick_launch_setting_page", null);
                    break;
                case 2:
                    KeyguardStatistic.sendEventData((Context) this.$context, "fingerprint_quick_launch_start", null);
                    break;
                default:
                    HashMap map = QuickLaunchStatistic.quickLaunchStartAppMap;
                    String str = (String) this.$context;
                    Integer num = (Integer) QuickLaunchStatistic.quickLaunchStartAppMap.get((String) this.$context);
                    map.put(str, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    break;
            }
        }
    }

    public static final void collectDataOfInstallApp(Context context, String str) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.$pkg = str;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public static final void collectDataOfSettingStartedTimes(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20271 runnableC20271 = new RunnableC20271(1);
        runnableC20271.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20271);
    }

    public static final void collectDataOfSettingSwitch(Context context, String str) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$pkg = str;
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public static final void collectDataOfStartedAppInfo(Context context, String str, String str2) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20271 runnableC20271 = new RunnableC20271(3);
        runnableC20271.$context = str2;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20271);
    }

    public static final void collectDataOfStartedTimes(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20271 runnableC20271 = new RunnableC20271(2);
        runnableC20271.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20271);
    }

    public static final void onTimeChanged(Context context) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportUdfps()) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            RunnableC20271 runnableC20271 = new RunnableC20271(0);
            runnableC20271.$context = context;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(runnableC20271);
        }
    }

    public final void collectDataOfSettingEdit(Context context, String str, String str2, String str3) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20261 runnableC20261 = new RunnableC20261();
        runnableC20261.$addValue = str;
        runnableC20261.$deleteValue = str2;
        runnableC20261.$changeValue = str3;
        runnableC20261.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20261);
    }
}
