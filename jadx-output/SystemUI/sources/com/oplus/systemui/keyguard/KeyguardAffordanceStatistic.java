package com.oplus.systemui.keyguard;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.qs.tiles.CalculatorTile;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceStatistic {
    private static final String AFFORDANCE_SP_FILE_NAME = "keyguard_affordance_time_sp";
    private static final String ALIPAY_BIZSHORTCUT_ID = "9";
    private static final String ALIPAY_CAR_ID = "10";
    private static final String ALIPAY_PAY_ID = "19";
    private static final String ASSISTANT_ID = "12";
    private static final String CALCULATOR_ID = "6";
    private static final String CAMERA_ID = "2";
    private static final String DAIL_ID = "4";
    private static final String DEFAULD_ID = "-1";
    private static final String EVENT_AFFORDANCE_STATE = "keyguard_affordance_state";
    private static final String FIELD_END_AFFORDANCE = "end_affordance";
    private static final String FIELD_START_AFFORDANCE = "start_affordance";
    private static final String FLASHLIGHT_ID = "3";
    private static final String GOOGLE_PAY_SCAN_ID = "21";
    private static final String GOPAY_SCAN_ID = "25";
    private static final String HOME_CONTROLS_ID = "15";
    public static final KeyguardAffordanceStatistic INSTANCE = new KeyguardAffordanceStatistic();
    private static final String LAST_STATISTIC_AFFORDANCE_TIME = "last_statistic_affordance_time";
    private static final String MUTE_ID = "14";
    private static final String NONE_ID = "0";
    private static final String OVO_SCAN_ID = "24";
    private static final String PHONEPE_SCAN_ID = "22";
    private static final String PICTORIAL_ID = "1";
    private static final String QR_CODE_SCANNER_ID = "16";
    private static final String QUICK_ACCESS_WALLET_ID = "13";
    private static final String SHOPEEPAY_SCAN_ID = "23";
    private static final String SNAPCHAT_ID = "11";
    public static final String TAG = "KeyguardAffordanceStatistic";
    private static final String TIMER_ID = "18";
    private static final String VIDEO_CAMERA_ID = "17";
    private static final String VOICE_RECORDER_ID = "5";
    private static final String WECHAT_BIZSHORTCUT_ID = "7";
    private static final String WECHAT_CAR_ID = "8";
    private static final String WECHAT_PAY_ID = "20";
    public static long mLastSendTime;

    public static String getAffordanceId(String str) {
        if (str == null) {
            return "-1";
        }
        switch (str.hashCode()) {
            case -1994136481:
                return !str.equals("alipay_car") ? "-1" : "10";
            case -1994123981:
                return !str.equals("alipay_pay") ? "-1" : ALIPAY_PAY_ID;
            case -1367751899:
                return !str.equals("camera") ? "-1" : "2";
            case -1183073498:
                return !str.equals("flashlight") ? "-1" : "3";
            case -1164401753:
                return !str.equals("pictorial") ? "-1" : "1";
            case -1138529534:
                return !str.equals(CalculatorTile.TILE_SPEC) ? "-1" : "6";
            case -795192327:
                return !str.equals("wallet") ? "-1" : "13";
            case -471090327:
                return !str.equals("video_camera") ? "-1" : VIDEO_CAMERA_ID;
            case -454845284:
                return !str.equals("gopay_scan") ? "-1" : GOPAY_SCAN_ID;
            case -98773780:
                return !str.equals("alipay_bizshorcut") ? "-1" : "9";
            case 3075680:
                return !str.equals("dail") ? "-1" : "4";
            case 3208415:
                return !str.equals(BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN) ? "-1" : "15";
            case 3363353:
                return !str.equals("mute") ? "-1" : "14";
            case 3387192:
                return !str.equals(PersonalityData.NONE_LIVE_CLOCK) ? "-1" : "0";
            case 110364485:
                return !str.equals("timer") ? "-1" : TIMER_ID;
            case 127239114:
                return !str.equals("shopeepay_scan") ? "-1" : SHOPEEPAY_SCAN_ID;
            case 154086398:
                return !str.equals("voice_record") ? "-1" : "5";
            case 284397090:
                return !str.equals("snapchat") ? "-1" : "11";
            case 574667514:
                return !str.equals("google_pay_scan") ? "-1" : GOOGLE_PAY_SCAN_ID;
            case 798765300:
                return !str.equals("ovo_scan") ? "-1" : OVO_SCAN_ID;
            case 876619530:
                return !str.equals("qr_code_scanner") ? "-1" : "16";
            case 949221056:
                return !str.equals("wechat_bizshortcut") ? "-1" : "7";
            case 1312509273:
                return !str.equals("phonepe_scan") ? "-1" : PHONEPE_SCAN_ID;
            case 1429828318:
                return !str.equals("assistant") ? "-1" : "12";
            case 1658140475:
                return !str.equals("wechat_car") ? "-1" : "8";
            case 1658152975:
                return !str.equals("wechat_pay") ? "-1" : WECHAT_PAY_ID;
            default:
                return "-1";
        }
    }

    public static final void uploadAffordanceState(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardAffordanceStatistic-->affordance is null, return");
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        INSTANCE.getClass();
        long j = mLastSendTime;
        if (j <= 0) {
            j = context.getSharedPreferences(AFFORDANCE_SP_FILE_NAME, 0).getLong(LAST_STATISTIC_AFFORDANCE_TIME, -1L);
            mLastSendTime = j;
        }
        if (jCurrentTimeMillis - j >= 86400000) {
            HashMap map = new HashMap();
            map.put(FIELD_START_AFFORDANCE, getAffordanceId(str));
            map.put(FIELD_END_AFFORDANCE, getAffordanceId(str2));
            KeyguardStatistic.sendEventData(context, EVENT_AFFORDANCE_STATE, map);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            context.getSharedPreferences(AFFORDANCE_SP_FILE_NAME, 0).edit().putLong(LAST_STATISTIC_AFFORDANCE_TIME, jCurrentTimeMillis2).apply();
            mLastSendTime = jCurrentTimeMillis2;
        }
    }
}
