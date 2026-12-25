package com.android.settingslib.metadata;

import android.os.Bundle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.ui.node.LayoutNode$$ExternalSyntheticOutline0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MapStringsKt {
    public static final Map<String, String> deserializeToMap(String str) {
        if (!StringsKt__StringsJVMKt.startsWith(str, "[", false) || !StringsKt__StringsJVMKt.endsWith(str, "]", false)) {
            Path$$ExternalSyntheticBUOutline0.m("String must be enclosed in brackets [].");
            return null;
        }
        String strM = LayoutNode$$ExternalSyntheticOutline0.m(1, 1, str);
        if (strM.length() == 0) {
            return MapsKt__MapsKt.emptyMap();
        }
        List<String> listSplit = StringsKt__StringsKt.split(strM, new char[]{','}, false, (6 & 4) != 0 ? 0 : 2);
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (String str2 : listSplit) {
            List listSplit2 = StringsKt__StringsKt.split(str2, new char[]{'='}, false, (6 & 4) != 0 ? 0 : 2);
            if (listSplit2.size() != 2) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Malformed key-value pair: '", str2, "'"));
                return null;
            }
            String string = StringsKt__StringsKt.trim((String) listSplit2.get(0)).toString();
            String string2 = StringsKt__StringsKt.trim((String) listSplit2.get(1)).toString();
            if (string.length() == 0) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Key cannot be empty in pair: '", str2, "'"));
                return null;
            }
            Pair pair = TuplesKt.to(string, string2);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final Bundle toBundle(Map<String, String> map) {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static final Map<String, String> toMap(Bundle bundle) {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            if ((bundle.get(str) instanceof String) && (string = bundle.getString(str)) != null) {
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }

    public static final String toSerializableString(Map<String, String> map) {
        return CollectionsKt___CollectionsKt.joinToString$default(map.entrySet(), ",", "[", "]", new MapStringsKt$$ExternalSyntheticLambda0(), 24);
    }
}
