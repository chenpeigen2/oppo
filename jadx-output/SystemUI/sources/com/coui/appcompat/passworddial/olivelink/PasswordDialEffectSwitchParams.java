package com.coui.appcompat.passworddial.olivelink;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialEffectSwitchParams {
    public static final Companion Companion = new Companion();
    public boolean blurEnabled;
    public boolean envLightEnabled;
    public boolean opticsEnabled;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialEffectSwitchParams(boolean z, boolean z2, boolean z3) {
        this.blurEnabled = z;
        this.opticsEnabled = z2;
        this.envLightEnabled = z3;
    }

    public static /* synthetic */ void getBlurEnabled$annotations() {
    }

    public static /* synthetic */ void getEnvLightEnabled$annotations() {
    }

    public static /* synthetic */ void getOpticsEnabled$annotations() {
    }

    public final PasswordDialEffectSwitchParams copy(boolean z, boolean z2, boolean z3) {
        return new PasswordDialEffectSwitchParams(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialEffectSwitchParams)) {
            return false;
        }
        PasswordDialEffectSwitchParams passwordDialEffectSwitchParams = (PasswordDialEffectSwitchParams) obj;
        return this.blurEnabled == passwordDialEffectSwitchParams.blurEnabled && this.opticsEnabled == passwordDialEffectSwitchParams.opticsEnabled && this.envLightEnabled == passwordDialEffectSwitchParams.envLightEnabled;
    }

    public final boolean getBlurEnabled() {
        return this.blurEnabled;
    }

    public final boolean getEnvLightEnabled() {
        return this.envLightEnabled;
    }

    public final boolean getOpticsEnabled() {
        return this.opticsEnabled;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.envLightEnabled) + ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.blurEnabled) * 31, 31, this.opticsEnabled);
    }

    public final void setBlurEnabled(boolean z) {
        this.blurEnabled = z;
    }

    public final void setEnvLightEnabled(boolean z) {
        this.envLightEnabled = z;
    }

    public final void setOpticsEnabled(boolean z) {
        this.opticsEnabled = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialEffectSwitchParams(blurEnabled=");
        sb.append(this.blurEnabled);
        sb.append(", opticsEnabled=");
        sb.append(this.opticsEnabled);
        sb.append(", envLightEnabled=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.envLightEnabled, ')');
    }
}
