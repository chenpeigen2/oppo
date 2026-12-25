package com.oplus.flashbackmsgsdk;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonMessage extends BasicMessage {
    public static final Parcelable.Creator<ButtonMessage> CREATOR = new AnonymousClass1();
    public HashMap buttonBackgroundColors;
    public HashMap buttonContentColors;
    public HashMap buttonContents;
    public HashMap imageButtonContents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.flashbackmsgsdk.ButtonMessage$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ButtonMessage buttonMessage = new ButtonMessage(parcel);
            buttonMessage.buttonContents = (HashMap) parcel.readSerializable();
            buttonMessage.imageButtonContents = (HashMap) parcel.readSerializable();
            buttonMessage.buttonBackgroundColors = (HashMap) parcel.readSerializable();
            buttonMessage.buttonContentColors = (HashMap) parcel.readSerializable();
            buttonMessage.readExternalFromParcel(parcel);
            return buttonMessage;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ButtonMessage[i];
        }
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public HashMap<Integer, Integer> getButtonBackgroundColors() {
        return this.buttonBackgroundColors;
    }

    public HashMap<Integer, Integer> getButtonContentColors() {
        return this.buttonContentColors;
    }

    public HashMap<Integer, String> getButtonContents() {
        return this.buttonContents;
    }

    public HashMap<Integer, byte[]> getImageButtonContents() {
        return this.imageButtonContents;
    }

    public void setButtonBackgroundColors(HashMap<Integer, Integer> map) {
        this.buttonBackgroundColors = map;
    }

    public void setButtonContentColors(HashMap<Integer, Integer> map) {
        this.buttonContentColors = map;
    }

    public void setButtonContents(HashMap<Integer, String> map) {
        this.buttonContents = map;
    }

    public void setImageButtonContents(HashMap<Integer, byte[]> map) {
        this.imageButtonContents = map;
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage
    public final String toString() {
        return "ButtonMessage{buttonContents=" + this.buttonContents + ", imageButtonContents=" + this.imageButtonContents + ", buttonBackgroundColors=" + this.buttonBackgroundColors + ", buttonContentColors=" + this.buttonContentColors + '}';
    }

    @Override // com.oplus.flashbackmsgsdk.BasicMessage, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeSerializable(this.buttonContents);
        parcel.writeSerializable(this.imageButtonContents);
        parcel.writeSerializable(this.buttonBackgroundColors);
        parcel.writeSerializable(this.buttonContentColors);
        writeExternalToParcel(parcel);
    }
}
