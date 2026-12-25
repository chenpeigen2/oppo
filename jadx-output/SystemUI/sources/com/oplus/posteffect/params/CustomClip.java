package com.oplus.posteffect.params;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CustomClip {
    private final ClipShader clipShader;
    private final ClipShaderParams clipShaderParams;

    public /* synthetic */ CustomClip() {
        this(new ClipShader("", "", "", "default"), new ClipShaderParams());
    }

    public final ClipShader component1() {
        return this.clipShader;
    }

    public final ClipShaderParams component2() {
        return this.clipShaderParams;
    }

    public final CustomClip copy(ClipShader clipShader, ClipShaderParams clipShaderParams) {
        return new CustomClip(clipShader, clipShaderParams);
    }

    public final void copyFrom(CustomClip customClip) {
        this.clipShader.copyFrom(customClip != null ? customClip.clipShader : null);
        this.clipShaderParams.copyFrom(customClip != null ? customClip.clipShaderParams : null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomClip)) {
            return false;
        }
        CustomClip customClip = (CustomClip) obj;
        return Intrinsics.areEqual(this.clipShader, customClip.clipShader) && Intrinsics.areEqual(this.clipShaderParams, customClip.clipShaderParams);
    }

    public final ClipShader getClipShader() {
        return this.clipShader;
    }

    public final ClipShaderParams getClipShaderParams() {
        return this.clipShaderParams;
    }

    public final int hashCode() {
        return this.clipShaderParams.hashCode() + (this.clipShader.hashCode() * 31);
    }

    public final boolean isValid() {
        return this.clipShader.isValid();
    }

    public String toString() {
        return "CustomClip(clipShader=" + this.clipShader + ", clipShaderParams=" + this.clipShaderParams + ')';
    }

    public CustomClip(ClipShader clipShader, ClipShaderParams clipShaderParams) {
        this.clipShader = clipShader;
        this.clipShaderParams = clipShaderParams;
    }
}
