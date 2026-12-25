package com.oplus.systemui.aod.aodclock.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArrayMap;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class AodUploadStatistic$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AodUploadStatistic$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Context context = (Context) obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("xz_aod_data_last_send_timestamp", 0L) > 86400000) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("AodUploadStatistic", "onTimeChanged, (now - lastTime) > interval");
                    }
                    boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
                    if (z) {
                        if (z) {
                            long j = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_xz_off_display_count", 0L);
                            ArrayMap arrayMap = new ArrayMap();
                            arrayMap.put("keyguard_xz_off_display_count", String.valueOf(j));
                            KeyguardStatistic.sendEventData(context, "xz_offdisplay_count", arrayMap);
                            long j2 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_xz_aod_notice_count_call", 0L);
                            long j3 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_xz_aod_notice_count_message", 0L);
                            long j4 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_xz_aod_notice_count_wechat", 0L);
                            ArrayMap arrayMap2 = new ArrayMap();
                            arrayMap2.put("keyguard_xz_aod_notice_count_call", String.valueOf(j2));
                            arrayMap2.put("keyguard_xz_aod_notice_count_message", String.valueOf(j3));
                            arrayMap2.put("keyguard_xz_aod_notice_count_wechat", String.valueOf(j4));
                            KeyguardStatistic.sendEventData(context, "xz_aod_notice_count", arrayMap2);
                            long j5 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_xz_aod_to_display_count", 0L);
                            ArrayMap arrayMap3 = new ArrayMap();
                            arrayMap3.put("keyguard_xz_aod_to_display_count", String.valueOf(j5));
                            KeyguardStatistic.sendEventData(context, "zx_aod_todisplay_count", arrayMap3);
                        }
                        AodUploadStatistic.writeEventTrackingData(context, "key_xz_off_display_count", false);
                        AodUploadStatistic.writeEventTrackingData(context, "key_xz_aod_notice_count_call", false);
                        AodUploadStatistic.writeEventTrackingData(context, "key_xz_aod_notice_count_message", false);
                        AodUploadStatistic.writeEventTrackingData(context, "key_xz_aod_notice_count_wechat", false);
                        AodUploadStatistic.writeEventTrackingData(context, "key_xz_aod_to_display_count", false);
                    }
                    long j6 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_panoramic_aod_wake_by_click_count", 0L);
                    long j7 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_aod_wake_by_tap_count", 0L);
                    long j8 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_aod_wake_by_tilt_count", 0L);
                    long j9 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_aod_wake_by_amd_count", 0L);
                    long j10 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_fp_wake_by_tap_count", 0L);
                    long j11 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_fp_wake_by_tilt_count", 0L);
                    long j12 = context.getSharedPreferences("user_data_aod_collection_info", 0).getLong("key_fp_wake_by_amd_count", 0L);
                    ArrayMap arrayMap4 = new ArrayMap();
                    arrayMap4.put("keyguard_panoramic_aod_wake_by_click_count", String.valueOf(j6));
                    arrayMap4.put("keyguard_aod_wake_by_tap_count", String.valueOf(j7));
                    arrayMap4.put("keyguard_aod_wake_by_tilt_count", String.valueOf(j8));
                    arrayMap4.put("keyguard_aod_wake_by_amd_count", String.valueOf(j9));
                    arrayMap4.put("keyguard_fp_wake_by_tap_count", String.valueOf(j10));
                    arrayMap4.put("keyguard_fp_wake_by_tilt_count", String.valueOf(j11));
                    arrayMap4.put("keyguard_fp_wake_by_amd_count", String.valueOf(j12));
                    arrayMap4.put("keyguard_fp_on_aod_state", String.valueOf(OnScreenFpSwitchHelper.Companion.getInstance(context).showInScreenOff ? 1 : 0));
                    KeyguardStatistic.sendEventData(context, "xz_aod_move_display_count", arrayMap4);
                    AodUploadStatistic.writeEventTrackingData(context, "key_panoramic_aod_wake_by_click_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_aod_wake_by_tap_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_aod_wake_by_tilt_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_aod_wake_by_amd_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_fp_wake_by_tap_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_fp_wake_by_tilt_count", false);
                    AodUploadStatistic.writeEventTrackingData(context, "key_fp_wake_by_amd_count", false);
                    SharedPreferences.Editor editorEdit = context.getSharedPreferences("user_data_aod_collection_info", 0).edit();
                    editorEdit.putLong("xz_aod_data_last_send_timestamp", jCurrentTimeMillis);
                    editorEdit.apply();
                    break;
                }
                break;
            case 1:
                AodUploadStatistic.writeEventTrackingData(((AodUploadStatistic.AnonymousClass1) obj).this$0.mContext, "key_xz_aod_notice_count_call", true);
                break;
            case 2:
                AodUploadStatistic.writeEventTrackingData(((AodUploadStatistic.AnonymousClass1) obj).this$0.mContext, "key_xz_aod_notice_count_wechat", true);
                break;
            default:
                AodUploadStatistic.writeEventTrackingData(((AodUploadStatistic.AnonymousClass1) obj).this$0.mContext, "key_xz_aod_notice_count_message", true);
                break;
        }
    }
}
