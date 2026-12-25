package com.oplus.synergynotificationsdk.dbs;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.google.gson.annotations.SerializedName;
import com.oplus.synergynotificationsdk.contants.Constants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DataBusMessage {

    @SerializedName(Constants.KEY)
    public String key;

    @SerializedName("value")
    public String value;

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataBusMessage{key='");
        sb.append(this.key);
        sb.append("', value='");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, this.value, "'}");
    }
}
