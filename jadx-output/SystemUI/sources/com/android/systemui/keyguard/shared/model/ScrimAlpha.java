package com.android.systemui.keyguard.shared.model;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScrimAlpha {
    public final float behindAlpha;
    public final float frontAlpha;
    public final boolean leaveOpenOnKeyguard;
    public final float notificationsAlpha;

    public /* synthetic */ ScrimAlpha(float f, float f2, int i) {
        this(0.0f, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, false);
    }

    public final ScrimAlpha copy(float f, float f2, float f3, boolean z) {
        return new ScrimAlpha(f, f2, f3, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrimAlpha)) {
            return false;
        }
        ScrimAlpha scrimAlpha = (ScrimAlpha) obj;
        return Float.compare(this.frontAlpha, scrimAlpha.frontAlpha) == 0 && Float.compare(this.behindAlpha, scrimAlpha.behindAlpha) == 0 && Float.compare(this.notificationsAlpha, scrimAlpha.notificationsAlpha) == 0 && this.leaveOpenOnKeyguard == scrimAlpha.leaveOpenOnKeyguard;
    }

    public final float getBehindAlpha() {
        return this.behindAlpha;
    }

    public final float getFrontAlpha() {
        return this.frontAlpha;
    }

    public final boolean getLeaveOpenOnKeyguard() {
        return this.leaveOpenOnKeyguard;
    }

    public final float getNotificationsAlpha() {
        return this.notificationsAlpha;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.leaveOpenOnKeyguard) + ChangeSize$$ExternalSyntheticOutline0.m(this.notificationsAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.behindAlpha, Float.hashCode(this.frontAlpha) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("ScrimAlpha(frontAlpha=", this.frontAlpha, ", behindAlpha=", this.behindAlpha, ", notificationsAlpha=");
        sbM.append(this.notificationsAlpha);
        sbM.append(", leaveOpenOnKeyguard=");
        sbM.append(this.leaveOpenOnKeyguard);
        sbM.append(")");
        return sbM.toString();
    }

    public ScrimAlpha(float f, float f2, float f3, boolean z) {
        this.frontAlpha = f;
        this.behindAlpha = f2;
        this.notificationsAlpha = f3;
        this.leaveOpenOnKeyguard = z;
    }
}
