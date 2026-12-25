package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MediaOutputComponentModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Calling implements MediaOutputComponentModel {
        public final boolean canOpenAudioSwitcher;
        private final AudioOutputDevice device;
        public final boolean isInAudioSharing;

        public Calling(AudioOutputDevice audioOutputDevice, boolean z, boolean z2) {
            this.device = audioOutputDevice;
            this.isInAudioSharing = z;
            this.canOpenAudioSwitcher = z2;
        }

        public final AudioOutputDevice component1() {
            return this.device;
        }

        public final Calling copy(AudioOutputDevice audioOutputDevice, boolean z, boolean z2) {
            return new Calling(audioOutputDevice, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Calling)) {
                return false;
            }
            Calling calling = (Calling) obj;
            return Intrinsics.areEqual(this.device, calling.device) && this.isInAudioSharing == calling.isInAudioSharing && this.canOpenAudioSwitcher == calling.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public boolean getCanOpenAudioSwitcher() {
            return this.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public AudioOutputDevice getDevice() {
            return this.device;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.canOpenAudioSwitcher) + ChangeSize$$ExternalSyntheticOutline0.m(this.device.hashCode() * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public String toString() {
            AudioOutputDevice audioOutputDevice = this.device;
            StringBuilder sb = new StringBuilder("Calling(device=");
            sb.append(audioOutputDevice);
            sb.append(", isInAudioSharing=");
            sb.append(this.isInAudioSharing);
            sb.append(", canOpenAudioSwitcher=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.canOpenAudioSwitcher);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Idle implements MediaOutputComponentModel {
        public final boolean canOpenAudioSwitcher;
        private final AudioOutputDevice device;
        public final boolean isInAudioSharing;

        public Idle(AudioOutputDevice audioOutputDevice, boolean z, boolean z2) {
            this.device = audioOutputDevice;
            this.isInAudioSharing = z;
            this.canOpenAudioSwitcher = z2;
        }

        public final AudioOutputDevice component1() {
            return this.device;
        }

        public final Idle copy(AudioOutputDevice audioOutputDevice, boolean z, boolean z2) {
            return new Idle(audioOutputDevice, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Idle)) {
                return false;
            }
            Idle idle = (Idle) obj;
            return Intrinsics.areEqual(this.device, idle.device) && this.isInAudioSharing == idle.isInAudioSharing && this.canOpenAudioSwitcher == idle.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public boolean getCanOpenAudioSwitcher() {
            return this.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public AudioOutputDevice getDevice() {
            return this.device;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.canOpenAudioSwitcher) + ChangeSize$$ExternalSyntheticOutline0.m(this.device.hashCode() * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public String toString() {
            AudioOutputDevice audioOutputDevice = this.device;
            StringBuilder sb = new StringBuilder("Idle(device=");
            sb.append(audioOutputDevice);
            sb.append(", isInAudioSharing=");
            sb.append(this.isInAudioSharing);
            sb.append(", canOpenAudioSwitcher=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.canOpenAudioSwitcher);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaSession implements MediaOutputComponentModel {
        public final boolean canOpenAudioSwitcher;
        private final AudioOutputDevice device;
        public final boolean isInAudioSharing;
        public final boolean isPlaybackActive;
        private final MediaDeviceSession session;

        public MediaSession(MediaDeviceSession mediaDeviceSession, boolean z, AudioOutputDevice audioOutputDevice, boolean z2, boolean z3) {
            this.session = mediaDeviceSession;
            this.isPlaybackActive = z;
            this.device = audioOutputDevice;
            this.isInAudioSharing = z2;
            this.canOpenAudioSwitcher = z3;
        }

        public final MediaDeviceSession component1() {
            return this.session;
        }

        public final AudioOutputDevice component3() {
            return this.device;
        }

        public final MediaSession copy(MediaDeviceSession mediaDeviceSession, boolean z, AudioOutputDevice audioOutputDevice, boolean z2, boolean z3) {
            return new MediaSession(mediaDeviceSession, z, audioOutputDevice, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaSession)) {
                return false;
            }
            MediaSession mediaSession = (MediaSession) obj;
            return Intrinsics.areEqual(this.session, mediaSession.session) && this.isPlaybackActive == mediaSession.isPlaybackActive && Intrinsics.areEqual(this.device, mediaSession.device) && this.isInAudioSharing == mediaSession.isInAudioSharing && this.canOpenAudioSwitcher == mediaSession.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public boolean getCanOpenAudioSwitcher() {
            return this.canOpenAudioSwitcher;
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public AudioOutputDevice getDevice() {
            return this.device;
        }

        public final MediaDeviceSession getSession() {
            return this.session;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.canOpenAudioSwitcher) + ChangeSize$$ExternalSyntheticOutline0.m((this.device.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.session.hashCode() * 31, 31, this.isPlaybackActive)) * 31, 31, this.isInAudioSharing);
        }

        @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel
        public final boolean isInAudioSharing() {
            return this.isInAudioSharing;
        }

        public String toString() {
            MediaDeviceSession mediaDeviceSession = this.session;
            AudioOutputDevice audioOutputDevice = this.device;
            StringBuilder sb = new StringBuilder("MediaSession(session=");
            sb.append(mediaDeviceSession);
            sb.append(", isPlaybackActive=");
            sb.append(this.isPlaybackActive);
            sb.append(", device=");
            sb.append(audioOutputDevice);
            sb.append(", isInAudioSharing=");
            sb.append(this.isInAudioSharing);
            sb.append(", canOpenAudioSwitcher=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.canOpenAudioSwitcher);
        }
    }

    boolean getCanOpenAudioSwitcher();

    AudioOutputDevice getDevice();

    boolean isInAudioSharing();
}
