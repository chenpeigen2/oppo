package com.android.wm.shell.shared.bubbles;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemovedBubble implements Parcelable {
    public static final Parcelable.Creator<RemovedBubble> CREATOR = new Creator();
    private final String key;
    private final int removalReason;

    public RemovedBubble(String str, int i) {
        this.key = str;
        this.removalReason = i;
    }

    public static /* synthetic */ RemovedBubble copy$default(RemovedBubble removedBubble, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = removedBubble.key;
        }
        if ((i2 & 2) != 0) {
            i = removedBubble.removalReason;
        }
        return removedBubble.copy(str, i);
    }

    public final String component1() {
        return this.key;
    }

    public final int component2() {
        return this.removalReason;
    }

    public final RemovedBubble copy(String str, int i) {
        return new RemovedBubble(str, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemovedBubble)) {
            return false;
        }
        RemovedBubble removedBubble = (RemovedBubble) obj;
        return Intrinsics.areEqual(this.key, removedBubble.key) && this.removalReason == removedBubble.removalReason;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getRemovalReason() {
        return this.removalReason;
    }

    public int hashCode() {
        return Integer.hashCode(this.removalReason) + (this.key.hashCode() * 31);
    }

    public String toString() {
        return ConstraintSet$$ExternalSyntheticOutline0.m(this.removalReason, "RemovedBubble(key=", this.key, ", removalReason=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.key);
        parcel.writeInt(this.removalReason);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Creator implements Parcelable.Creator<RemovedBubble> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemovedBubble createFromParcel(Parcel parcel) {
            return new RemovedBubble(parcel.readString(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemovedBubble[] newArray(int i) {
            return new RemovedBubble[i];
        }
    }
}
