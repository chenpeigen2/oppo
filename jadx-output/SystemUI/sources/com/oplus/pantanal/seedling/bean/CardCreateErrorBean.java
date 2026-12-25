package com.oplus.pantanal.seedling.bean;

import android.util.ArrayMap;
import androidx.annotation.Keep;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.communal.data.db.CommunalWidgetItem$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes8.dex */
public final class CardCreateErrorBean {
    private final String entranceName;
    private final int entranceType;
    private final int errorCode;
    private final String errorMsg;
    private final ArrayMap<String, Object> extras;
    private final String serviceId;
    private final long timestamp;

    public /* synthetic */ CardCreateErrorBean(long j, String str, int i, String str2, int i2, String str3, ArrayMap arrayMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, i, str2, i2, str3, (i3 & 64) != 0 ? null : arrayMap);
    }

    public static /* synthetic */ CardCreateErrorBean copy$default(CardCreateErrorBean cardCreateErrorBean, long j, String str, int i, String str2, int i2, String str3, ArrayMap arrayMap, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = cardCreateErrorBean.timestamp;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            str = cardCreateErrorBean.serviceId;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            i = cardCreateErrorBean.entranceType;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str2 = cardCreateErrorBean.entranceName;
        }
        String str5 = str2;
        if ((i3 & 16) != 0) {
            i2 = cardCreateErrorBean.errorCode;
        }
        return cardCreateErrorBean.copy(j2, str4, i4, str5, i2, (i3 & 32) != 0 ? cardCreateErrorBean.errorMsg : str3, (i3 & 64) != 0 ? cardCreateErrorBean.extras : arrayMap);
    }

    public final long component1() {
        return this.timestamp;
    }

    public final String component2() {
        return this.serviceId;
    }

    public final int component3() {
        return this.entranceType;
    }

    public final String component4() {
        return this.entranceName;
    }

    public final int component5() {
        return this.errorCode;
    }

    public final String component6() {
        return this.errorMsg;
    }

    public final ArrayMap<String, Object> component7() {
        return this.extras;
    }

    public final CardCreateErrorBean copy(long j, String str, int i, String str2, int i2, String str3, ArrayMap<String, Object> arrayMap) {
        return new CardCreateErrorBean(j, str, i, str2, i2, str3, arrayMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardCreateErrorBean)) {
            return false;
        }
        CardCreateErrorBean cardCreateErrorBean = (CardCreateErrorBean) obj;
        return this.timestamp == cardCreateErrorBean.timestamp && Intrinsics.areEqual(this.serviceId, cardCreateErrorBean.serviceId) && this.entranceType == cardCreateErrorBean.entranceType && Intrinsics.areEqual(this.entranceName, cardCreateErrorBean.entranceName) && this.errorCode == cardCreateErrorBean.errorCode && Intrinsics.areEqual(this.errorMsg, cardCreateErrorBean.errorMsg) && Intrinsics.areEqual(this.extras, cardCreateErrorBean.extras);
    }

    public final String getEntranceName() {
        return this.entranceName;
    }

    public final int getEntranceType() {
        return this.entranceType;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final ArrayMap<String, Object> getExtras() {
        return this.extras;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.timestamp) * 31;
        String str = this.serviceId;
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.entranceType, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.entranceName;
        int iM2 = MonoSpline$$ExternalSyntheticOutline0.m(this.errorCode, (iM + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.errorMsg;
        int iHashCode2 = (iM2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ArrayMap<String, Object> arrayMap = this.extras;
        return iHashCode2 + (arrayMap != null ? arrayMap.hashCode() : 0);
    }

    public String toString() {
        long j = this.timestamp;
        String str = this.serviceId;
        int i = this.entranceType;
        String str2 = this.entranceName;
        int i2 = this.errorCode;
        String str3 = this.errorMsg;
        ArrayMap<String, Object> arrayMap = this.extras;
        StringBuilder sbM = CommunalWidgetItem$$ExternalSyntheticOutline0.m(j, "CardCreateErrorBean(timestamp=", ", serviceId=", str);
        sbM.append(", entranceType=");
        sbM.append(i);
        sbM.append(", entranceName=");
        sbM.append(str2);
        sbM.append(", errorCode=");
        sbM.append(i2);
        sbM.append(", errorMsg=");
        sbM.append(str3);
        sbM.append(", extras=");
        sbM.append(arrayMap);
        sbM.append(")");
        return sbM.toString();
    }

    public CardCreateErrorBean(long j, String str, int i, String str2, int i2, String str3, ArrayMap<String, Object> arrayMap) {
        this.timestamp = j;
        this.serviceId = str;
        this.entranceType = i;
        this.entranceName = str2;
        this.errorCode = i2;
        this.errorMsg = str3;
        this.extras = arrayMap;
    }
}
