package com.oplus.pantanal.seedling.bean;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingIntent {
    private final String action;
    private final SeedlingCardOptions cardOptions;
    private final JSONObject data;
    private final SeedlingIntentFlagEnum flag;
    private boolean isSupportMultiInstance;
    private final JSONObject options;
    private String serviceInstanceId;
    private final long timestamp;

    public /* synthetic */ SeedlingIntent(long j, String str, SeedlingIntentFlagEnum seedlingIntentFlagEnum, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? System.currentTimeMillis() : j, str, (i & 4) != 0 ? SeedlingIntentFlagEnum.START : seedlingIntentFlagEnum, (i & 8) != 0 ? null : jSONObject, (i & 16) != 0 ? null : jSONObject2, (i & 32) != 0 ? null : seedlingCardOptions);
    }

    public static /* synthetic */ SeedlingIntent copy$default(SeedlingIntent seedlingIntent, long j, String str, SeedlingIntentFlagEnum seedlingIntentFlagEnum, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions, int i, Object obj) {
        if ((i & 1) != 0) {
            j = seedlingIntent.timestamp;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = seedlingIntent.action;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            seedlingIntentFlagEnum = seedlingIntent.flag;
        }
        SeedlingIntentFlagEnum seedlingIntentFlagEnum2 = seedlingIntentFlagEnum;
        if ((i & 8) != 0) {
            jSONObject = seedlingIntent.data;
        }
        JSONObject jSONObject3 = jSONObject;
        if ((i & 16) != 0) {
            jSONObject2 = seedlingIntent.options;
        }
        JSONObject jSONObject4 = jSONObject2;
        if ((i & 32) != 0) {
            seedlingCardOptions = seedlingIntent.cardOptions;
        }
        return seedlingIntent.copy(j2, str2, seedlingIntentFlagEnum2, jSONObject3, jSONObject4, seedlingCardOptions);
    }

    public final long component1() {
        return this.timestamp;
    }

    public final String component2() {
        return this.action;
    }

    public final SeedlingIntentFlagEnum component3() {
        return this.flag;
    }

    public final JSONObject component4() {
        return this.data;
    }

    public final JSONObject component5() {
        return this.options;
    }

    public final SeedlingCardOptions component6() {
        return this.cardOptions;
    }

    public final SeedlingIntent copy(long j, String str, SeedlingIntentFlagEnum seedlingIntentFlagEnum, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        return new SeedlingIntent(j, str, seedlingIntentFlagEnum, jSONObject, jSONObject2, seedlingCardOptions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingIntent)) {
            return false;
        }
        SeedlingIntent seedlingIntent = (SeedlingIntent) obj;
        return this.timestamp == seedlingIntent.timestamp && Intrinsics.areEqual(this.action, seedlingIntent.action) && this.flag == seedlingIntent.flag && Intrinsics.areEqual(this.data, seedlingIntent.data) && Intrinsics.areEqual(this.options, seedlingIntent.options) && Intrinsics.areEqual(this.cardOptions, seedlingIntent.cardOptions);
    }

    public final String getAction() {
        return this.action;
    }

    public final SeedlingCardOptions getCardOptions() {
        return this.cardOptions;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final SeedlingIntentFlagEnum getFlag() {
        return this.flag;
    }

    public final JSONObject getOptions() {
        return this.options;
    }

    public final String getServiceInstanceId() {
        return this.serviceInstanceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = (this.flag.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Long.hashCode(this.timestamp) * 31, 31, this.action)) * 31;
        JSONObject jSONObject = this.data;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        JSONObject jSONObject2 = this.options;
        int iHashCode3 = (iHashCode2 + (jSONObject2 == null ? 0 : jSONObject2.hashCode())) * 31;
        SeedlingCardOptions seedlingCardOptions = this.cardOptions;
        return iHashCode3 + (seedlingCardOptions != null ? seedlingCardOptions.hashCode() : 0);
    }

    public final boolean isSupportMultiInstance() {
        return this.isSupportMultiInstance;
    }

    public final void setServiceInstanceId(String str) {
        this.serviceInstanceId = str;
    }

    public final void setSupportMultiInstance(boolean z) {
        this.isSupportMultiInstance = z;
    }

    public String toString() {
        long j = this.timestamp;
        String str = this.action;
        SeedlingIntentFlagEnum seedlingIntentFlagEnum = this.flag;
        JSONObject jSONObject = this.data;
        JSONObject jSONObject2 = this.options;
        SeedlingCardOptions seedlingCardOptions = this.cardOptions;
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(j, "SeedlingIntent(timestamp=", ", action=", str);
        sbM.append(", flag=");
        sbM.append(seedlingIntentFlagEnum);
        sbM.append(", data=");
        sbM.append(jSONObject);
        sbM.append(", options=");
        sbM.append(jSONObject2);
        sbM.append(", cardOptions=");
        sbM.append(seedlingCardOptions);
        sbM.append(")");
        return sbM.toString();
    }

    public SeedlingIntent(long j, String str, SeedlingIntentFlagEnum seedlingIntentFlagEnum, JSONObject jSONObject, JSONObject jSONObject2, SeedlingCardOptions seedlingCardOptions) {
        this.timestamp = j;
        this.action = str;
        this.flag = seedlingIntentFlagEnum;
        this.data = jSONObject;
        this.options = jSONObject2;
        this.cardOptions = seedlingCardOptions;
        this.serviceInstanceId = "";
    }
}
