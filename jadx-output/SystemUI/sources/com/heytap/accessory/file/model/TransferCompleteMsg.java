package com.heytap.accessory.file.model;

import com.heytap.accessory.constant.AFConstants;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransferCompleteMsg {
    public long a;
    public int b;
    public String c;
    public String d;

    public final void fromJSON(Object obj) {
        JSONObject jSONObject = new JSONObject((String) obj);
        this.a = jSONObject.getLong(AFConstants.EXTRA_CONNECTION_ID);
        this.b = jSONObject.getInt("transactionId");
        this.c = jSONObject.getString("sourcePath");
        this.d = jSONObject.getString("destPath");
    }

    public long getConnectionId() {
        return this.a;
    }

    public String getDestPath() {
        return this.d;
    }

    public String getSourcePath() {
        return this.c;
    }

    public int getTransactionId() {
        return this.b;
    }
}
