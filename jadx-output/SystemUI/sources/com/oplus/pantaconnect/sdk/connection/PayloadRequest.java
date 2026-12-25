package com.oplus.pantaconnect.sdk.connection;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.Payload;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PayloadRequest {
    private final int id;
    private final long payloadLength;
    private final String payloadName;
    private final Payload.Type payloadType;

    public PayloadRequest(int i, Payload.Type type, long j, String str) {
        this.id = i;
        this.payloadType = type;
        this.payloadLength = j;
        this.payloadName = str;
    }

    public static /* synthetic */ PayloadRequest copy$default(PayloadRequest payloadRequest, int i, Payload.Type type, long j, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = payloadRequest.id;
        }
        if ((i2 & 2) != 0) {
            type = payloadRequest.payloadType;
        }
        if ((i2 & 4) != 0) {
            j = payloadRequest.payloadLength;
        }
        if ((i2 & 8) != 0) {
            str = payloadRequest.payloadName;
        }
        String str2 = str;
        return payloadRequest.copy(i, type, j, str2);
    }

    public final int component1() {
        return this.id;
    }

    public final Payload.Type component2() {
        return this.payloadType;
    }

    public final long component3() {
        return this.payloadLength;
    }

    public final String component4() {
        return this.payloadName;
    }

    public final PayloadRequest copy(int i, Payload.Type type, long j, String str) {
        return new PayloadRequest(i, type, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayloadRequest)) {
            return false;
        }
        PayloadRequest payloadRequest = (PayloadRequest) obj;
        return this.id == payloadRequest.id && this.payloadType == payloadRequest.payloadType && this.payloadLength == payloadRequest.payloadLength && Intrinsics.areEqual(this.payloadName, payloadRequest.payloadName);
    }

    public final int getId() {
        return this.id;
    }

    public final long getPayloadLength() {
        return this.payloadLength;
    }

    public final String getPayloadName() {
        return this.payloadName;
    }

    public final Payload.Type getPayloadType() {
        return this.payloadType;
    }

    public int hashCode() {
        return this.payloadName.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.payloadType.hashCode() + (Integer.hashCode(this.id) * 31)) * 31, 31, this.payloadLength);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("PayloadRequest(id=");
        sbCarambola.append(this.id);
        sbCarambola.append(", payloadType=");
        sbCarambola.append(this.payloadType);
        sbCarambola.append(", payloadLength=");
        sbCarambola.append(this.payloadLength);
        sbCarambola.append(", payloadName=");
        return OpaqueKey$$ExternalSyntheticOutline0.m(sbCarambola, this.payloadName, ')');
    }
}
