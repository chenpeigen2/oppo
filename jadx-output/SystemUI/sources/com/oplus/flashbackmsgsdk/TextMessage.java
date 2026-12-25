package com.oplus.flashbackmsgsdk;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextMessage extends BasicMessage {
    public static final Parcelable.Creator<TextMessage> CREATOR = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashbackmsgsdk.TextMessage$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            TextMessage textMessage = new TextMessage(parcel);
            textMessage.readExternalFromParcel(parcel);
            return textMessage;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new TextMessage[i];
        }
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        writeExternalToParcel(parcel);
    }
}
