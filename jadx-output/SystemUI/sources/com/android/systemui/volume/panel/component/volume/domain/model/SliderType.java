package com.android.systemui.volume.panel.component.volume.domain.model;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.AudioStream;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SliderType {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioSharingStream implements SliderType {
        public static final AudioSharingStream INSTANCE = new AudioSharingStream();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AudioSharingStream);
        }

        public final int hashCode() {
            return 16809646;
        }

        public String toString() {
            return "AudioSharingStream";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaDeviceCast implements SliderType {
        private final MediaDeviceSession session;

        public MediaDeviceCast(MediaDeviceSession mediaDeviceSession) {
            this.session = mediaDeviceSession;
        }

        public final MediaDeviceSession component1() {
            return this.session;
        }

        public final MediaDeviceCast copy(MediaDeviceSession mediaDeviceSession) {
            return new MediaDeviceCast(mediaDeviceSession);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MediaDeviceCast) && Intrinsics.areEqual(this.session, ((MediaDeviceCast) obj).session);
        }

        public final MediaDeviceSession getSession() {
            return this.session;
        }

        public final int hashCode() {
            return this.session.hashCode();
        }

        public String toString() {
            return "MediaDeviceCast(session=" + this.session + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Stream implements SliderType {
        public final int stream;

        public Stream(int i) {
            this.stream = i;
        }

        /* renamed from: copy-tLTdkI8, reason: not valid java name */
        public final Stream m6948copytLTdkI8(int i) {
            return new Stream(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stream)) {
                return false;
            }
            int i = ((Stream) obj).stream;
            AudioStream.Companion companion = AudioStream.Companion;
            return this.stream == i;
        }

        /* renamed from: getStream-2ffMKO0, reason: not valid java name */
        public final int m6949getStream2ffMKO0() {
            return this.stream;
        }

        public final int hashCode() {
            AudioStream.Companion companion = AudioStream.Companion;
            return Integer.hashCode(this.stream);
        }

        public String toString() {
            return Bundler$$ExternalSyntheticOutline0.m("Stream(stream=", AudioStream.m5396toStringimpl(this.stream), ")");
        }
    }
}
