package com.oplus.flexiblewindow;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FlexibleTransitionInfo implements Parcelable {
    public static final Parcelable.Creator<FlexibleTransitionInfo> CREATOR = new Parcelable.Creator<FlexibleTransitionInfo>() { // from class: com.oplus.flexiblewindow.FlexibleTransitionInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlexibleTransitionInfo createFromParcel(Parcel parcel) {
            return new FlexibleTransitionInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlexibleTransitionInfo[] newArray(int i) {
            return new FlexibleTransitionInfo[i];
        }
    };
    public Rect endRect;
    public boolean moveToBack;
    public Bundle options;
    public SurfaceControl parentLeash;
    public SurfaceControl snapshot;
    public SurfaceControl taskLeash;
    public Rect windowCrop;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        private SurfaceControl mParentLeash;
        private SurfaceControl mSnapshot;
        private SurfaceControl mTaskLeash;
        private Rect mEndRect = new Rect();
        private Rect mWindowCrop = new Rect();
        private boolean mMoveToBack = false;
        private Bundle mOptions = new Bundle();

        public FlexibleTransitionInfo build() {
            FlexibleTransitionInfo flexibleTransitionInfo = new FlexibleTransitionInfo();
            flexibleTransitionInfo.parentLeash = this.mParentLeash;
            flexibleTransitionInfo.snapshot = this.mSnapshot;
            flexibleTransitionInfo.taskLeash = this.mTaskLeash;
            flexibleTransitionInfo.endRect.set(this.mEndRect);
            flexibleTransitionInfo.windowCrop.set(this.mWindowCrop);
            flexibleTransitionInfo.moveToBack = this.mMoveToBack;
            flexibleTransitionInfo.options.putAll(this.mOptions);
            return flexibleTransitionInfo;
        }

        public Builder setEndRect(Rect rect) {
            if (rect != null) {
                this.mEndRect.set(rect);
            }
            return this;
        }

        public Builder setMoveToBack(boolean z) {
            this.mMoveToBack = z;
            return this;
        }

        public Builder setOptions(Bundle bundle) {
            if (bundle != null) {
                this.mOptions.putAll(bundle);
            }
            return this;
        }

        public Builder setParentLeash(SurfaceControl surfaceControl) {
            this.mParentLeash = surfaceControl;
            return this;
        }

        public Builder setSnapshot(SurfaceControl surfaceControl) {
            this.mSnapshot = surfaceControl;
            return this;
        }

        public Builder setTaskLeash(SurfaceControl surfaceControl) {
            this.mTaskLeash = surfaceControl;
            return this;
        }

        public Builder setWindowCrop(Rect rect) {
            if (rect != null) {
                this.mWindowCrop.set(rect);
            }
            return this;
        }
    }

    public FlexibleTransitionInfo(Parcel parcel) {
        this.endRect = new Rect();
        this.windowCrop = new Rect();
        this.moveToBack = false;
        this.options = new Bundle();
        this.parentLeash = (SurfaceControl) parcel.readParcelable(getClass().getClassLoader());
        this.snapshot = (SurfaceControl) parcel.readParcelable(getClass().getClassLoader());
        this.taskLeash = (SurfaceControl) parcel.readParcelable(getClass().getClassLoader());
        this.endRect = (Rect) parcel.readParcelable(getClass().getClassLoader());
        this.windowCrop = (Rect) parcel.readParcelable(getClass().getClassLoader());
        this.moveToBack = parcel.readBoolean();
        this.options = parcel.readBundle(getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "FlexibleTransitionInfo{parentLeash=" + this.parentLeash + ", snapshot=" + this.snapshot + ", taskLeash=" + this.taskLeash + ", endRect=" + this.endRect + ", windowCrop=" + this.windowCrop + ", moveToBack=" + this.moveToBack + ", options=" + this.options + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.parentLeash, i);
        parcel.writeParcelable(this.snapshot, i);
        parcel.writeParcelable(this.taskLeash, i);
        parcel.writeParcelable(this.endRect, i);
        parcel.writeParcelable(this.windowCrop, i);
        parcel.writeBoolean(this.moveToBack);
        parcel.writeBundle(this.options);
    }

    public FlexibleTransitionInfo() {
        this.endRect = new Rect();
        this.windowCrop = new Rect();
        this.moveToBack = false;
        this.options = new Bundle();
    }
}
