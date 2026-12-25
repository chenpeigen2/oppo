package com.oplus.flashbackmsgsdk;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaMessage extends BasicMessage {
    public static final Parcelable.Creator<MediaMessage> CREATOR = new AnonymousClass1();
    public int buttonBackgroundColor;
    public String buttonContent;
    public int buttonContentColor;
    public byte[] imageButtonContent;
    public byte[] media;
    public int mediaId;
    public int mediaType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashbackmsgsdk.MediaMessage$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            MediaMessage mediaMessage = new MediaMessage(parcel);
            mediaMessage.media = parcel.createByteArray();
            mediaMessage.mediaType = parcel.readInt();
            mediaMessage.mediaId = parcel.readInt();
            mediaMessage.buttonContent = parcel.readString();
            mediaMessage.imageButtonContent = parcel.createByteArray();
            mediaMessage.buttonBackgroundColor = parcel.readInt();
            mediaMessage.buttonContentColor = parcel.readInt();
            mediaMessage.readExternalFromParcel(parcel);
            return mediaMessage;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MediaMessage[i];
        }
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public int getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public String getButtonContent() {
        return this.buttonContent;
    }

    public int getButtonContentColor() {
        return this.buttonContentColor;
    }

    public byte[] getImageButtonContent() {
        return this.imageButtonContent;
    }

    public byte[] getMedia() {
        return this.media;
    }

    public int getMediaId() {
        return this.mediaId;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public void setButtonBackgroundColor(int i) {
        this.buttonBackgroundColor = i;
    }

    public void setButtonContent(String str) {
        this.buttonContent = str;
    }

    public void setButtonContentColor(int i) {
        this.buttonContentColor = i;
    }

    public void setImageButtonContent(byte[] bArr) {
        this.imageButtonContent = bArr;
    }

    public void setMedia(byte[] bArr) {
        this.media = bArr;
    }

    public void setMediaId(int i) {
        this.mediaId = i;
    }

    public void setMediaType(int i) {
        this.mediaType = i;
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage
    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaMessage{media=");
        sb.append(Arrays.toString(this.media));
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(", mediaId=");
        sb.append(this.mediaId);
        sb.append(", buttonContent='");
        sb.append(this.buttonContent);
        sb.append("', imageButtonContent=");
        sb.append(Arrays.toString(this.imageButtonContent));
        sb.append(", buttonBackgroundColor=");
        sb.append(this.buttonBackgroundColor);
        sb.append(", buttonContentColor=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.buttonContentColor, '}');
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByteArray(this.media);
        parcel.writeInt(this.mediaType);
        parcel.writeInt(this.mediaId);
        parcel.writeString(this.buttonContent);
        parcel.writeByteArray(this.imageButtonContent);
        parcel.writeInt(this.buttonBackgroundColor);
        parcel.writeInt(this.buttonContentColor);
        writeExternalToParcel(parcel);
    }
}
