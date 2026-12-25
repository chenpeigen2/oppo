package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AuthenticationRequest {
    public final boolean fallbackToDetection;
    private final FaceAuthUiEvent uiEvent;

    public AuthenticationRequest(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        this.uiEvent = faceAuthUiEvent;
        this.fallbackToDetection = z;
    }

    public final FaceAuthUiEvent component1() {
        return this.uiEvent;
    }

    public final AuthenticationRequest copy(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        return new AuthenticationRequest(faceAuthUiEvent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationRequest)) {
            return false;
        }
        AuthenticationRequest authenticationRequest = (AuthenticationRequest) obj;
        return this.uiEvent == authenticationRequest.uiEvent && this.fallbackToDetection == authenticationRequest.fallbackToDetection;
    }

    public final boolean getFallbackToDetection() {
        return this.fallbackToDetection;
    }

    public final FaceAuthUiEvent getUiEvent() {
        return this.uiEvent;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.fallbackToDetection) + (this.uiEvent.hashCode() * 31);
    }

    public String toString() {
        return "AuthenticationRequest(uiEvent=" + this.uiEvent + ", fallbackToDetection=" + this.fallbackToDetection + ")";
    }
}
