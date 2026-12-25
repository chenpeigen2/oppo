package com.android.systemui.volume.dialog.sliders.domain.model;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeDialogSliderType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioSharingStream implements VolumeDialogSliderType {
        public final int audioStream;

        public AudioSharingStream(int i) {
            this.audioStream = i;
        }

        public final AudioSharingStream copy(int i) {
            return new AudioSharingStream(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AudioSharingStream) && this.audioStream == ((AudioSharingStream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.audioStream, "AudioSharingStream(audioStream=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoteMediaStream implements VolumeDialogSliderType {
        public final int audioStream;

        public RemoteMediaStream(int i) {
            this.audioStream = i;
        }

        public final RemoteMediaStream copy(int i) {
            return new RemoteMediaStream(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RemoteMediaStream) && this.audioStream == ((RemoteMediaStream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.audioStream, "RemoteMediaStream(audioStream=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Stream implements VolumeDialogSliderType {
        public final int audioStream;

        public Stream(int i) {
            this.audioStream = i;
        }

        public final Stream copy(int i) {
            return new Stream(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Stream) && this.audioStream == ((Stream) obj).audioStream;
        }

        @Override // com.android.systemui.volume.dialog.sliders.domain.model.VolumeDialogSliderType
        public int getAudioStream() {
            return this.audioStream;
        }

        public final int hashCode() {
            return Integer.hashCode(this.audioStream);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.audioStream, "Stream(audioStream=", ")");
        }
    }

    int getAudioStream();
}
