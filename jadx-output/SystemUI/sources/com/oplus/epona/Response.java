package com.oplus.epona;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Response implements Parcelable {
    public static final Parcelable.Creator<Response> CREATOR = new AnonymousClass1();
    public Object data;
    public Bundle mBundle = new Bundle();
    public int mCode;
    public String mMessage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.epona.Response$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Response response = new Response();
            response.mCode = parcel.readInt();
            response.mMessage = parcel.readString();
            response.mBundle = parcel.readBundle(Response.class.getClassLoader());
            VarHandle.storeStoreFence();
            return response;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Response[i];
        }
    }

    public Response(int i, String str) {
        this.mCode = i;
        this.mMessage = str;
    }

    public static Response defaultErrorResponse() {
        return new Response(ResponseCode.FAILED.getCode(), "somethings not yet...");
    }

    private void setBundle(Bundle bundle) {
        this.mBundle = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public int getCode() {
        return this.mCode;
    }

    public Object getData() {
        return this.data;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Successful=");
        sb.append(this.mCode == ResponseCode.SUCCESS.getCode());
        sb.append(", Message=");
        sb.append(this.mMessage);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mCode);
        parcel.writeString(this.mMessage);
        parcel.writeBundle(this.mBundle);
    }
}
