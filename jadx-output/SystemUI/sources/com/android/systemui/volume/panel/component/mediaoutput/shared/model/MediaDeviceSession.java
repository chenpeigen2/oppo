package com.android.systemui.volume.panel.component.mediaoutput.shared.model;

import android.media.session.MediaSession;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaDeviceSession {
    private final CharSequence appLabel;
    public final boolean canAdjustVolume;
    private final String packageName;
    private final MediaSession.Token sessionToken;

    public MediaDeviceSession(CharSequence charSequence, String str, MediaSession.Token token, boolean z) {
        this.appLabel = charSequence;
        this.packageName = str;
        this.sessionToken = token;
        this.canAdjustVolume = z;
    }

    public final CharSequence component1() {
        return this.appLabel;
    }

    public final String component2() {
        return this.packageName;
    }

    public final MediaSession.Token component3() {
        return this.sessionToken;
    }

    public final MediaDeviceSession copy(CharSequence charSequence, String str, MediaSession.Token token, boolean z) {
        return new MediaDeviceSession(charSequence, str, token, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceSession)) {
            return false;
        }
        MediaDeviceSession mediaDeviceSession = (MediaDeviceSession) obj;
        return Intrinsics.areEqual(this.appLabel, mediaDeviceSession.appLabel) && Intrinsics.areEqual(this.packageName, mediaDeviceSession.packageName) && Intrinsics.areEqual(this.sessionToken, mediaDeviceSession.sessionToken) && this.canAdjustVolume == mediaDeviceSession.canAdjustVolume;
    }

    public final CharSequence getAppLabel() {
        return this.appLabel;
    }

    public final boolean getCanAdjustVolume() {
        return this.canAdjustVolume;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final MediaSession.Token getSessionToken() {
        return this.sessionToken;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.canAdjustVolume) + ((this.sessionToken.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.appLabel.hashCode() * 31, 31, this.packageName)) * 31);
    }

    public String toString() {
        CharSequence charSequence = this.appLabel;
        return "MediaDeviceSession(appLabel=" + ((Object) charSequence) + ", packageName=" + this.packageName + ", sessionToken=" + this.sessionToken + ", canAdjustVolume=" + this.canAdjustVolume + ")";
    }
}
