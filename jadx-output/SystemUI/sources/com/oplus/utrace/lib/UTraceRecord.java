package com.oplus.utrace.lib;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.oplus.utrace.lib.UTraceRecordV2;
import com.oplus.utrace.utils.ExceptionProtectUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UTraceRecord implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private NodeID current;
    public long endTime;
    public int hasError;
    private String info;
    private NodeID parent;
    private String spanName;
    public long startTime;
    public int status;
    private String traceID;

    /* JADX WARN: Illegal instructions before constructor call */
    public UTraceRecord(Parcel parcel) {
        String string;
        String string2;
        String string3;
        String str = (parcel == null || (string = parcel.readString()) == null) ? "" : string;
        NodeID nodeID = parcel == null ? null : (NodeID) ExceptionProtectUtilKt.readParcelableSafe(parcel, NodeID.class.getClassLoader());
        NodeID nodeID2 = nodeID == null ? new NodeID() : nodeID;
        NodeID nodeID3 = parcel == null ? null : (NodeID) ExceptionProtectUtilKt.readParcelableSafe(parcel, NodeID.class.getClassLoader());
        String str2 = (parcel == null || (string2 = parcel.readString()) == null) ? "" : string2;
        long j = parcel == null ? 0L : parcel.readLong();
        long j2 = parcel != null ? parcel.readLong() : 0L;
        Integer numValueOf = parcel == null ? null : Integer.valueOf(parcel.readInt());
        int value = numValueOf == null ? UTraceRecordV2.Status.START.getValue() : numValueOf.intValue();
        String str3 = (parcel == null || (string3 = parcel.readString()) == null) ? "" : string3;
        Integer numValueOf2 = parcel != null ? Integer.valueOf(parcel.readInt()) : null;
        this(str, nodeID2, nodeID3, str2, j, j2, value, str3, numValueOf2 == null ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : numValueOf2.intValue());
    }

    public static /* synthetic */ UTraceRecord copy$default(UTraceRecord uTraceRecord, String str, NodeID nodeID, NodeID nodeID2, String str2, long j, long j2, int i, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = uTraceRecord.traceID;
        }
        if ((i3 & 2) != 0) {
            nodeID = uTraceRecord.current;
        }
        if ((i3 & 4) != 0) {
            nodeID2 = uTraceRecord.parent;
        }
        if ((i3 & 8) != 0) {
            str2 = uTraceRecord.spanName;
        }
        if ((i3 & 16) != 0) {
            j = uTraceRecord.startTime;
        }
        if ((i3 & 32) != 0) {
            j2 = uTraceRecord.endTime;
        }
        if ((i3 & 64) != 0) {
            i = uTraceRecord.status;
        }
        if ((i3 & 128) != 0) {
            str3 = uTraceRecord.info;
        }
        if ((i3 & 256) != 0) {
            i2 = uTraceRecord.hasError;
        }
        int i4 = i2;
        int i5 = i;
        long j3 = j2;
        long j4 = j;
        NodeID nodeID3 = nodeID2;
        String str4 = str2;
        return uTraceRecord.copy(str, nodeID, nodeID3, str4, j4, j3, i5, str3, i4);
    }

    public final String component1() {
        return this.traceID;
    }

    public final NodeID component2() {
        return this.current;
    }

    public final NodeID component3() {
        return this.parent;
    }

    public final String component4() {
        return this.spanName;
    }

    public final long component5() {
        return this.startTime;
    }

    public final long component6() {
        return this.endTime;
    }

    public final int component7() {
        return this.status;
    }

    public final String component8() {
        return this.info;
    }

    public final int component9() {
        return this.hasError;
    }

    public final UTraceRecord copy(String str, NodeID nodeID, NodeID nodeID2, String str2, long j, long j2, int i, String str3, int i2) {
        return new UTraceRecord(str, nodeID, nodeID2, str2, j, j2, i, str3, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UTraceRecord)) {
            return false;
        }
        UTraceRecord uTraceRecord = (UTraceRecord) obj;
        return Intrinsics.areEqual(this.traceID, uTraceRecord.traceID) && Intrinsics.areEqual(this.current, uTraceRecord.current) && Intrinsics.areEqual(this.parent, uTraceRecord.parent) && Intrinsics.areEqual(this.spanName, uTraceRecord.spanName) && this.startTime == uTraceRecord.startTime && this.endTime == uTraceRecord.endTime && this.status == uTraceRecord.status && Intrinsics.areEqual(this.info, uTraceRecord.info) && this.hasError == uTraceRecord.hasError;
    }

    public final NodeID getCurrent() {
        return this.current;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getHasError() {
        return this.hasError;
    }

    public final String getInfo() {
        return this.info;
    }

    public final NodeID getParent() {
        return this.parent;
    }

    public final String getSpanName() {
        return this.spanName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getTraceID() {
        return this.traceID;
    }

    public int hashCode() {
        int iHashCode = (this.current.hashCode() + (this.traceID.hashCode() * 31)) * 31;
        NodeID nodeID = this.parent;
        return Integer.hashCode(this.hasError) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.status, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode + (nodeID == null ? 0 : nodeID.hashCode())) * 31, 31, this.spanName), 31, this.startTime), 31, this.endTime), 31), 31, this.info);
    }

    public final void setCurrent(NodeID nodeID) {
        this.current = nodeID;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setHasError(int i) {
        this.hasError = i;
    }

    public final void setInfo(String str) {
        this.info = str;
    }

    public final void setParent(NodeID nodeID) {
        this.parent = nodeID;
    }

    public final void setSpanName(String str) {
        this.spanName = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTraceID(String str) {
        this.traceID = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UTraceRecord(traceID='");
        sb.append(this.traceID);
        sb.append("', current=");
        sb.append(this.current.getSpanID(true));
        sb.append(", parent=");
        NodeID nodeID = this.parent;
        sb.append((Object) (nodeID == null ? null : nodeID.getSpanID(true)));
        sb.append(", spanName='");
        sb.append(this.spanName);
        sb.append("', status=");
        sb.append(this.status);
        sb.append(", info='");
        sb.append(this.info);
        sb.append("', hasError=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.hasError, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.traceID);
        parcel.writeParcelable(this.current, i);
        parcel.writeParcelable(this.parent, i);
        parcel.writeString(this.spanName);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.status);
        parcel.writeString(this.info);
        parcel.writeInt(this.hasError);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public UTraceRecord createFromParcel(Parcel parcel) {
            return new UTraceRecord(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public UTraceRecord[] newArray(int i) {
            return new UTraceRecord[i];
        }
    }

    public /* synthetic */ UTraceRecord(String str, NodeID nodeID, NodeID nodeID2, String str2, long j, long j2, int i, String str3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, nodeID, nodeID2, str2, j, j2, i, (i3 & 128) != 0 ? "" : str3, (i3 & 256) != 0 ? UTraceRecordV2.StatusError.NO_ERROR.getValue() : i2);
    }

    public UTraceRecord(String str, NodeID nodeID, NodeID nodeID2, String str2, long j, long j2, int i, String str3, int i2) {
        this.traceID = str;
        this.current = nodeID;
        this.parent = nodeID2;
        this.spanName = str2;
        this.startTime = j;
        this.endTime = j2;
        this.status = i;
        this.info = str3;
        this.hasError = i2;
    }
}
