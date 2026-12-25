package com.oplus.keyguard.color;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShaderLayersConfig {
    public boolean isSpec2;
    public boolean isUseSpecialConfig;
    private String level;

    public ShaderLayersConfig(String str, boolean z, boolean z2) {
        this.level = str;
        this.isUseSpecialConfig = z;
        this.isSpec2 = z2;
    }

    public final String component1() {
        return this.level;
    }

    public final ShaderLayersConfig copy(String str, boolean z, boolean z2) {
        return new ShaderLayersConfig(str, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShaderLayersConfig)) {
            return false;
        }
        ShaderLayersConfig shaderLayersConfig = (ShaderLayersConfig) obj;
        return Intrinsics.areEqual(this.level, shaderLayersConfig.level) && this.isUseSpecialConfig == shaderLayersConfig.isUseSpecialConfig && this.isSpec2 == shaderLayersConfig.isSpec2;
    }

    public final String getLevel() {
        return this.level;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSpec2) + ChangeSize$$ExternalSyntheticOutline0.m(this.level.hashCode() * 31, 31, this.isUseSpecialConfig);
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setSpec2(boolean z) {
        this.isSpec2 = z;
    }

    public final void setUseSpecialConfig(boolean z) {
        this.isUseSpecialConfig = z;
    }

    public String toString() {
        String str = this.level;
        boolean z = this.isUseSpecialConfig;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", KeyguardLogger$$ExternalSyntheticOutline0.m("ShaderLayersConfig(level=", str, ", isUseSpecialConfig=", z, ", isSpec2="), this.isSpec2);
    }
}
