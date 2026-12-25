package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface MediaControllerChangeModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AudioInfoChanged implements MediaControllerChangeModel {
        private final MediaController.PlaybackInfo info;

        public AudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            this.info = playbackInfo;
        }

        public final MediaController.PlaybackInfo component1() {
            return this.info;
        }

        public final AudioInfoChanged copy(MediaController.PlaybackInfo playbackInfo) {
            return new AudioInfoChanged(playbackInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AudioInfoChanged) && Intrinsics.areEqual(this.info, ((AudioInfoChanged) obj).info);
        }

        public final MediaController.PlaybackInfo getInfo() {
            return this.info;
        }

        public final int hashCode() {
            return this.info.hashCode();
        }

        public String toString() {
            return "AudioInfoChanged(info=" + this.info + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExtrasChanged implements MediaControllerChangeModel {
        private final Bundle extras;

        public ExtrasChanged(Bundle bundle) {
            this.extras = bundle;
        }

        public final Bundle component1() {
            return this.extras;
        }

        public final ExtrasChanged copy(Bundle bundle) {
            return new ExtrasChanged(bundle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExtrasChanged) && Intrinsics.areEqual(this.extras, ((ExtrasChanged) obj).extras);
        }

        public final Bundle getExtras() {
            return this.extras;
        }

        public final int hashCode() {
            Bundle bundle = this.extras;
            if (bundle == null) {
                return 0;
            }
            return bundle.hashCode();
        }

        public String toString() {
            return "ExtrasChanged(extras=" + this.extras + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MetadataChanged implements MediaControllerChangeModel {
        private final MediaMetadata metadata;

        public MetadataChanged(MediaMetadata mediaMetadata) {
            this.metadata = mediaMetadata;
        }

        public final MediaMetadata component1() {
            return this.metadata;
        }

        public final MetadataChanged copy(MediaMetadata mediaMetadata) {
            return new MetadataChanged(mediaMetadata);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MetadataChanged) && Intrinsics.areEqual(this.metadata, ((MetadataChanged) obj).metadata);
        }

        public final MediaMetadata getMetadata() {
            return this.metadata;
        }

        public final int hashCode() {
            MediaMetadata mediaMetadata = this.metadata;
            if (mediaMetadata == null) {
                return 0;
            }
            return mediaMetadata.hashCode();
        }

        public String toString() {
            return "MetadataChanged(metadata=" + this.metadata + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaybackStateChanged implements MediaControllerChangeModel {
        private final PlaybackState state;

        public PlaybackStateChanged(PlaybackState playbackState) {
            this.state = playbackState;
        }

        public final PlaybackState component1() {
            return this.state;
        }

        public final PlaybackStateChanged copy(PlaybackState playbackState) {
            return new PlaybackStateChanged(playbackState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlaybackStateChanged) && Intrinsics.areEqual(this.state, ((PlaybackStateChanged) obj).state);
        }

        public final PlaybackState getState() {
            return this.state;
        }

        public final int hashCode() {
            PlaybackState playbackState = this.state;
            if (playbackState == null) {
                return 0;
            }
            return playbackState.hashCode();
        }

        public String toString() {
            return "PlaybackStateChanged(state=" + this.state + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QueueChanged implements MediaControllerChangeModel {
        private final List<MediaSession.QueueItem> queue;

        public QueueChanged(List<MediaSession.QueueItem> list) {
            this.queue = list;
        }

        public final List<MediaSession.QueueItem> component1() {
            return this.queue;
        }

        public final QueueChanged copy(List<MediaSession.QueueItem> list) {
            return new QueueChanged(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QueueChanged) && Intrinsics.areEqual(this.queue, ((QueueChanged) obj).queue);
        }

        public final List<MediaSession.QueueItem> getQueue() {
            return this.queue;
        }

        public final int hashCode() {
            List<MediaSession.QueueItem> list = this.queue;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return MessageTemplateData$$ExternalSyntheticOutline0.m("QueueChanged(queue=", this.queue, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QueueTitleChanged implements MediaControllerChangeModel {
        private final CharSequence title;

        public QueueTitleChanged(CharSequence charSequence) {
            this.title = charSequence;
        }

        public final CharSequence component1() {
            return this.title;
        }

        public final QueueTitleChanged copy(CharSequence charSequence) {
            return new QueueTitleChanged(charSequence);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QueueTitleChanged) && Intrinsics.areEqual(this.title, ((QueueTitleChanged) obj).title);
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        public final int hashCode() {
            CharSequence charSequence = this.title;
            if (charSequence == null) {
                return 0;
            }
            return charSequence.hashCode();
        }

        public String toString() {
            return "QueueTitleChanged(title=" + ((Object) this.title) + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionDestroyed implements MediaControllerChangeModel {
        public static final SessionDestroyed INSTANCE = new SessionDestroyed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SessionDestroyed);
        }

        public final int hashCode() {
            return -1843492958;
        }

        public String toString() {
            return "SessionDestroyed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionEvent implements MediaControllerChangeModel {
        private final String event;
        private final Bundle extras;

        public SessionEvent(String str, Bundle bundle) {
            this.event = str;
            this.extras = bundle;
        }

        public final String component1() {
            return this.event;
        }

        public final Bundle component2() {
            return this.extras;
        }

        public final SessionEvent copy(String str, Bundle bundle) {
            return new SessionEvent(str, bundle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionEvent)) {
                return false;
            }
            SessionEvent sessionEvent = (SessionEvent) obj;
            return Intrinsics.areEqual(this.event, sessionEvent.event) && Intrinsics.areEqual(this.extras, sessionEvent.extras);
        }

        public final String getEvent() {
            return this.event;
        }

        public final Bundle getExtras() {
            return this.extras;
        }

        public final int hashCode() {
            int iHashCode = this.event.hashCode() * 31;
            Bundle bundle = this.extras;
            return iHashCode + (bundle == null ? 0 : bundle.hashCode());
        }

        public String toString() {
            return "SessionEvent(event=" + this.event + ", extras=" + this.extras + ")";
        }
    }
}
