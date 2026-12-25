package com.android.systemui.screenrecord.shared.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordingParameters implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    private final ScreenRecordingAudioSource audioSource;
    private final MediaProjectionCaptureTarget captureTarget;
    public final int displayId;
    public final int notificationId;
    public final boolean shouldShowSeconds;
    public final boolean shouldShowTaps;

    public ScreenRecordingParameters(Parcel parcel) {
        this((MediaProjectionCaptureTarget) parcel.readParcelable(MediaProjectionCaptureTarget.class.getClassLoader(), MediaProjectionCaptureTarget.class), (ScreenRecordingAudioSource) parcel.readSerializable(ScreenRecordingAudioSource.class.getClassLoader(), ScreenRecordingAudioSource.class), parcel.readInt(), parcel.readBoolean(), parcel.readBoolean(), parcel.readInt());
    }

    public final MediaProjectionCaptureTarget component1() {
        return this.captureTarget;
    }

    public final ScreenRecordingAudioSource component2() {
        return this.audioSource;
    }

    public final ScreenRecordingParameters copy(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, int i2) {
        return new ScreenRecordingParameters(mediaProjectionCaptureTarget, screenRecordingAudioSource, i, z, z2, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenRecordingParameters)) {
            return false;
        }
        ScreenRecordingParameters screenRecordingParameters = (ScreenRecordingParameters) obj;
        return Intrinsics.areEqual(this.captureTarget, screenRecordingParameters.captureTarget) && this.audioSource == screenRecordingParameters.audioSource && this.displayId == screenRecordingParameters.displayId && this.shouldShowTaps == screenRecordingParameters.shouldShowTaps && this.shouldShowSeconds == screenRecordingParameters.shouldShowSeconds && this.notificationId == screenRecordingParameters.notificationId;
    }

    public final ScreenRecordingAudioSource getAudioSource() {
        return this.audioSource;
    }

    public final MediaProjectionCaptureTarget getCaptureTarget() {
        return this.captureTarget;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int getNotificationId() {
        return this.notificationId;
    }

    public final boolean getShouldShowSeconds() {
        return this.shouldShowSeconds;
    }

    public final boolean getShouldShowTaps() {
        return this.shouldShowTaps;
    }

    public final int hashCode() {
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
        return Integer.hashCode(this.notificationId) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, (this.audioSource.hashCode() + ((mediaProjectionCaptureTarget == null ? 0 : mediaProjectionCaptureTarget.hashCode()) * 31)) * 31, 31), 31, this.shouldShowTaps), 31, this.shouldShowSeconds);
    }

    public String toString() {
        MediaProjectionCaptureTarget mediaProjectionCaptureTarget = this.captureTarget;
        ScreenRecordingAudioSource screenRecordingAudioSource = this.audioSource;
        int i = this.displayId;
        boolean z = this.shouldShowTaps;
        boolean z2 = this.shouldShowSeconds;
        int i2 = this.notificationId;
        StringBuilder sb = new StringBuilder("ScreenRecordingParameters(captureTarget=");
        sb.append(mediaProjectionCaptureTarget);
        sb.append(", audioSource=");
        sb.append(screenRecordingAudioSource);
        sb.append(", displayId=");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(i, ", shouldShowTaps=", ", shouldShowSeconds=", sb, z);
        sb.append(z2);
        sb.append(", notificationId=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.captureTarget, i);
        parcel.writeSerializable(this.audioSource);
        parcel.writeInt(this.displayId);
        parcel.writeBoolean(this.shouldShowTaps);
        parcel.writeBoolean(this.shouldShowSeconds);
        parcel.writeInt(this.notificationId);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CREATOR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public ScreenRecordingParameters createFromParcel(Parcel parcel) {
            return new ScreenRecordingParameters(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public ScreenRecordingParameters[] newArray(int i) {
            return new ScreenRecordingParameters[i];
        }
    }

    public ScreenRecordingParameters(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2) {
        this(mediaProjectionCaptureTarget, screenRecordingAudioSource, i, z, z2, 32, 0);
    }

    public ScreenRecordingParameters(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, int i2) {
        this.captureTarget = mediaProjectionCaptureTarget;
        this.audioSource = screenRecordingAudioSource;
        this.displayId = i;
        this.shouldShowTaps = z;
        this.shouldShowSeconds = z2;
        this.notificationId = i2;
    }

    public /* synthetic */ ScreenRecordingParameters(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z, boolean z2, int i2, int i3) {
        this(mediaProjectionCaptureTarget, screenRecordingAudioSource, i, z, (i2 & 16) != 0 ? false : z2, 0);
    }

    public ScreenRecordingParameters(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, ScreenRecordingAudioSource screenRecordingAudioSource, int i, boolean z) {
        this(mediaProjectionCaptureTarget, screenRecordingAudioSource, i, z, false, 48, 0);
    }
}
