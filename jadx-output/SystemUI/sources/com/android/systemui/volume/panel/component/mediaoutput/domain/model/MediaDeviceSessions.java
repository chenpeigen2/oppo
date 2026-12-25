package com.android.systemui.volume.panel.component.mediaoutput.domain.model;

import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaDeviceSessions {
    public static final Companion Companion = new Companion();
    private static final Function1 Local;
    private static final Function1 Remote;
    private final MediaDeviceSession local;
    private final MediaDeviceSession remote;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Function1 getLocal() {
            return MediaDeviceSessions.Local;
        }

        public final Function1 getRemote() {
            return MediaDeviceSessions.Remote;
        }
    }

    static {
        final int i = 0;
        Local = new Function1() { // from class: com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) obj;
                switch (i) {
                    case 0:
                        return mediaDeviceSessions.local;
                    default:
                        return mediaDeviceSessions.remote;
                }
            }
        };
        final int i2 = 1;
        Remote = new Function1() { // from class: com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaDeviceSessions$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) obj;
                switch (i2) {
                    case 0:
                        return mediaDeviceSessions.local;
                    default:
                        return mediaDeviceSessions.remote;
                }
            }
        };
    }

    public MediaDeviceSessions(MediaDeviceSession mediaDeviceSession, MediaDeviceSession mediaDeviceSession2) {
        this.local = mediaDeviceSession;
        this.remote = mediaDeviceSession2;
    }

    public final MediaDeviceSession component1() {
        return this.local;
    }

    public final MediaDeviceSession component2() {
        return this.remote;
    }

    public final MediaDeviceSessions copy(MediaDeviceSession mediaDeviceSession, MediaDeviceSession mediaDeviceSession2) {
        return new MediaDeviceSessions(mediaDeviceSession, mediaDeviceSession2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceSessions)) {
            return false;
        }
        MediaDeviceSessions mediaDeviceSessions = (MediaDeviceSessions) obj;
        return Intrinsics.areEqual(this.local, mediaDeviceSessions.local) && Intrinsics.areEqual(this.remote, mediaDeviceSessions.remote);
    }

    public final MediaDeviceSession getLocal() {
        return this.local;
    }

    public final MediaDeviceSession getRemote() {
        return this.remote;
    }

    public final int hashCode() {
        MediaDeviceSession mediaDeviceSession = this.local;
        int iHashCode = (mediaDeviceSession == null ? 0 : mediaDeviceSession.hashCode()) * 31;
        MediaDeviceSession mediaDeviceSession2 = this.remote;
        return iHashCode + (mediaDeviceSession2 != null ? mediaDeviceSession2.hashCode() : 0);
    }

    public String toString() {
        return "MediaDeviceSessions(local=" + this.local + ", remote=" + this.remote + ")";
    }
}
