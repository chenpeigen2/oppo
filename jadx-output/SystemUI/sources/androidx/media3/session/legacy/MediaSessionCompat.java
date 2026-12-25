package androidx.media3.session.legacy;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.media3.session.legacy.IMediaSession;
import androidx.versionedparcelable.VersionedParcelable;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MediaSessionCompat {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class MediaSessionImplApi23 {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class ExtraSession extends IMediaSession.Stub {
            private final WeakReference<MediaSessionImplApi23> mediaSessionImplRef;

            public ExtraSession(MediaSessionImplApi23 mediaSessionImplApi23) {
                this.mediaSessionImplRef = new WeakReference<>(mediaSessionImplApi23);
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public PlaybackStateCompat getPlaybackState() {
                if (this.mediaSessionImplRef.get() == null) {
                    return null;
                }
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int getRepeatMode() {
                if (this.mediaSessionImplRef.get() == null) {
                    return -1;
                }
                Status$$ExternalSyntheticBUOutline0.m();
                return 0;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public Bundle getSessionInfo() {
                if (this.mediaSessionImplRef.get() == null) {
                    return null;
                }
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public int getShuffleMode() {
                if (this.mediaSessionImplRef.get() == null) {
                    return -1;
                }
                Status$$ExternalSyntheticBUOutline0.m();
                return 0;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public boolean isCaptioningEnabled() {
                if (this.mediaSessionImplRef.get() == null) {
                    return false;
                }
                Status$$ExternalSyntheticBUOutline0.m();
                return false;
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
                if (this.mediaSessionImplRef.get() == null) {
                    return;
                }
                Status$$ExternalSyntheticBUOutline0.m();
            }

            public void release() {
                this.mediaSessionImplRef.clear();
            }

            @Override // androidx.media3.session.legacy.IMediaSession
            public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback) {
                if (this.mediaSessionImplRef.get() == null) {
                    return;
                }
                Status$$ExternalSyntheticBUOutline0.m();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new Token.AnonymousClass1(1);
        public MediaDescriptionCompat description;
        public long id;
        public MediaSession.QueueItem itemFwk;

        public static List fromQueueItemList(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaSession.QueueItem queueItem = (MediaSession.QueueItem) it.next();
                MediaDescriptionCompat mediaDescriptionCompatFromMediaDescription = MediaDescriptionCompat.fromMediaDescription(queueItem.getDescription());
                long queueId = queueItem.getQueueId();
                QueueItem queueItem2 = new QueueItem();
                if (queueId == -1) {
                    Path$$ExternalSyntheticBUOutline0.m("Id cannot be QueueItem.UNKNOWN_ID");
                    return null;
                }
                queueItem2.description = mediaDescriptionCompatFromMediaDescription;
                queueItem2.id = queueId;
                queueItem2.itemFwk = queueItem;
                arrayList.add(queueItem2);
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public MediaDescriptionCompat getDescription() {
            return this.description;
        }

        public long getQueueId() {
            return this.id;
        }

        public MediaSession.QueueItem getQueueItem() {
            MediaSession.QueueItem queueItem = this.itemFwk;
            if (queueItem != null) {
                return queueItem;
            }
            MediaSession.QueueItem queueItem2 = new MediaSession.QueueItem(this.description.getMediaDescription(), this.id);
            this.itemFwk = queueItem2;
            return queueItem2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MediaSession.QueueItem { Description=");
            sb.append(this.description);
            sb.append(", Id=");
            return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.id, " }", sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            this.description.writeToParcel(parcel, i);
            parcel.writeLong(this.id);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new AnonymousClass1(0);
        public IMediaSession extraBinder;
        public final MediaSession.Token inner;
        public final Object lock = new Object();
        public VersionedParcelable session2Token;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.media3.session.legacy.MediaSessionCompat$Token$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                switch (this.$r8$classId) {
                    case 0:
                        MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                        token.getClass();
                        return new Token(token, null, null);
                    default:
                        QueueItem queueItem = new QueueItem();
                        queueItem.description = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        queueItem.id = parcel.readLong();
                        VarHandle.storeStoreFence();
                        return queueItem;
                }
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                switch (this.$r8$classId) {
                    case 0:
                        return new Token[i];
                    default:
                        return new QueueItem[i];
                }
            }
        }

        public Token(MediaSession.Token token, IMediaSession iMediaSession, VersionedParcelable versionedParcelable) {
            this.inner = token;
            this.extraBinder = iMediaSession;
            this.session2Token = versionedParcelable;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Token) {
                return this.inner.equals(((Token) obj).inner);
            }
            return false;
        }

        public IMediaSession getExtraBinder() {
            IMediaSession iMediaSession;
            synchronized (this.lock) {
                iMediaSession = this.extraBinder;
            }
            return iMediaSession;
        }

        public VersionedParcelable getSession2Token() {
            VersionedParcelable versionedParcelable;
            synchronized (this.lock) {
                versionedParcelable = this.session2Token;
            }
            return versionedParcelable;
        }

        public MediaSession.Token getToken() {
            return this.inner;
        }

        public final int hashCode() {
            return this.inner.hashCode();
        }

        public void setExtraBinder(IMediaSession iMediaSession) {
            synchronized (this.lock) {
                this.extraBinder = iMediaSession;
            }
        }

        public void setSession2Token(VersionedParcelable versionedParcelable) {
            synchronized (this.lock) {
                this.session2Token = versionedParcelable;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeParcelable(this.inner, i);
        }
    }
}
