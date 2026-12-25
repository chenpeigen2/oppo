package com.android.systemui.volume.panel.component.mediaoutput.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SessionWithPlaybackState {
    public final boolean isPlaybackActive;
    private final MediaDeviceSession session;

    public SessionWithPlaybackState(MediaDeviceSession mediaDeviceSession, boolean z) {
        this.session = mediaDeviceSession;
        this.isPlaybackActive = z;
    }

    public final MediaDeviceSession component1() {
        return this.session;
    }

    public final SessionWithPlaybackState copy(MediaDeviceSession mediaDeviceSession, boolean z) {
        return new SessionWithPlaybackState(mediaDeviceSession, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionWithPlaybackState)) {
            return false;
        }
        SessionWithPlaybackState sessionWithPlaybackState = (SessionWithPlaybackState) obj;
        return Intrinsics.areEqual(this.session, sessionWithPlaybackState.session) && this.isPlaybackActive == sessionWithPlaybackState.isPlaybackActive;
    }

    public final MediaDeviceSession getSession() {
        return this.session;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isPlaybackActive) + (this.session.hashCode() * 31);
    }

    public String toString() {
        return "SessionWithPlaybackState(session=" + this.session + ", isPlaybackActive=" + this.isPlaybackActive + ")";
    }
}
