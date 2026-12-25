package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.IMediaControllerCallback;
import android.support.v4.media.session.MediaSessionCompat;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MediaControllerCompat$Callback implements IBinder.DeathRecipient {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class StubCompat extends IMediaControllerCallback.Stub {
        private final WeakReference<MediaControllerCompat$Callback> mCallback;

        public StubCompat(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
            this.mCallback = new WeakReference<>(mediaControllerCompat$Callback);
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onCaptioningEnabledChanged(boolean z) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onEvent(String str, Bundle bundle) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onExtrasChanged(Bundle bundle) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onQueueChanged(List<MediaSessionCompat.QueueItem> list) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onQueueTitleChanged(CharSequence charSequence) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onRepeatModeChanged(int i) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onSessionDestroyed() {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onSessionReady() {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onShuffleModeChanged(int i) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onShuffleModeChangedRemoved(boolean z) {
        }

        @Override // android.support.v4.media.session.IMediaControllerCallback
        public void onVolumeInfoChanged(ParcelableVolumeInfo parcelableVolumeInfo) {
            if (this.mCallback.get() == null) {
                return;
            }
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
