package com.heytap.accessory.file.model;

import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FTOperateEntity {
    public final JSONObject b;

    public FTOperateEntity(JSONObject jSONObject) {
        this.b = jSONObject;
    }

    public int getOpCode() {
        return 5;
    }

    public JSONObject getParams() {
        return this.b;
    }
}
