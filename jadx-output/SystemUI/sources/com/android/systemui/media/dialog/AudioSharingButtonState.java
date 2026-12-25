package com.android.systemui.media.dialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingButtonState {
    public final boolean isActive;
    public final int resId;

    public AudioSharingButtonState(int i, boolean z) {
        this.resId = i;
        this.isActive = z;
    }

    public final AudioSharingButtonState copy(int i, boolean z) {
        return new AudioSharingButtonState(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioSharingButtonState)) {
            return false;
        }
        AudioSharingButtonState audioSharingButtonState = (AudioSharingButtonState) obj;
        return this.resId == audioSharingButtonState.resId && this.isActive == audioSharingButtonState.isActive;
    }

    public final int getResId() {
        return this.resId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isActive) + (Integer.hashCode(this.resId) * 31);
    }

    public String toString() {
        return "AudioSharingButtonState(resId=" + this.resId + ", isActive=" + this.isActive + ")";
    }
}
