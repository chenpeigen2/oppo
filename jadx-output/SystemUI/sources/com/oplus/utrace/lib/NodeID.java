package com.oplus.utrace.lib;

import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.utrace.utils.Logs;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NodeID implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private final Lazy composedSpanId$delegate;
    private int sequence;
    private String spanID;

    public NodeID(String str) {
        Object objM10817constructorimpl;
        this();
        if (str.length() == 0) {
            this.spanID = "";
            this.sequence = -1;
            Logs.INSTANCE.e("UTrace.Sdk.NodeID", "create NodeId from json error: jsonString is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.spanID = jSONObject.optString("spanID", "");
            this.sequence = jSONObject.optInt("sequence", -1);
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        this.spanID = "";
        this.sequence = -1;
        Logs.INSTANCE.e("UTrace.Sdk.NodeID", Intrinsics.stringPlus(thM10818exceptionOrNullimpl.getMessage(), "create NodeId from json error: "), thM10818exceptionOrNullimpl);
    }

    private final String getComposedSpanId() {
        return (String) this.composedSpanId$delegate.getValue();
    }

    public static /* synthetic */ String getSpanID$default(NodeID nodeID, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return nodeID.getSpanID(z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NodeID)) {
            return false;
        }
        NodeID nodeID = (NodeID) obj;
        return Intrinsics.areEqual(nodeID.spanID, this.spanID) && nodeID.sequence == this.sequence;
    }

    public final String getSpanID(boolean z) {
        return z ? getComposedSpanId() : this.spanID;
    }

    public int hashCode() {
        return (this.spanID.hashCode() * 31) + this.sequence;
    }

    public final String toJsonString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("spanID", this.spanID);
        jSONObject.put("sequence", this.sequence);
        return jSONObject.toString();
    }

    public String toString() {
        return getComposedSpanId();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.spanID);
        parcel.writeInt(this.sequence);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public NodeID createFromParcel(Parcel parcel) {
            return new NodeID(parcel);
        }

        public final NodeID parseComposedSpanId(String str) {
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"@"}, 0, 6);
            if (str.length() < 2) {
                return new NodeID((String) listSplit$default.get(0), 0);
            }
            String str2 = (String) listSplit$default.get(0);
            String str3 = (String) listSplit$default.get(1);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
            return new NodeID(str2, (intOrNull == null ? str3.hashCode() : intOrNull.intValue()) & Integer.MAX_VALUE);
        }

        @Override // android.os.Parcelable.Creator
        public NodeID[] newArray(int i) {
            return new NodeID[i];
        }
    }

    public NodeID(String str, int i) {
        this();
        this.spanID = str;
        this.sequence = i;
    }

    public /* synthetic */ NodeID(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? -1 : i);
    }

    public NodeID(Parcel parcel) {
        Object objM10817constructorimpl;
        this();
        String str = "";
        if (parcel != null) {
            try {
                String string = parcel.readString();
                if (string != null) {
                    str = string;
                }
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.spanID = str;
        this.sequence = parcel == null ? -1 : parcel.readInt();
        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl == null) {
            return;
        }
        Logs.INSTANCE.w("UTrace.Sdk.NodeID", "parcel parse exception: " + ((Object) thM10818exceptionOrNullimpl.getMessage()) + ' ');
    }

    public NodeID() {
        this.spanID = "";
        this.sequence = -1;
        this.composedSpanId$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.utrace.lib.NodeID$composedSpanId$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.this$0.spanID + '@' + this.this$0.sequence;
            }
        });
    }
}
