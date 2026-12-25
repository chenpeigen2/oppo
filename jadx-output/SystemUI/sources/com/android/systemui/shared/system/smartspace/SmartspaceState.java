package com.android.systemui.shared.system.smartspace;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.PropertyReference1Impl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SmartspaceState implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private Rect boundsOnScreen;
    public int selectedPage;
    public boolean visibleOnScreen;

    public SmartspaceState(Parcel parcel) {
        this.boundsOnScreen = new Rect();
        Rect rect = (Rect) parcel.readParcelable(new PropertyReference1Impl() { // from class: com.android.systemui.shared.system.smartspace.SmartspaceState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public final Object get(Object obj) {
                return obj.getClass();
            }
        }.getClass().getClassLoader());
        this.boundsOnScreen = rect == null ? new Rect() : rect;
        this.selectedPage = parcel.readInt();
        this.visibleOnScreen = parcel.readBoolean();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Rect getBoundsOnScreen() {
        return this.boundsOnScreen;
    }

    public final int getSelectedPage() {
        return this.selectedPage;
    }

    public final boolean getVisibleOnScreen() {
        return this.visibleOnScreen;
    }

    public final void setBoundsOnScreen(Rect rect) {
        this.boundsOnScreen = rect;
    }

    public final void setSelectedPage(int i) {
        this.selectedPage = i;
    }

    public final void setVisibleOnScreen(boolean z) {
        this.visibleOnScreen = z;
    }

    public String toString() {
        return "boundsOnScreen: " + this.boundsOnScreen + ", selectedPage: " + this.selectedPage + ", visibleOnScreen: " + this.visibleOnScreen;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.boundsOnScreen, 0);
        parcel.writeInt(this.selectedPage);
        parcel.writeBoolean(this.visibleOnScreen);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public SmartspaceState createFromParcel(Parcel parcel) {
            return new SmartspaceState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public SmartspaceState[] newArray(int i) {
            return new SmartspaceState[i];
        }
    }
}
