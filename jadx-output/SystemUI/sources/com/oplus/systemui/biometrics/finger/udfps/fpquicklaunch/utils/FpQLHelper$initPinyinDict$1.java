package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import com.android.systemui.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLHelper$initPinyinDict$1 {
    public /* synthetic */ FpQLHelper this$0;

    public final Map mapping() {
        HashMap map = new HashMap();
        for (String str : this.this$0.getMContext().getResources().getStringArray(R.array.pinyin_map_dict)) {
            str.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"/"}, 0, 6);
            if (listSplit$default.size() > 1) {
                map.put(listSplit$default.get(0), CollectionsKt___CollectionsKt.drop(listSplit$default, 1).toArray(new String[0]));
            }
        }
        return map;
    }
}
