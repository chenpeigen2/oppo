package com.oplus.systemui.volume.utils;

import android.content.Context;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.compatui.OplusCompatDcsUtils$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class VolumeStatisticsUtil {
    private static final String APP_NAME = "app_name";
    private static final String CLICK_DONOT_REMIND_EVENT_TIME = "click_event_time";
    private static final String CLICK_EVENT_TIME = "click_event_time";
    private static final String CLICK_TIMES_COUNT = "click_times_count";
    public static final VolumeStatisticsUtil INSTANCE = new VolumeStatisticsUtil();
    private static final String LOG_TAG = "20120";
    private static final String TAG = "VolumeStatisticsUtil";
    private static final String VOLUME_ADJUST_MEDIA_APP_ID = "volume_adjust_media_app";
    private static final String VOLUME_AFTER = "volume_after";
    private static final String VOLUME_BEFORE = "volume_before";
    private static final String VOLUME_DONOT_REMIND_DIALOG_APP_ID = "disable_safe_meida_volume_clicked";
    private static final String VOLUME_EVENT_ID = "volume_settings_btn_click";

    public static final void donotRemindAgainEvent(Context context, String str) {
        HashMap mapM = OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m("click_event_time", str);
        if (context != null) {
            OplusTrackProxyUtil.onCommon(context, LOG_TAG, VOLUME_DONOT_REMIND_DIALOG_APP_ID, mapM);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collectClick: time: ", str, " data: ", str, "VolumeStatisticsUtil-->"));
        }
    }

    public static final void uploadAppVolumeEvent(Context context, String str, String str2, String str3) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("app_name", str, VOLUME_BEFORE, str2);
        mapM.put(VOLUME_AFTER, str3);
        if (context != null) {
            OplusTrackProxyUtil.onCommon(context, LOG_TAG, VOLUME_ADJUST_MEDIA_APP_ID, mapM);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str3, "VolumeStatisticsUtil-->", "SystemUi--Volume", ExifInterface$$ExternalSyntheticOutline1.m("app volume packageName: ", str, " volumeBefore: ", str2, " volumeAfter: "));
        }
    }

    public static final void uploadBtnClickEvent(Context context, String str, String str2) {
        HashMap mapM = OplusCompatDcsUtils$$ExternalSyntheticOutline0.m("click_event_time", str, CLICK_TIMES_COUNT, str2);
        if (context != null) {
            OplusTrackProxyUtil.onCommon(context, LOG_TAG, VOLUME_EVENT_ID, mapM);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("collectClick: time: ", str, " count: ", str2, "VolumeStatisticsUtil-->"));
        }
    }
}
