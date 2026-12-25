package com.heytap.accessory.stream.model;

import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MultiTransferErrorMsg {
    public int[] a;
    public int b;

    public final void fromJSON(Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject((String) obj);
        JSONArray jSONArray = jSONObject.getJSONArray(PictorialAppInfo.ID);
        this.b = jSONObject.getInt("errorCode");
        jSONObject.getString("errorMsg");
        this.a = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            this.a[i] = jSONArray.getInt(i);
        }
    }

    public int getErrorCode() {
        return this.b;
    }

    public int[] getTransactionIds() {
        return this.a;
    }
}
