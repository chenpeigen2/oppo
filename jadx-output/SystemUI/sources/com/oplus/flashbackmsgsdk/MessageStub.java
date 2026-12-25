package com.oplus.flashbackmsgsdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageStub implements Parcelable {
    public static final Parcelable.Creator<MessageStub> CREATOR = new AnonymousClass1();
    public BasicMessage message;
    public int type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashbackmsgsdk.MessageStub$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            MessageStub messageStub = new MessageStub();
            messageStub.message = (BasicMessage) parcel.readParcelable(BasicMessage.class.getClassLoader());
            messageStub.type = parcel.readInt();
            return messageStub;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MessageStub[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public BasicMessage getMessage() {
        return this.message;
    }

    public int getType() {
        return this.type;
    }

    public void setMessage(BasicMessage basicMessage) {
        this.message = basicMessage;
    }

    public void setType(int i) {
        this.type = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageStub{message=");
        sb.append(this.message);
        sb.append(", type=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.type, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.message, i);
        parcel.writeInt(this.type);
    }
}
