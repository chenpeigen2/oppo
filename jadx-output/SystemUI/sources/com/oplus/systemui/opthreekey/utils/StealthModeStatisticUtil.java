package com.oplus.systemui.opthreekey.utils;

import android.content.Context;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StealthModeStatisticUtil {
    private static final String EVENT_DETAIL_CAMERA_PERMISSION_RESTRICTED_COUNT = "stealth_mode_camera_permission_restricted_count";
    private static final String EVENT_DETAIL_LOCATION_PERMISSION_RESTRICTED_COUNT = "stealth_mode_location_permission_restricted_count";
    private static final String EVENT_DETAIL_MICROPHONE_PERMISSION_RESTRICTED_COUNT = "stealth_mode_microphone_permission_restricted_count";
    private static final String EVENT_DETAIL_PERMISSION_RESTRICTED_WINDOW_COUNT = "stealth_mode_window_show_count";
    private static final String EVENT_ID_STEALTH_MODE_PERMISSION_RESTRICTED_STATUS = "stealth_mode_permission_restricted_status";
    private static final String EVENT_TAG = "20082";
    public static final StealthModeStatisticUtil INSTANCE = new StealthModeStatisticUtil();
    private static final AtomicInteger mStealthModePermissionRestrictedWindowCount = new AtomicInteger(0);
    private static final AtomicInteger mMicrophonePermissionRestrictedCount = new AtomicInteger(0);
    private static final AtomicInteger mCameraPermissionRestrictedCount = new AtomicInteger(0);
    private static final AtomicInteger mLocationPermissionRestrictedCount = new AtomicInteger(0);

    public static final void collectPermissionRestrictedEvent(Integer num) {
        if (num != null && num.intValue() == 1) {
            mMicrophonePermissionRestrictedCount.incrementAndGet();
            return;
        }
        if (num != null && num.intValue() == 2) {
            mCameraPermissionRestrictedCount.incrementAndGet();
        } else if (num != null && num.intValue() == 3) {
            mLocationPermissionRestrictedCount.incrementAndGet();
        }
    }

    public static final void uploadStealthModeStatus(Context context) {
        HashMap map = new HashMap();
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mStealthModePermissionRestrictedWindowCount, 0, map, EVENT_DETAIL_PERMISSION_RESTRICTED_WINDOW_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mMicrophonePermissionRestrictedCount, 0, map, EVENT_DETAIL_MICROPHONE_PERMISSION_RESTRICTED_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mCameraPermissionRestrictedCount, 0, map, EVENT_DETAIL_CAMERA_PERMISSION_RESTRICTED_COUNT);
        LockScreenStatisticUtil$$ExternalSyntheticOutline0.m(mLocationPermissionRestrictedCount, 0, map, EVENT_DETAIL_LOCATION_PERMISSION_RESTRICTED_COUNT);
        OplusTrackProxyUtil.onCommon(context, "20082", EVENT_ID_STEALTH_MODE_PERMISSION_RESTRICTED_STATUS, map);
    }
}
