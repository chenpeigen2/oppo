package com.oplus.systemui.seedlingservice.utils;

import android.content.Context;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeedlingStatisticsUtil {
    private static final String EVENT_SEEDLING_FLASHLIGHT = "seedling_flashlight";
    public static final SeedlingStatisticsUtil INSTANCE = new SeedlingStatisticsUtil();
    private static final String KEY_ACTION = "action";
    private static final String LOG_TAG = "20082";
    private static final String TAG = "SeedlingStatisticsUtil";
    public static final String VALUE_OFF = "1";
    public static final String VALUE_ON = "0";

    private SeedlingStatisticsUtil() {
    }

    public static final void trackSeedlingFlashlight(Context context, String str) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("action", str));
        SeedlingStatisticsUtil$$ExternalSyntheticLambda0 seedlingStatisticsUtil$$ExternalSyntheticLambda0 = new SeedlingStatisticsUtil$$ExternalSyntheticLambda0();
        seedlingStatisticsUtil$$ExternalSyntheticLambda0.f$0 = mapMutableMapOf;
        VarHandle.storeStoreFence();
        LogUtil.d(TAG, seedlingStatisticsUtil$$ExternalSyntheticLambda0);
        if (context != null) {
            OplusTrackProxyUtil.onCommon(context, "20082", EVENT_SEEDLING_FLASHLIGHT, mapMutableMapOf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackSeedlingFlashlight$lambda$0(Map map) {
        return "trackSeedlingFlashlight. " + map;
    }
}
