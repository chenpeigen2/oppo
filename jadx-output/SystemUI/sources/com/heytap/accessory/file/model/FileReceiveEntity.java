package com.heytap.accessory.file.model;

import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FileReceiveEntity {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public long e;

    public long getConnectionId() {
        return this.e;
    }

    public String getFileUri() {
        return this.c;
    }

    public String getPath() {
        return this.b;
    }

    public int getTransId() {
        return this.a;
    }

    public final JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PictorialAppInfo.ID, this.a);
        jSONObject.put("path", this.b);
        jSONObject.put("fileuri", this.c);
        jSONObject.put("accepted", this.d);
        jSONObject.put(AFConstants.EXTRA_CONNECTION_ID, this.e);
        return jSONObject;
    }
}
