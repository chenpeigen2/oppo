package com.heytap.accessory.file.model;

import com.google.android.setupdesign.view.GradientCircularProgressIndicator;
import com.heytap.accessory.constant.AFConstants;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TransferProgress {
    public long a = -1;
    public int b = -1;
    public long c = 0;

    public final void fromJSON(Object obj) {
        JSONObject jSONObject = new JSONObject((String) obj);
        this.a = jSONObject.getLong(AFConstants.EXTRA_CONNECTION_ID);
        this.b = jSONObject.getInt("transactionId");
        this.c = jSONObject.getLong(GradientCircularProgressIndicator.STATE_PROGRESS);
    }

    public long getConnectionId() {
        return this.a;
    }

    public long getProgress() {
        return this.c;
    }

    public int getTransactionId() {
        return this.b;
    }
}
