package com.oplus.pantanal.seedling.intelligent;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IntelligentData {
    private JSONObject businessData;
    private JSONObject data;
    private String event;
    private int eventCode;
    private SeedlingCardOptions seedlingCardOptions;
    private String serviceInstanceId;
    private long timestamp;

    public /* synthetic */ IntelligentData(long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, str, (i2 & 8) != 0 ? null : jSONObject, (i2 & 16) != 0 ? null : jSONObject2, (i2 & 32) != 0 ? null : seedlingCardOptions, (i2 & 64) != 0 ? null : str2);
    }

    public static /* synthetic */ IntelligentData copy$default(IntelligentData intelligentData, long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = intelligentData.timestamp;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            i = intelligentData.eventCode;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = intelligentData.event;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            jSONObject = intelligentData.data;
        }
        JSONObject jSONObject3 = jSONObject;
        if ((i2 & 16) != 0) {
            jSONObject2 = intelligentData.businessData;
        }
        return intelligentData.copy(j2, i3, str3, jSONObject3, jSONObject2, (i2 & 32) != 0 ? intelligentData.seedlingCardOptions : seedlingCardOptions, (i2 & 64) != 0 ? intelligentData.serviceInstanceId : str2);
    }

    public final long component1() {
        return this.timestamp;
    }

    public final int component2() {
        return this.eventCode;
    }

    public final String component3() {
        return this.event;
    }

    public final JSONObject component4() {
        return this.data;
    }

    public final JSONObject component5() {
        return this.businessData;
    }

    public final SeedlingCardOptions component6() {
        return this.seedlingCardOptions;
    }

    public final String component7() {
        return this.serviceInstanceId;
    }

    public final IntelligentData copy(long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, String str2) {
        return new IntelligentData(j, i, str, jSONObject, jSONObject2, seedlingCardOptions, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntelligentData)) {
            return false;
        }
        IntelligentData intelligentData = (IntelligentData) obj;
        return this.timestamp == intelligentData.timestamp && this.eventCode == intelligentData.eventCode && Intrinsics.areEqual(this.event, intelligentData.event) && Intrinsics.areEqual(this.data, intelligentData.data) && Intrinsics.areEqual(this.businessData, intelligentData.businessData) && Intrinsics.areEqual(this.seedlingCardOptions, intelligentData.seedlingCardOptions) && Intrinsics.areEqual(this.serviceInstanceId, intelligentData.serviceInstanceId);
    }

    public final JSONObject getBusinessData() {
        return this.businessData;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final String getEvent() {
        return this.event;
    }

    public final int getEventCode() {
        return this.eventCode;
    }

    public final SeedlingCardOptions getSeedlingCardOptions() {
        return this.seedlingCardOptions;
    }

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.eventCode, Long.hashCode(this.timestamp) * 31, 31), 31, this.event);
        JSONObject jSONObject = this.data;
        int iHashCode = (iM + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.businessData;
        int iHashCode2 = (iHashCode + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        SeedlingCardOptions seedlingCardOptions = this.seedlingCardOptions;
        int iHashCode3 = (iHashCode2 + (seedlingCardOptions == null ? 0 : seedlingCardOptions.hashCode())) * 31;
        String str = this.serviceInstanceId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final void setBusinessData(JSONObject jSONObject) {
        this.businessData = jSONObject;
    }

    public final void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    public final void setEvent(String str) {
        this.event = str;
    }

    public final void setEventCode(int i) {
        this.eventCode = i;
    }

    public final void setSeedlingCardOptions(SeedlingCardOptions seedlingCardOptions) {
        this.seedlingCardOptions = seedlingCardOptions;
    }

    public final void setServiceInstanceId(String str) {
        this.serviceInstanceId = str;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String toString() {
        long j = this.timestamp;
        int i = this.eventCode;
        String str = this.event;
        JSONObject jSONObject = this.data;
        JSONObject jSONObject2 = this.businessData;
        SeedlingCardOptions seedlingCardOptions = this.seedlingCardOptions;
        String str2 = this.serviceInstanceId;
        StringBuilder sb = new StringBuilder("IntelligentData(timestamp=");
        sb.append(j);
        sb.append(", eventCode=");
        sb.append(i);
        sb.append(", event=");
        sb.append(str);
        sb.append(", data=");
        sb.append(jSONObject);
        sb.append(", businessData=");
        sb.append(jSONObject2);
        sb.append(", seedlingCardOptions=");
        sb.append(seedlingCardOptions);
        return Fragment$5$$ExternalSyntheticOutline0.m(", serviceInstanceId=", str2, ")", sb);
    }

    public IntelligentData(long j, int i, String str, JSONObject jSONObject) {
        this(j, i, str, jSONObject, null, null, null, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, null);
    }

    public IntelligentData(long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        this(j, i, str, jSONObject, jSONObject2, null, null, 96, null);
    }

    public IntelligentData(long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        this(j, i, str, jSONObject, jSONObject2, seedlingCardOptions, null, 64, null);
    }

    public IntelligentData(long j, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, String str2) {
        this.timestamp = j;
        this.eventCode = i;
        this.event = str;
        this.data = jSONObject;
        this.businessData = jSONObject2;
        this.seedlingCardOptions = seedlingCardOptions;
        this.serviceInstanceId = str2;
    }

    public IntelligentData(long j, int i, String str) {
        this(j, i, str, null, null, null, null, 120, null);
    }
}
