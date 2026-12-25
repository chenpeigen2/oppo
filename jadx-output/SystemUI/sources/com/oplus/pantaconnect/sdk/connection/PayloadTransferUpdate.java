package com.oplus.pantaconnect.sdk.connection;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.Payload;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PayloadTransferUpdate {
    private final int errorCode;
    private final int id;
    private final Payload.Type payloadType;
    private final Status status;
    private final long totalLength;
    private final long transferredLength;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Status {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Status[] $VALUES;
        public static final Status SUCCESS = new Status("SUCCESS", 0);
        public static final Status FAILURE = new Status("FAILURE", 1);
        public static final Status CANCELED = new Status("CANCELED", 2);
        public static final Status IN_PROGRESS = new Status("IN_PROGRESS", 3);

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{SUCCESS, FAILURE, CANCELED, IN_PROGRESS};
        }

        static {
            Status[] statusArr$values = $values();
            $VALUES = statusArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr$values);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    public PayloadTransferUpdate(int i, Payload.Type type, long j, long j2, int i2, Status status) {
        this.id = i;
        this.payloadType = type;
        this.transferredLength = j;
        this.totalLength = j2;
        this.errorCode = i2;
        this.status = status;
    }

    public static /* synthetic */ PayloadTransferUpdate copy$default(PayloadTransferUpdate payloadTransferUpdate, int i, Payload.Type type, long j, long j2, int i2, Status status, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = payloadTransferUpdate.id;
        }
        if ((i3 & 2) != 0) {
            type = payloadTransferUpdate.payloadType;
        }
        if ((i3 & 4) != 0) {
            j = payloadTransferUpdate.transferredLength;
        }
        if ((i3 & 8) != 0) {
            j2 = payloadTransferUpdate.totalLength;
        }
        if ((i3 & 16) != 0) {
            i2 = payloadTransferUpdate.errorCode;
        }
        if ((i3 & 32) != 0) {
            status = payloadTransferUpdate.status;
        }
        long j3 = j2;
        long j4 = j;
        return payloadTransferUpdate.copy(i, type, j4, j3, i2, status);
    }

    public final int component1() {
        return this.id;
    }

    public final Payload.Type component2() {
        return this.payloadType;
    }

    public final long component3() {
        return this.transferredLength;
    }

    public final long component4() {
        return this.totalLength;
    }

    public final int component5() {
        return this.errorCode;
    }

    public final Status component6() {
        return this.status;
    }

    public final PayloadTransferUpdate copy(int i, Payload.Type type, long j, long j2, int i2, Status status) {
        return new PayloadTransferUpdate(i, type, j, j2, i2, status);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayloadTransferUpdate)) {
            return false;
        }
        PayloadTransferUpdate payloadTransferUpdate = (PayloadTransferUpdate) obj;
        return this.id == payloadTransferUpdate.id && this.payloadType == payloadTransferUpdate.payloadType && this.transferredLength == payloadTransferUpdate.transferredLength && this.totalLength == payloadTransferUpdate.totalLength && this.errorCode == payloadTransferUpdate.errorCode && this.status == payloadTransferUpdate.status;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final int getId() {
        return this.id;
    }

    public final Payload.Type getPayloadType() {
        return this.payloadType;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final long getTotalLength() {
        return this.totalLength;
    }

    public final long getTransferredLength() {
        return this.transferredLength;
    }

    public int hashCode() {
        return this.status.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.errorCode, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.payloadType.hashCode() + (Integer.hashCode(this.id) * 31)) * 31, 31, this.transferredLength), 31, this.totalLength), 31);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("PayloadTransferUpdate(id=");
        sbCarambola.append(this.id);
        sbCarambola.append(", payloadType=");
        sbCarambola.append(this.payloadType);
        sbCarambola.append(", transferredLength=");
        sbCarambola.append(this.transferredLength);
        sbCarambola.append(", totalLength=");
        sbCarambola.append(this.totalLength);
        sbCarambola.append(", errorCode=");
        sbCarambola.append(this.errorCode);
        sbCarambola.append(", status=");
        sbCarambola.append(this.status);
        sbCarambola.append(')');
        return sbCarambola.toString();
    }
}
