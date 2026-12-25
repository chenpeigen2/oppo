package com.oplus.pantanal.seedling.util;

import android.content.Context;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UtilsKt {
    private static final String TAG = "Utils";
    public static boolean sIsDebug;

    public static final HashMap<String, List<SeedlingCard>> deepCopySeedlingCard(Map<String, ? extends List<SeedlingCard>> map) {
        HashMap<String, List<SeedlingCard>> map2 = new HashMap<>();
        for (String str : map.keySet()) {
            List<SeedlingCard> list = map.get(str);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                arrayList.addAll(list);
            }
            map2.put(str, arrayList);
        }
        return map2;
    }

    public static final Map<String, String> genVersionNameMap() {
        HashMap map = new HashMap();
        map.put("seedling_support_ver", "4.0.7");
        return map;
    }

    public static final String generateShortUUID() {
        return StringsKt__StringsJVMKt.replace(UUID.randomUUID().toString(), "-", "", false).substring(0, 6);
    }

    public static final <T> T runWithCatch(String str, Function0 function0) {
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM == null) {
                return null;
            }
            SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("run action has error:", thM.getMessage(), Logger.INSTANCE, Bundler$$ExternalSyntheticOutline0.m(str, "_ERR"));
            return null;
        }
    }

    public static final void syncIsDebug(Context context) {
        sIsDebug = (context.getApplicationInfo() == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
        Logger.INSTANCE.i(TAG, "Utils sIsDebug sync ret: " + sIsDebug);
    }
}
