package com.oplus.util;

import android.content.Context;
import com.oplus.drs.statistics.OplusTrack;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusTrackProxyUtil {
    public static OplusTrack getTrackSplitScreen() {
        return OplusTrack.getInstance("20232");
    }

    public static OplusTrack getTrackWindowManager() {
        return OplusTrack.getInstance("20126");
    }

    public static void onCommonSplitScreen(Context context, String str, Map map) {
        getTrackSplitScreen().onCommon(context, "20232", "20232001", str, (Map<String, String>) map);
    }

    public static void onCommonWindowManager(Context context, String str, String str2, String str3, Map map) {
        getTrackWindowManager().onCommon(context, str, str2, str3, (Map<String, String>) map);
    }
}
