package com.android.wm.shell.shared.split;

import android.annotation.NonNull;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitBounds implements Parcelable {
    public static final Parcelable.Creator<SplitBounds> CREATOR = new Parcelable.Creator<SplitBounds>() { // from class: com.android.wm.shell.shared.split.SplitBounds.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SplitBounds createFromParcel(Parcel parcel) {
            return new SplitBounds(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SplitBounds[] newArray(int i) {
            return new SplitBounds[i];
        }
    };
    public static final String KEY_EXTRA_SPLIT_BOUNDS = "key_SplitBounds";
    public final boolean appsStackedVertically;
    public final float dividerHeightPercent;
    public final float dividerWidthPercent;
    public final boolean initiatedFromSeascape;
    public final float leftTaskPercent;
    public final Rect leftTopBounds;

    @Deprecated
    public final int leftTopTaskId;

    @NonNull
    public final List<Integer> leftTopTaskIds;
    public final Rect rightBottomBounds;

    @Deprecated
    public final int rightBottomTaskId;

    @NonNull
    public final List<Integer> rightBottomTaskIds;

    @SplitScreenConstants.PersistentSnapPosition
    public final int snapPosition;
    public final float topTaskPercent;
    public final Rect visualDividerBounds;

    public SplitBounds(Rect rect, Rect rect2, int i, int i2, @NonNull List<Integer> list, @NonNull List<Integer> list2, @SplitScreenConstants.PersistentSnapPosition int i3) {
        if (i == -1 || i2 == -1 || i == i2 || list.isEmpty() || list2.isEmpty()) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("The Split task ids are invalid: leftTopTaskId: ", i, i2, " rightBottomTaskId: ", " leftTopTaskId size: ");
            sbM.append(list.size());
            sbM.append(" rightBottomTaskId size: ");
            sbM.append(list2.size());
            throw new IllegalArgumentException(sbM.toString());
        }
        this.leftTopBounds = rect;
        this.rightBottomBounds = rect2;
        this.leftTopTaskIds = List.copyOf(list);
        this.rightBottomTaskIds = List.copyOf(list2);
        this.leftTopTaskId = i;
        this.rightBottomTaskId = i2;
        this.snapPosition = i3;
        if (rect2.top > rect.top) {
            this.visualDividerBounds = new Rect(rect.left, rect.bottom, rect.right, rect2.top);
            this.appsStackedVertically = true;
            this.initiatedFromSeascape = false;
        } else {
            this.visualDividerBounds = new Rect(rect.right, rect.top, rect2.left, rect.bottom);
            this.appsStackedVertically = false;
            this.initiatedFromSeascape = rect2.width() > rect.width();
        }
        float f = rect2.right - rect.left;
        float f2 = rect2.bottom - rect.top;
        this.leftTaskPercent = rect.width() / f;
        this.topTaskPercent = rect.height() / f2;
        this.dividerWidthPercent = this.visualDividerBounds.width() / f;
        this.dividerHeightPercent = this.visualDividerBounds.height() / f2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SplitBounds)) {
            return false;
        }
        SplitBounds splitBounds = (SplitBounds) obj;
        return Objects.equals(this.leftTopBounds, splitBounds.leftTopBounds) && Objects.equals(this.rightBottomBounds, splitBounds.rightBottomBounds) && this.leftTopTaskIds.equals(splitBounds.leftTopTaskIds) && this.rightBottomTaskIds.equals(splitBounds.rightBottomTaskIds) && this.snapPosition == splitBounds.snapPosition;
    }

    public float getDividerPercent() {
        return this.appsStackedVertically ? this.dividerHeightPercent : this.dividerWidthPercent;
    }

    public float getLeftTopTaskPercent() {
        return this.appsStackedVertically ? this.topTaskPercent : this.leftTaskPercent;
    }

    public float getRightBottomTaskPercent() {
        return 1.0f - (getDividerPercent() + getLeftTopTaskPercent());
    }

    public int hashCode() {
        return Objects.hash(this.leftTopBounds, this.rightBottomBounds, Integer.valueOf(this.leftTopTaskId), Integer.valueOf(this.rightBottomTaskId), this.leftTopTaskIds, this.rightBottomTaskIds);
    }

    public String toString() {
        return "LeftTop: " + this.leftTopBounds + " taskId: " + this.leftTopTaskId + ", taskIds: " + this.leftTopTaskIds + "\nRightBottom: " + this.rightBottomBounds + " taskId: " + this.rightBottomTaskId + ", taskIds: " + this.rightBottomTaskIds + "\nDivider: " + this.visualDividerBounds + "\nAppsVertical? " + this.appsStackedVertically + "\nsnapPosition: " + this.snapPosition;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedObject(this.leftTopBounds, i);
        parcel.writeTypedObject(this.rightBottomBounds, i);
        parcel.writeTypedObject(this.visualDividerBounds, i);
        parcel.writeFloat(this.topTaskPercent);
        parcel.writeFloat(this.leftTaskPercent);
        parcel.writeBoolean(this.appsStackedVertically);
        parcel.writeBoolean(this.initiatedFromSeascape);
        parcel.writeFloat(this.dividerWidthPercent);
        parcel.writeFloat(this.dividerHeightPercent);
        parcel.writeInt(this.snapPosition);
        parcel.writeInt(this.leftTopTaskId);
        parcel.writeInt(this.rightBottomTaskId);
        parcel.writeInt(this.leftTopTaskIds.size());
        Iterator<Integer> it = this.leftTopTaskIds.iterator();
        while (it.hasNext()) {
            parcel.writeInt(it.next().intValue());
        }
        parcel.writeInt(this.rightBottomTaskIds.size());
        Iterator<Integer> it2 = this.rightBottomTaskIds.iterator();
        while (it2.hasNext()) {
            parcel.writeInt(it2.next().intValue());
        }
    }

    public SplitBounds(Rect rect, Rect rect2, int i, int i2, @SplitScreenConstants.PersistentSnapPosition int i3) {
        this(rect, rect2, i, i2, Collections.singletonList(Integer.valueOf(i)), Collections.singletonList(Integer.valueOf(i2)), i3);
    }

    public SplitBounds(Parcel parcel) {
        Parcelable.Creator creator = Rect.CREATOR;
        this.leftTopBounds = (Rect) parcel.readTypedObject(creator);
        this.rightBottomBounds = (Rect) parcel.readTypedObject(creator);
        this.visualDividerBounds = (Rect) parcel.readTypedObject(creator);
        this.topTaskPercent = parcel.readFloat();
        this.leftTaskPercent = parcel.readFloat();
        this.appsStackedVertically = parcel.readBoolean();
        this.initiatedFromSeascape = parcel.readBoolean();
        this.dividerWidthPercent = parcel.readFloat();
        this.dividerHeightPercent = parcel.readFloat();
        this.snapPosition = parcel.readInt();
        this.leftTopTaskId = parcel.readInt();
        this.rightBottomTaskId = parcel.readInt();
        int i = parcel.readInt();
        this.leftTopTaskIds = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            this.leftTopTaskIds.add(Integer.valueOf(parcel.readInt()));
        }
        int i3 = parcel.readInt();
        this.rightBottomTaskIds = new ArrayList();
        for (int i4 = 0; i4 < i3; i4++) {
            this.rightBottomTaskIds.add(Integer.valueOf(parcel.readInt()));
        }
    }
}
