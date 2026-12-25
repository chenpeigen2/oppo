package com.oplus.systemui.seedlingservice.datamanager;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UiData {
    private JSONObject jsonObject = new JSONObject();

    public final JSONObject build() {
        return this.jsonObject;
    }

    public final UiData put(String str, Object obj) throws JSONException {
        this.jsonObject.put(str, obj);
        return this;
    }

    public String toString() {
        return this.jsonObject.toString();
    }
}
