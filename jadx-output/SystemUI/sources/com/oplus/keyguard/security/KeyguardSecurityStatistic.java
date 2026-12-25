package com.oplus.keyguard.security;

import android.content.Context;
import com.android.keyguard.KeyguardSecurityModel;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardSecurityStatistic {
    private static final String CODE_KEYGUARD_PWD_CHECK_RESULT = "check_result";
    private static final String CODE_KEYGUARD_PWD_SECURITY_MODE = "security_mode";
    private static final String CODE_KEYGUARD_PWD_UNLOCK_FAIL_CNT = "unlock_fail_cnt";
    private static final String CODE_KEYGUARD_PWD_UNLOCK_SUCC_CNT = "unlock_succ_cnt";
    private static final String CODE_PASSWORD_TYPE = "password_type";
    private static final String CODE_SUB_UNLOCK_TYPE = "type";
    private static final String CODE_TOTAL_TIME_FOR_INPUT_PASSWORD = "total_time";
    public static final String FACE_TYPE = "face";
    public static final String FINGER_TYPE = "finger";
    public static final KeyguardSecurityStatistic INSTANCE = new KeyguardSecurityStatistic();
    private static final String KEYGUARD_SECURITY_LAST_STATISTIC_TIME = "keyguard_security_last_statistic_time";
    public static final String NUM_16_TYPE = "16num";
    public static final String NUM_4_TYPE = "4num";
    public static final String NUM_6_TYPE = "6num";
    public static final String PASSWORD_TYPE = "password";
    public static final String PATTERN_TYPE = "pattern";
    private static final String TAG = "KeyguardSecurityStatistic";
    public static int mCheckFailedNumber;
    public static int mCheckSuccessNumber;
    public static long mLastSendTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.KeyguardSecurityStatistic$onTimeChanged$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            KeyguardSecurityStatistic keyguardSecurityStatistic = KeyguardSecurityStatistic.INSTANCE;
            Context context = this.$context;
            keyguardSecurityStatistic.getClass();
            long longData = KeyguardSecurityStatistic.mLastSendTime;
            if (longData <= 0) {
                longData = DataStorageHelper.Companion.getInstance(context).getLongData(KeyguardSecurityStatistic.KEYGUARD_SECURITY_LAST_STATISTIC_TIME, -1L);
                KeyguardSecurityStatistic.mLastSendTime = longData;
            }
            if (jCurrentTimeMillis - longData > 86400000) {
                HashMap map = new HashMap();
                map.put(KeyguardSecurityStatistic.CODE_KEYGUARD_PWD_UNLOCK_SUCC_CNT, String.valueOf(KeyguardSecurityStatistic.mCheckSuccessNumber));
                map.put(KeyguardSecurityStatistic.CODE_KEYGUARD_PWD_UNLOCK_FAIL_CNT, String.valueOf(KeyguardSecurityStatistic.mCheckFailedNumber));
                KeyguardStatistic.sendEventData(this.$context, "check_inputed_pwd_in_security_view", map);
                keyguardSecurityStatistic.getClass();
                KeyguardSecurityStatistic.mCheckSuccessNumber = 0;
                KeyguardSecurityStatistic.mCheckFailedNumber = 0;
                Context context2 = this.$context;
                keyguardSecurityStatistic.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                DataStorageHelper.Companion.getInstance(context2).saveLongData(KeyguardSecurityStatistic.KEYGUARD_SECURITY_LAST_STATISTIC_TIME, jCurrentTimeMillis2);
                KeyguardSecurityStatistic.mLastSendTime = jCurrentTimeMillis2;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.KeyguardSecurityStatistic$sendOnPasswordChecked$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC19811 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ KeyguardSecurityModel.SecurityMode $securityMode;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardSecurityStatistic keyguardSecurityStatistic = KeyguardSecurityStatistic.INSTANCE;
            Context context = this.$context;
            KeyguardSecurityModel.SecurityMode securityMode = this.$securityMode;
            keyguardSecurityStatistic.getClass();
            keyguardSecurityStatistic.sendSubUnlockEvent(context, KeyguardSecurityStatistic.unlockTypeForPassword(securityMode));
        }
    }

    public static final void onTimeChanged(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }

    public static String unlockTypeForPassword(KeyguardSecurityModel.SecurityMode securityMode) {
        int iOrdinal = securityMode.ordinal();
        return iOrdinal != 2 ? iOrdinal != 4 ? iOrdinal != 7 ? iOrdinal != 8 ? "password" : NUM_6_TYPE : NUM_4_TYPE : NUM_16_TYPE : PATTERN_TYPE;
    }

    public final void sendOnKeyguardUnlock(Context context) {
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        context.getClass();
        if (companion.isDefaultKeyguardInSettings(context)) {
            KeyguardStatistic.sendEventData(context, "unlock_with_default_keyguard", null);
        } else {
            KeyguardStatistic.sendEventData(context, "unlock_with_not_default_keyguard", null);
        }
    }

    public final void sendOnPasswordChecked(Context context, boolean z, KeyguardSecurityModel.SecurityMode securityMode) {
        if (z) {
            mCheckSuccessNumber++;
        } else {
            mCheckFailedNumber++;
        }
        if (z) {
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            RunnableC19811 runnableC19811 = new RunnableC19811();
            runnableC19811.$context = context;
            runnableC19811.$securityMode = securityMode;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(runnableC19811);
        }
    }

    public final void sendSubUnlockEvent(Context context, String str) {
        OplusSubDisplayUtils.Companion companion = OplusSubDisplayUtils.Companion;
        context.getClass();
        if (companion.getInstance(context).getSubDisplayShow()) {
            HashMap map = new HashMap();
            map.put("type", str);
            KeyguardStatistic.sendEventData(context, "cover_screen_unlock", map);
        }
    }

    public final void sendTotalTimeForInputPassword(Context context, long j, long j2, KeyguardSecurityModel.SecurityMode securityMode) {
        long j3 = j2 - j;
        if (j3 > 0) {
            HashMap map = new HashMap();
            map.put(CODE_PASSWORD_TYPE, unlockTypeForPassword(securityMode));
            map.put(CODE_TOTAL_TIME_FOR_INPUT_PASSWORD, String.valueOf(j3));
            KeyguardStatistic.sendEventData(context, "total_time_for_input_password", map);
        }
    }
}
