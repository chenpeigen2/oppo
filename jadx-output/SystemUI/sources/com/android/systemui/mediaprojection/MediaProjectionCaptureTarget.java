package com.android.systemui.mediaprojection;

import android.app.ActivityOptions;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaProjectionCaptureTarget implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private final ActivityOptions.LaunchCookie launchCookie;
    public final int taskId;

    public MediaProjectionCaptureTarget(Parcel parcel) {
        this(ActivityOptions.LaunchCookie.readFromParcel(parcel), parcel.readInt());
    }

    public final ActivityOptions.LaunchCookie component1() {
        return this.launchCookie;
    }

    public final MediaProjectionCaptureTarget copy(ActivityOptions.LaunchCookie launchCookie, int i) {
        return new MediaProjectionCaptureTarget(launchCookie, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaProjectionCaptureTarget)) {
            return false;
        }
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = (MediaProjectionCaptureTarget) obj;
        return Intrinsics.areEqual(this.launchCookie, mediaProjectionCaptureTarget.launchCookie) && this.taskId == mediaProjectionCaptureTarget.taskId;
    }

    public final ActivityOptions.LaunchCookie getLaunchCookie() {
        return this.launchCookie;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final int hashCode() {
        ActivityOptions.LaunchCookie launchCookie = this.launchCookie;
        return Integer.hashCode(this.taskId) + ((launchCookie == null ? 0 : launchCookie.hashCode()) * 31);
    }

    public String toString() {
        return "MediaProjectionCaptureTarget(launchCookie=" + this.launchCookie + ", taskId=" + this.taskId + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        ActivityOptions.LaunchCookie.writeToParcel(this.launchCookie, parcel);
        parcel.writeInt(this.taskId);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public MediaProjectionCaptureTarget createFromParcel(Parcel parcel) {
            return new MediaProjectionCaptureTarget(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MediaProjectionCaptureTarget[] newArray(int i) {
            return new MediaProjectionCaptureTarget[i];
        }
    }

    public MediaProjectionCaptureTarget(ActivityOptions.LaunchCookie launchCookie, int i) {
        this.launchCookie = launchCookie;
        this.taskId = i;
    }
}
