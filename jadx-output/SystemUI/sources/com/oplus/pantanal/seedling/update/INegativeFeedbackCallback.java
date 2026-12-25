package com.oplus.pantanal.seedling.update;

import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface INegativeFeedbackCallback {
    Pair<JSONObject, SeedlingCardOptions> requestDataOnDisableEntry(String str, Map<Pair<String, String>, Integer> map);
}
