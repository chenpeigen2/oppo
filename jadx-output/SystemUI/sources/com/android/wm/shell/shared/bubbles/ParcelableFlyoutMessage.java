package com.android.wm.shell.shared.bubbles;

import android.graphics.drawable.Icon;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ParcelableFlyoutMessage implements Parcelable {
    public static final Parcelable.Creator<ParcelableFlyoutMessage> CREATOR = new Creator();
    private final Icon icon;
    private final String message;
    private final String title;

    public ParcelableFlyoutMessage(Icon icon, String str, String str2) {
        this.icon = icon;
        this.title = str;
        this.message = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.message);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator<ParcelableFlyoutMessage> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParcelableFlyoutMessage createFromParcel(Parcel parcel) {
            return new ParcelableFlyoutMessage((Icon) parcel.readParcelable(ParcelableFlyoutMessage.class.getClassLoader()), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ParcelableFlyoutMessage[] newArray(int i) {
            return new ParcelableFlyoutMessage[i];
        }
    }
}
