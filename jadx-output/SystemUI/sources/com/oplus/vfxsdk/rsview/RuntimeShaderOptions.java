package com.oplus.vfxsdk.rsview;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeShaderOptions {
    public final boolean alphaPreMultiplied;
    public final boolean enableBlend;
    public final boolean enableFlipBitmap;
    public final boolean textureUVFlip;
    public final boolean useHardwareBitmap;

    public RuntimeShaderOptions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.alphaPreMultiplied = z;
        this.enableFlipBitmap = z2;
        this.useHardwareBitmap = z3;
        this.enableBlend = z4;
        this.textureUVFlip = z5;
    }

    public final RuntimeShaderOptions copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new RuntimeShaderOptions(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RuntimeShaderOptions)) {
            return false;
        }
        RuntimeShaderOptions runtimeShaderOptions = (RuntimeShaderOptions) obj;
        return this.alphaPreMultiplied == runtimeShaderOptions.alphaPreMultiplied && this.enableFlipBitmap == runtimeShaderOptions.enableFlipBitmap && this.useHardwareBitmap == runtimeShaderOptions.useHardwareBitmap && this.enableBlend == runtimeShaderOptions.enableBlend && this.textureUVFlip == runtimeShaderOptions.textureUVFlip;
    }

    public final boolean getAlphaPreMultiplied() {
        return this.alphaPreMultiplied;
    }

    public final boolean getEnableBlend() {
        return this.enableBlend;
    }

    public final boolean getEnableFlipBitmap() {
        return this.enableFlipBitmap;
    }

    public final boolean getTextureUVFlip() {
        return this.textureUVFlip;
    }

    public final boolean getUseHardwareBitmap() {
        return this.useHardwareBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z = this.alphaPreMultiplied;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = i * 31;
        boolean z2 = this.enableFlipBitmap;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.useHardwareBitmap;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.enableBlend;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z5 = this.textureUVFlip;
        return i8 + (z5 ? 1 : z5 ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("RuntimeShaderOptions(alphaPreMultiplied=", ", enableFlipBitmap=", ", useHardwareBitmap=", this.alphaPreMultiplied, this.enableFlipBitmap);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", enableBlend=", ", textureUVFlip=", sbM, this.useHardwareBitmap, this.enableBlend);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, this.textureUVFlip);
    }

    public /* synthetic */ RuntimeShaderOptions() {
        this(true, false, false, false, false);
    }
}
