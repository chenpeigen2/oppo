package com.android.wm.shell.shared.bubbles;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarUpdate implements Parcelable {
    public static final String BUNDLE_KEY = "update";

    @NonNull
    public static final Parcelable.Creator<BubbleBarUpdate> CREATOR = new Parcelable.Creator<BubbleBarUpdate>() { // from class: com.android.wm.shell.shared.bubbles.BubbleBarUpdate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BubbleBarUpdate createFromParcel(Parcel parcel) {
            return new BubbleBarUpdate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BubbleBarUpdate[] newArray(int i) {
            return new BubbleBarUpdate[i];
        }
    };

    @Nullable
    public BubbleInfo addedBubble;

    @Nullable
    public BubbleBarLocation bubbleBarLocation;
    public List<String> bubbleKeysInOrder;
    public int bubbleRootTaskId;
    public List<BubbleInfo> currentBubbleList;
    public boolean expanded;
    public boolean expandedChanged;

    @Nullable
    public Point expandedViewDropTargetSize;
    public final boolean initialState;
    public List<RemovedBubble> removedBubbles;

    @Nullable
    public String selectedBubbleKey;
    public boolean shouldShowEducation;
    public boolean showOverflow;
    public boolean showOverflowChanged;
    public boolean suppressAnimation;

    @Nullable
    public String suppressedBubbleKey;

    @Nullable
    public String unsupressedBubbleKey;

    @Nullable
    public BubbleInfo updatedBubble;

    public BubbleBarUpdate(Parcel parcel) {
        this.bubbleRootTaskId = -1;
        this.removedBubbles = new ArrayList();
        this.bubbleKeysInOrder = new ArrayList();
        this.currentBubbleList = new ArrayList();
        this.initialState = parcel.readBoolean();
        this.expandedChanged = parcel.readBoolean();
        this.expanded = parcel.readBoolean();
        this.shouldShowEducation = parcel.readBoolean();
        this.selectedBubbleKey = parcel.readString();
        this.addedBubble = (BubbleInfo) parcel.readParcelable(BubbleInfo.class.getClassLoader(), BubbleInfo.class);
        this.updatedBubble = (BubbleInfo) parcel.readParcelable(BubbleInfo.class.getClassLoader(), BubbleInfo.class);
        this.suppressedBubbleKey = parcel.readString();
        this.unsupressedBubbleKey = parcel.readString();
        this.removedBubbles = parcel.readParcelableList(new ArrayList(), RemovedBubble.class.getClassLoader(), RemovedBubble.class);
        parcel.readStringList(this.bubbleKeysInOrder);
        this.currentBubbleList = parcel.readParcelableList(new ArrayList(), BubbleInfo.class.getClassLoader(), BubbleInfo.class);
        this.bubbleBarLocation = (BubbleBarLocation) parcel.readParcelable(BubbleBarLocation.class.getClassLoader(), BubbleBarLocation.class);
        this.expandedViewDropTargetSize = (Point) parcel.readParcelable(Point.class.getClassLoader(), Point.class);
        this.showOverflowChanged = parcel.readBoolean();
        this.showOverflow = parcel.readBoolean();
        this.suppressAnimation = parcel.readBoolean();
        this.bubbleRootTaskId = parcel.readInt();
    }

    public static BubbleBarUpdate createInitialState() {
        return new BubbleBarUpdate(true);
    }

    public boolean anythingChanged() {
        return (!this.expandedChanged && this.selectedBubbleKey == null && this.addedBubble == null && this.updatedBubble == null && this.removedBubbles.isEmpty() && this.bubbleKeysInOrder.isEmpty() && this.suppressedBubbleKey == null && this.unsupressedBubbleKey == null && this.currentBubbleList.isEmpty() && this.bubbleBarLocation == null && !this.showOverflowChanged) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("BubbleBarUpdate{ initialState=");
        sb.append(this.initialState);
        sb.append(" expandedChanged=");
        sb.append(this.expandedChanged);
        sb.append(" expanded=");
        sb.append(this.expanded);
        sb.append(" selectedBubbleKey=");
        sb.append(this.selectedBubbleKey);
        sb.append(" shouldShowEducation=");
        sb.append(this.shouldShowEducation);
        sb.append(" addedBubble=");
        sb.append(this.addedBubble);
        sb.append(" updatedBubble=");
        sb.append(this.updatedBubble);
        sb.append(" suppressedBubbleKey=");
        sb.append(this.suppressedBubbleKey);
        sb.append(" unsuppressedBubbleKey=");
        sb.append(this.unsupressedBubbleKey);
        sb.append(" removedBubbles=");
        sb.append(this.removedBubbles);
        sb.append(" bubbles=");
        sb.append(this.bubbleKeysInOrder);
        sb.append(" currentBubbleList=");
        sb.append(this.currentBubbleList);
        sb.append(" bubbleBarLocation=");
        sb.append(this.bubbleBarLocation);
        sb.append(" expandedViewDropTargetSize=");
        sb.append(this.expandedViewDropTargetSize);
        sb.append(" showOverflowChanged=");
        sb.append(this.showOverflowChanged);
        sb.append(" showOverflow=");
        sb.append(this.showOverflow);
        sb.append(" suppressAnimation=");
        sb.append(this.suppressAnimation);
        sb.append(" bubbleRootTaskId=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bubbleRootTaskId, " }", sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBoolean(this.initialState);
        parcel.writeBoolean(this.expandedChanged);
        parcel.writeBoolean(this.expanded);
        parcel.writeBoolean(this.shouldShowEducation);
        parcel.writeString(this.selectedBubbleKey);
        parcel.writeParcelable(this.addedBubble, i);
        parcel.writeParcelable(this.updatedBubble, i);
        parcel.writeString(this.suppressedBubbleKey);
        parcel.writeString(this.unsupressedBubbleKey);
        parcel.writeParcelableList(this.removedBubbles, i);
        parcel.writeStringList(this.bubbleKeysInOrder);
        parcel.writeParcelableList(this.currentBubbleList, i);
        parcel.writeParcelable(this.bubbleBarLocation, i);
        parcel.writeParcelable(this.expandedViewDropTargetSize, i);
        parcel.writeBoolean(this.showOverflowChanged);
        parcel.writeBoolean(this.showOverflow);
        parcel.writeBoolean(this.suppressAnimation);
        parcel.writeInt(this.bubbleRootTaskId);
    }

    private BubbleBarUpdate(boolean z) {
        this.bubbleRootTaskId = -1;
        this.removedBubbles = new ArrayList();
        this.bubbleKeysInOrder = new ArrayList();
        this.currentBubbleList = new ArrayList();
        this.initialState = z;
    }

    public BubbleBarUpdate() {
        this(false);
    }
}
