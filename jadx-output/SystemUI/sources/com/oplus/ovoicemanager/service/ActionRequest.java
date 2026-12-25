package com.oplus.ovoicemanager.service;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ActionRequest implements Parcelable {
    public static final Parcelable.Creator<ActionRequest> CREATOR = new AnonymousClass1();
    public String actionId;
    public String callArgs;
    public String callerType;
    public String sessionCode;
    public String uriPath;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ovoicemanager.service.ActionRequest$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ActionRequest actionRequest = new ActionRequest();
            actionRequest.sessionCode = parcel.readString();
            actionRequest.callerType = parcel.readString();
            actionRequest.uriPath = parcel.readString();
            actionRequest.callArgs = parcel.readString();
            actionRequest.actionId = parcel.readString();
            return actionRequest;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ActionRequest[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public String getActionId() {
        return this.actionId;
    }

    public String getCallArgs() {
        return this.callArgs;
    }

    public String getCallerType() {
        return this.callerType;
    }

    public String getSessionCode() {
        return this.sessionCode;
    }

    public String getUriPath() {
        return this.uriPath;
    }

    public void setActionId(String str) {
        this.actionId = str;
    }

    public void setCallArgs(String str) {
        this.callArgs = str;
    }

    public void setCallerType(String str) {
        this.callerType = str;
    }

    public void setSessionCode(String str) {
        this.sessionCode = str;
    }

    public void setUriPath(String str) {
        this.uriPath = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.sessionCode);
        parcel.writeString(this.callerType);
        parcel.writeString(this.uriPath);
        parcel.writeString(this.callArgs);
        parcel.writeString(this.actionId);
    }
}
