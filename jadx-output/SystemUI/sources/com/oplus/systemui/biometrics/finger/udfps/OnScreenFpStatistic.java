package com.oplus.systemui.biometrics.finger.udfps;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.ArrayMap;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OnScreenFpStatistic {
    private static final String CODE_KEYGUARD_FINGERPRINT_AUTHEN_ATTEMPTS_OF_FAILED = "fingerprint_unlock_failed_attempts";
    private static final String CODE_KEYGUARD_FINGERPRINT_AUTHEN_FAILED_REASON = "fingerprint_unlock_failed_reason";
    private static final String CODE_KEYGUARD_FINGERPRINT_UNLOCK_FAIL_CNT = "fingerprint_unlock_fail_cnt";
    private static final String CODE_KEYGUARD_FINGERPRINT_UNLOCK_FAIL_REASON_CNT = "fingerprint_unlock_fail_reason_cnt";
    private static final String CODE_KEYGUARD_FINGERPRINT_UNLOCK_RESULT = "fingerprint_unlock_result";
    private static final String CODE_KEYGUARD_FINGERPRINT_UNLOCK_SUCC_CNT = "fingerprint_unlock_succ_cnt";
    private static final String CODE_KEYGUARD_FINGERPRINT_UNLOCK_WITH_SCREEN_STATE = "screen_state_while_fingerprint_unlock";
    private static final String CODE_KEYGUARD_FP_AMD_SENSOR_LONG_MOVING_DURATION = "fp_amd_sensor_long_moving_duration";
    private static final String CODE_KEYGUARD_FP_AMD_SENSOR_LONG_MOVING_EVENT_TIME = "fp_amd_sensor_long_moving_event_time";
    private static final String FP_LAST_SEND_COUNT_TIMESTAMP = "last_send_fp_count_timestamp";
    private static final String FP_SCREEN_OFF_SHOW_TOTAL_TIME = "fp_screen_off_show_total_time";
    private static final String USER_DATA_FP_COLLECTION_INFO = "user_data_fp_collection_info";
    public static long mFingerprintUnlockFailCnt = 0;
    public static long mFingerprintUnlockSucceedCnt = 0;
    public static long sFpShowTotalTime = -1;
    public static long sFpShowTotalTimeCommitTimestamp = -1;
    public static final OnScreenFpStatistic INSTANCE = new OnScreenFpStatistic();
    private static Map<String, Integer> fingerprintUnlockFailReasonCntMap = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpStatistic$collectDataOfFingerprintUnlockFailed$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements BiFunction {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return Integer.valueOf(((Integer) obj).intValue() + 1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.udfps.OnScreenFpStatistic$onTimeChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes.dex */
    public final class RunnableC20251 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            OnScreenFpSwitchHelper companion;
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zIsUnlockWithFingerprintPossible = ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isUnlockWithFingerprintPossible(KeyguardUpdateMonitor.getCurrentUser());
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps() && zIsUnlockWithFingerprintPossible) {
                OnScreenFpStatistic onScreenFpStatistic = OnScreenFpStatistic.INSTANCE;
                Context context = this.$context;
                onScreenFpStatistic.getClass();
                long j = context != null ? context.getSharedPreferences(OnScreenFpStatistic.USER_DATA_FP_COLLECTION_INFO, 0).getLong(OnScreenFpStatistic.FP_LAST_SEND_COUNT_TIMESTAMP, 0L) : -1L;
                if (j == 0) {
                    OnScreenFpStatistic.access$writeFpTotalScreenOffShowTimeStamp(onScreenFpStatistic, this.$context);
                    return;
                }
                if (jCurrentTimeMillis - j <= 86400000) {
                    if (j - jCurrentTimeMillis > 86400000) {
                        OnScreenFpStatistic.access$writeFpTotalScreenOffShowTimeStamp(onScreenFpStatistic, this.$context);
                        return;
                    }
                    return;
                }
                Context context2 = this.$context;
                if (context2 != null) {
                    context2.getSharedPreferences(OnScreenFpStatistic.USER_DATA_FP_COLLECTION_INFO, 0).getLong(OnScreenFpStatistic.FP_SCREEN_OFF_SHOW_TOTAL_TIME, 0L);
                }
                Context context3 = this.$context;
                if (context3 != null) {
                    SharedPreferences.Editor editorEdit = context3.getSharedPreferences(OnScreenFpStatistic.USER_DATA_FP_COLLECTION_INFO, 0).edit();
                    editorEdit.putLong(OnScreenFpStatistic.FP_SCREEN_OFF_SHOW_TOTAL_TIME, 0L);
                    editorEdit.apply();
                }
                OnScreenFpStatistic.sFpShowTotalTime = 0L;
                OnScreenFpStatistic.access$writeFpTotalScreenOffShowTimeStamp(onScreenFpStatistic, this.$context);
                ArrayMap arrayMap = new ArrayMap(1);
                Context context4 = this.$context;
                if (context4 == null || (companion = OnScreenFpSwitchHelper.Companion.getInstance(context4)) == null || !companion.isNewStyle) {
                    arrayMap.put("fingerprint_theme_style", KeyguardUtils.Companion.getOnScreenFingerprintAnimStyle(this.$context, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE));
                } else {
                    KeyguardUtils.Companion companion2 = KeyguardUtils.Companion;
                    arrayMap.put("fingerprint_theme_style_icon", companion2.getOnScreenFingerprintAnimStyle(this.$context, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_ICON));
                    arrayMap.put("fingerprint_theme_style_press", companion2.getOnScreenFingerprintAnimStyle(this.$context, KeyguardUtils.KEY_ONSCREEN_FINGERPRINT_ANIM_STYLE_PRESS));
                }
                Context context5 = this.$context;
                ContentResolver contentResolver = context5 != null ? context5.getContentResolver() : null;
                FeatureOption.INSTANCE.getClass();
                arrayMap.put(OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION, String.valueOf(Settings.Secure.getIntForUser(contentResolver, OnScreenFpSwitchHelper.KEY_FINGERPRINT_OVERLAY_NOTIFICATION, 1 ^ (FeatureOption.isFirstApiLevelLessThanB() ? 1 : 0), -2)));
                KeyguardStatistic.sendEventData(this.$context, "fingerprint_theme_style", arrayMap);
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.put(OnScreenFpStatistic.CODE_KEYGUARD_FINGERPRINT_UNLOCK_SUCC_CNT, String.valueOf(OnScreenFpStatistic.mFingerprintUnlockSucceedCnt));
                arrayMap2.put(OnScreenFpStatistic.CODE_KEYGUARD_FINGERPRINT_UNLOCK_FAIL_CNT, String.valueOf(OnScreenFpStatistic.mFingerprintUnlockFailCnt));
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(OnScreenFpStatistic.fingerprintUnlockFailReasonCntMap.entrySet(), "|", null, null, new OnScreenFpStatistic$onTimeChanged$1$$ExternalSyntheticLambda0(), 30);
                if (strJoinToString$default.length() != 0) {
                    arrayMap2.put(OnScreenFpStatistic.CODE_KEYGUARD_FINGERPRINT_UNLOCK_FAIL_REASON_CNT, strJoinToString$default);
                }
                KeyguardStatistic.sendEventData(this.$context, "fingerprint_unlock", arrayMap2);
                OnScreenFpStatistic.resetUploadData();
            }
        }
    }

    public static final void access$writeFpTotalScreenOffShowTimeStamp(OnScreenFpStatistic onScreenFpStatistic, Context context) {
        onScreenFpStatistic.getClass();
        if (context != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(USER_DATA_FP_COLLECTION_INFO, 0).edit();
            editorEdit.putLong(FP_LAST_SEND_COUNT_TIMESTAMP, jCurrentTimeMillis);
            editorEdit.apply();
        }
    }

    public static void resetUploadData() {
        mFingerprintUnlockFailCnt = 0L;
        mFingerprintUnlockSucceedCnt = 0L;
        fingerprintUnlockFailReasonCntMap.clear();
    }

    public final void collectDataOfFingerprintUnlockFailed(Context context, boolean z, Integer num) {
        String string;
        if (num == null || (string = num.toString()) == null) {
            string = "unknown";
        }
        if (!string.equals("5")) {
            fingerprintUnlockFailReasonCntMap.merge(string, 1, AnonymousClass1.INSTANCE);
        }
        if (string.equals("5") || string.equals("7")) {
            return;
        }
        mFingerprintUnlockFailCnt++;
    }

    public final void collectDataOfFingerprintUnlockSucceed(boolean z, Context context) {
        mFingerprintUnlockSucceedCnt++;
    }

    public final void onTimeChanged(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20251 runnableC20251 = new RunnableC20251();
        runnableC20251.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20251);
    }

    public final void reportAMDSensorLongMovingTime(Context context, String str, String str2) {
        KeyguardStatistic.sendEventData(context, "amd_sensor_moving_long_time_for_fp", OplusCompatDcsUtils$$ExternalSyntheticOutline0.m(CODE_KEYGUARD_FP_AMD_SENSOR_LONG_MOVING_EVENT_TIME, str, CODE_KEYGUARD_FP_AMD_SENSOR_LONG_MOVING_DURATION, str2));
    }

    public final void writeFpScreenOffShowTotalTime(Context context, long j) {
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(USER_DATA_FP_COLLECTION_INFO, 0);
            if (sFpShowTotalTime < 0) {
                long j2 = sharedPreferences.getLong(FP_SCREEN_OFF_SHOW_TOTAL_TIME, 0L);
                sFpShowTotalTime = j2;
                sFpShowTotalTimeCommitTimestamp = j2;
            }
            long j3 = sFpShowTotalTime + j;
            sFpShowTotalTime = j3;
            if (j3 - sFpShowTotalTimeCommitTimestamp > 180000) {
                sFpShowTotalTimeCommitTimestamp = j3;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(FP_SCREEN_OFF_SHOW_TOTAL_TIME, sFpShowTotalTime);
                editorEdit.apply();
            }
        }
    }

    public final void collectDataOfFingerprintUnlockFailed(Context context, boolean z) {
        collectDataOfFingerprintUnlockFailed(context, z, null);
    }
}
