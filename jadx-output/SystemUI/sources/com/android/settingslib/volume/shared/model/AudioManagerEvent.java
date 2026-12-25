package com.android.settingslib.volume.shared.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.AudioStream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AudioManagerEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternalRingerModeChanged implements AudioManagerEvent {
        public static final InternalRingerModeChanged INSTANCE = new InternalRingerModeChanged();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof InternalRingerModeChanged);
        }

        public final int hashCode() {
            return 648091418;
        }

        public String toString() {
            return "InternalRingerModeChanged";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StreamDevicesChanged implements AudioManagerEvent {
        public static final StreamDevicesChanged INSTANCE = new StreamDevicesChanged();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof StreamDevicesChanged);
        }

        public final int hashCode() {
            return 1307421940;
        }

        public String toString() {
            return "StreamDevicesChanged";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StreamMasterMuteChanged implements AudioManagerEvent {
        public static final StreamMasterMuteChanged INSTANCE = new StreamMasterMuteChanged();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof StreamMasterMuteChanged);
        }

        public final int hashCode() {
            return 591006620;
        }

        public String toString() {
            return "StreamMasterMuteChanged";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StreamMuteChanged implements StreamAudioManagerEvent {
        public final int audioStream;

        public StreamMuteChanged(int i) {
            this.audioStream = i;
        }

        /* renamed from: copy-tLTdkI8, reason: not valid java name */
        public final StreamMuteChanged m5391copytLTdkI8(int i) {
            return new StreamMuteChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamMuteChanged)) {
                return false;
            }
            int i = ((StreamMuteChanged) obj).audioStream;
            AudioStream.Companion companion = AudioStream.Companion;
            return this.audioStream == i;
        }

        @Override // com.android.settingslib.volume.shared.model.StreamAudioManagerEvent
        /* renamed from: getAudioStream-2ffMKO0, reason: not valid java name */
        public int mo5392getAudioStream2ffMKO0() {
            return this.audioStream;
        }

        public final int hashCode() {
            AudioStream.Companion companion = AudioStream.Companion;
            return Integer.hashCode(this.audioStream);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("StreamMuteChanged(audioStream=", AudioStream.m5396toStringimpl(this.audioStream), ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StreamVolumeChanged implements StreamAudioManagerEvent {
        public final int audioStream;

        public StreamVolumeChanged(int i) {
            this.audioStream = i;
        }

        /* renamed from: copy-tLTdkI8, reason: not valid java name */
        public final StreamVolumeChanged m5393copytLTdkI8(int i) {
            return new StreamVolumeChanged(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamVolumeChanged)) {
                return false;
            }
            int i = ((StreamVolumeChanged) obj).audioStream;
            AudioStream.Companion companion = AudioStream.Companion;
            return this.audioStream == i;
        }

        @Override // com.android.settingslib.volume.shared.model.StreamAudioManagerEvent
        /* renamed from: getAudioStream-2ffMKO0 */
        public int mo5392getAudioStream2ffMKO0() {
            return this.audioStream;
        }

        public final int hashCode() {
            AudioStream.Companion companion = AudioStream.Companion;
            return Integer.hashCode(this.audioStream);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("StreamVolumeChanged(audioStream=", AudioStream.m5396toStringimpl(this.audioStream), ")");
        }
    }
}
