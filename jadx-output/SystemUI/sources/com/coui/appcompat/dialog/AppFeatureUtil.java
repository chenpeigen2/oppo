package com.coui.appcompat.dialog;

import android.content.Context;
import android.util.Log;
import com.oplus.content.OplusFeatureConfigManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AppFeatureUtil {
    public static boolean isFoldDisplayFeature(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
        } catch (Error | Exception e) {
            Log.d("AppFeatureUtil", "Load feature_fold failed : " + e.getMessage());
            return false;
        }
    }
}
